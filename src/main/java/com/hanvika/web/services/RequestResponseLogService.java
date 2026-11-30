package com.hanvika.web.services;

import java.sql.Timestamp;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hanvika.ThreadLocalData;
import com.hanvika.hibernate.managers.RequestResponseLogManager;
import com.hanvika.hibernate.models.RequestResponseLog;

@Service
public class RequestResponseLogService {

	private static final Log LOG = LogFactory.getLog(RequestResponseLogService.class);

	@Autowired
	private RequestResponseLogManager requestResponseLogManager;

	public String saveRequestResponse(String api, String request, String response, Timestamp reqOn, Timestamp respOn,
			String status) {
		try {
			RequestResponseLog req = new RequestResponseLog();
			req.setRequest(truncate(request, 4000));
			req.setRequestAPI(truncate(api, 4000));
			req.setRequestedOn(reqOn);
			req.setRequestTime(reqOn);
			req.setResponseTime(respOn);
			if (ThreadLocalData.get() != null) {
				req.setRequestedUserId(String.valueOf(ThreadLocalData.get().getId()));
				req.setRequestedUserName(ThreadLocalData.get().getName());
				req.setUserId(String.valueOf(ThreadLocalData.get().getId()));
				req.setUsername(ThreadLocalData.get().getName());
			}
			req.setResponse(truncate(response, 4000));
			req.setResponseOn(respOn);
			req.setResponseStatus(status);
			req.setStatus(status);
			req.setCreatedOn(new Timestamp(System.currentTimeMillis()));
			requestResponseLogManager.saveOrUpdate(req);
		} catch (Throwable e) {
			LOG.error("Failed to save legacy request/response log: " + e.getMessage());
		}
		return status;
	}

	public void saveCentralizedLog(RequestResponseLog log) {
		if (log == null) {
			return;
		}
		try {
			// Populate legacy columns for backward compatibility
			if (log.getRequest() == null && log.getRequestBody() != null) {
				log.setRequest(truncate(log.getRequestBody(), 4000));
			}
			if (log.getRequestAPI() == null && log.getRequestUri() != null) {
				log.setRequestAPI(truncate(log.getRequestUri(), 4000));
			}
			if (log.getRequestedOn() == null && log.getRequestTime() != null) {
				log.setRequestedOn(log.getRequestTime());
			}
			if (log.getResponse() == null && log.getResponseBody() != null) {
				log.setResponse(truncate(log.getResponseBody(), 4000));
			}
			if (log.getResponseOn() == null && log.getResponseTime() != null) {
				log.setResponseOn(log.getResponseTime());
			}
			if (log.getRequestedUserId() == null && log.getUserId() != null) {
				log.setRequestedUserId(truncate(log.getUserId(), 255));
			}
			if (log.getRequestedUserName() == null && log.getUsername() != null) {
				log.setRequestedUserName(truncate(log.getUsername(), 255));
			}
			if (log.getResponseStatus() == null && log.getStatus() != null) {
				log.setResponseStatus(truncate(log.getStatus(), 255));
			}

			// Truncate payloads if excessively huge to protect DB
			log.setRequestBody(truncate(log.getRequestBody(), 500000));
			log.setResponseBody(truncate(log.getResponseBody(), 500000));
			log.setRequestParameters(truncate(log.getRequestParameters(), 65000));
			log.setRequestHeaders(truncate(log.getRequestHeaders(), 65000));
			log.setErrorMessage(truncate(log.getErrorMessage(), 65000));
			log.setExceptionDetails(truncate(log.getExceptionDetails(), 65000));

			if (log.getCreatedOn() == null) {
				log.setCreatedOn(new Timestamp(System.currentTimeMillis()));
			}

			requestResponseLogManager.saveOrUpdate(log);
		} catch (Throwable t) {
			// FAIL-SAFE: Database logging failure MUST NEVER disrupt the API response
			LOG.error("Notice: Could not persist REQUEST_RESPONSE_LOG record to database: " + t.getMessage());
		}
	}

	private String truncate(String val, int maxLen) {
		if (val == null) return null;
		if (val.length() <= maxLen) return val;
		return val.substring(0, maxLen);
	}
}
