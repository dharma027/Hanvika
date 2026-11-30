package com.hanvika.web.filters;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import com.hanvika.Constants;
import com.hanvika.ThreadLocalData;
import com.hanvika.hibernate.models.RequestResponseLog;
import com.hanvika.hibernate.models.UserInfo;
import com.hanvika.web.services.RequestResponseLogService;

public class CentralApiLoggingFilter extends OncePerRequestFilter {

	private static final Log LOG = LogFactory.getLog(CentralApiLoggingFilter.class);
	private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

	private static final Pattern SENSITIVE_JSON_PATTERN = Pattern.compile(
			"\"(password|pwd|secret|token|authToken|sessionToken|secureKey)\"\\s*:\\s*\"[^\"]*\"",
			Pattern.CASE_INSENSITIVE);

	private static final Pattern SENSITIVE_PARAM_PATTERN = Pattern.compile(
			"(password|pwd|secret|token|authToken|sessionToken|secureKey)=([^&]*)",
			Pattern.CASE_INSENSITIVE);

	private final RequestResponseLogService requestResponseLogService;

	public CentralApiLoggingFilter(RequestResponseLogService requestResponseLogService) {
		this.requestResponseLogService = requestResponseLogService;
	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		String path = request.getRequestURI();
		if (path == null) return false;
		String lower = path.toLowerCase();
		return lower.endsWith(".css") || lower.endsWith(".js") || lower.endsWith(".png")
				|| lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".gif")
				|| lower.endsWith(".ico") || lower.endsWith(".svg") || lower.endsWith(".woff")
				|| lower.endsWith(".woff2") || lower.endsWith(".ttf") || lower.endsWith(".map");
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		long startTime = System.currentTimeMillis();
		Timestamp requestTimestamp = new Timestamp(startTime);

		ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request);
		ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);

		Throwable caughtException = null;

		try {
			filterChain.doFilter(wrappedRequest, wrappedResponse);
		} catch (Throwable t) {
			caughtException = t;
			throw t;
		} finally {
			long endTime = System.currentTimeMillis();
			long executionTime = endTime - startTime;
			Timestamp responseTimestamp = new Timestamp(endTime);

			try {
				int status = wrappedResponse.getStatus();
				String method = wrappedRequest.getMethod();
				String requestUrl = wrappedRequest.getRequestURL() != null ? wrappedRequest.getRequestURL().toString() : "";
				String requestUri = wrappedRequest.getRequestURI() != null ? wrappedRequest.getRequestURI() : "";

				// Contextual identifiers
				String clientIp = getClientIp(wrappedRequest);
				String username = "Anonymous";
				String userId = "0";

				UserInfo user = ThreadLocalData.get();
				if (user == null) {
					HttpSession session = wrappedRequest.getSession(false);
					if (session != null && session.getAttribute(Constants.USERSESSION) != null) {
						user = (UserInfo) session.getAttribute(Constants.USERSESSION);
					}
				}
				if (user != null) {
					username = user.getName() != null ? user.getName() : user.getEmailId();
					userId = String.valueOf(user.getId());
				}

				// Extract params & headers safely
				String requestParams = maskSensitive(formatParameters(wrappedRequest));
				String requestHeaders = formatHeaders(wrappedRequest);

				// Extract request body safely
				String requestBody = getPayloadFromBytes(wrappedRequest.getContentAsByteArray(),
						wrappedRequest.getCharacterEncoding());
				requestBody = maskSensitive(requestBody);

				// Extract response body safely
				String responseBody = getPayloadFromBytes(wrappedResponse.getContentAsByteArray(),
						wrappedResponse.getCharacterEncoding());
				responseBody = maskSensitive(responseBody);

				// Extract company, plant, line if present in parameters or headers
				String companyId = wrappedRequest.getParameter("companyCode") != null ? wrappedRequest.getParameter("companyCode") : wrappedRequest.getParameter("companyId");
				String plantId = wrappedRequest.getParameter("plantCode") != null ? wrappedRequest.getParameter("plantCode") : wrappedRequest.getParameter("plantId");
				String lineId = wrappedRequest.getParameter("lineCode") != null ? wrappedRequest.getParameter("lineCode") : wrappedRequest.getParameter("lineId");

				String statusText = (status >= 200 && status < 400 && caughtException == null) ? "SUCCESS" : "FAILURE";
				String errorMessage = caughtException != null ? caughtException.getMessage() : (status >= 400 ? "HTTP Error " + status : null);
				String exceptionDetails = caughtException != null ? formatStackTrace(caughtException) : null;

				// 1. FORMATTED CONSOLE / LOG FILE OUTPUT
				StringBuilder logMsg = new StringBuilder();
				logMsg.append("\n================================================\n");
				logMsg.append("REQUEST START\n");
				logMsg.append("------------------------------------------------\n");
				logMsg.append("Timestamp: ").append(SDF.format(new Date(startTime))).append("\n");
				logMsg.append("Method: ").append(method).append("\n");
				logMsg.append("URL: ").append(requestUrl).append("\n");
				logMsg.append("Controller/URI: ").append(requestUri).append("\n");
				logMsg.append("User: ").append(username).append(" (ID: ").append(userId).append(")\n");
				logMsg.append("IP: ").append(clientIp).append("\n");
				if (companyId != null || plantId != null || lineId != null) {
					logMsg.append("Company/Plant/Line: ").append(companyId).append("/").append(plantId).append("/").append(lineId).append("\n");
				}
				logMsg.append("Request Parameters: ").append(requestParams.isEmpty() ? "[None]" : requestParams).append("\n");
				logMsg.append("Request Body: ").append(requestBody.isEmpty() ? "[Empty Body]" : requestBody).append("\n");
				logMsg.append("------------------------------------------------\n");
				logMsg.append("RESPONSE\n");
				logMsg.append("------------------------------------------------\n");
				logMsg.append("Status: ").append(status).append(" (").append(statusText).append(")\n");
				logMsg.append("Execution Time: ").append(executionTime).append(" ms\n");
				logMsg.append("Response Body: ").append(responseBody.isEmpty() ? "[Empty Response]" : responseBody).append("\n");
				if (errorMessage != null) {
					logMsg.append("Error: ").append(errorMessage).append("\n");
				}
				if (exceptionDetails != null) {
					logMsg.append("Exception Details: ").append(exceptionDetails).append("\n");
				}
				logMsg.append("------------------------------------------------\n");
				logMsg.append("REQUEST END\n");
				logMsg.append("================================================\n");

				if ("SUCCESS".equals(statusText)) {
					LOG.info(logMsg.toString());
				} else {
					LOG.error(logMsg.toString());
				}

				// 2. DATABASE PERSISTENCE INTO REQUEST_RESPONSE_LOG
				if (requestResponseLogService != null) {
					RequestResponseLog record = new RequestResponseLog();
					record.setRequestTime(requestTimestamp);
					record.setResponseTime(responseTimestamp);
					record.setExecutionTime(executionTime);
					record.setHttpMethod(method);
					record.setRequestUrl(requestUrl);
					record.setRequestUri(requestUri);
					record.setApiName(requestUri);
					record.setRequestParameters(requestParams);
					record.setRequestHeaders(requestHeaders);
					record.setRequestBody(requestBody);
					record.setResponseBody(responseBody);
					record.setResponseStatus(String.valueOf(status));
					record.setStatus(statusText);
					record.setErrorMessage(errorMessage);
					record.setExceptionDetails(exceptionDetails);
					record.setUsername(username);
					record.setUserId(userId);
					record.setIpAddress(clientIp);
					record.setCompanyId(companyId);
					record.setPlantId(plantId);
					record.setLineId(lineId);
					record.setCreatedOn(responseTimestamp);

					requestResponseLogService.saveCentralizedLog(record);
				}
			} catch (Throwable logEx) {
				LOG.error("Notice: Internal logger error (non-fatal): " + logEx.getMessage());
			} finally {
				// Guarantees response payload is written to the client stream
				wrappedResponse.copyBodyToResponse();
			}
		}
	}

	private String getClientIp(HttpServletRequest request) {
		String xff = request.getHeader("X-Forwarded-For");
		if (xff != null && !xff.trim().isEmpty() && !"unknown".equalsIgnoreCase(xff)) {
			return xff.split(",")[0].trim();
		}
		String remote = request.getRemoteAddr();
		return remote != null ? remote : "0.0.0.0";
	}

	private String formatParameters(HttpServletRequest request) {
		Map<String, String[]> params = request.getParameterMap();
		if (params == null || params.isEmpty()) {
			return "";
		}
		StringBuilder sb = new StringBuilder();
		for (Map.Entry<String, String[]> entry : params.entrySet()) {
			if (sb.length() > 0) sb.append("&");
			sb.append(entry.getKey()).append("=");
			String[] vals = entry.getValue();
			if (vals != null && vals.length > 0) {
				sb.append(String.join(",", vals));
			}
		}
		return sb.toString();
	}

	private String formatHeaders(HttpServletRequest request) {
		StringBuilder sb = new StringBuilder();
		Enumeration<String> names = request.getHeaderNames();
		if (names != null) {
			while (names.hasMoreElements()) {
				String name = names.nextElement();
				if (sb.length() > 0) sb.append("; ");
				sb.append(name).append(": ");
				if ("authorization".equalsIgnoreCase(name) || "cookie".equalsIgnoreCase(name)
						|| "set-cookie".equalsIgnoreCase(name) || "proxy-authorization".equalsIgnoreCase(name)) {
					sb.append("******");
				} else {
					sb.append(request.getHeader(name));
				}
			}
		}
		return sb.toString();
	}

	private String getPayloadFromBytes(byte[] content, String characterEncoding) {
		if (content == null || content.length == 0) {
			return "";
		}
		try {
			String encoding = (characterEncoding != null && !characterEncoding.trim().isEmpty())
					? characterEncoding : "UTF-8";
			return new String(content, encoding);
		} catch (UnsupportedEncodingException e) {
			return new String(content);
		}
	}

	private String maskSensitive(String input) {
		if (input == null || input.isEmpty()) {
			return "";
		}
		String masked = SENSITIVE_JSON_PATTERN.matcher(input).replaceAll("\"$1\":\"******\"");
		masked = SENSITIVE_PARAM_PATTERN.matcher(masked).replaceAll("$1=******");
		return masked;
	}

	private String formatStackTrace(Throwable t) {
		if (t == null) return null;
		StringBuilder sb = new StringBuilder();
		sb.append(t.toString()).append("\n");
		StackTraceElement[] traces = t.getStackTrace();
		if (traces != null) {
			for (int i = 0; i < Math.min(traces.length, 15); i++) {
				sb.append("\tat ").append(traces[i].toString()).append("\n");
			}
		}
		return sb.toString();
	}
}
