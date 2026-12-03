package com.hanvika.web.interceptors;

import java.util.Hashtable;
import javax.servlet.DispatcherType;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.hanvika.Constants;
import com.hanvika.ThreadLocalData;
import com.hanvika.hibernate.models.UserInfo;
import com.hanvika.web.controllers.LoginController;
import com.hanvika.web.services.UserInfoService;

@Component
public class LoginInterceptor extends HandlerInterceptorAdapter {
	private static final Log LOG = LogFactory.getLog(LoginInterceptor.class);

	@Autowired
	private UserInfoService userInfoService;
	private static Hashtable<String, HttpSession> loggedUsers = new Hashtable<String, HttpSession>();

	@SuppressWarnings("unused")
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		try {
			// Prevent authenticated pages from being shown from the browser cache after sign-out.
			response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
			response.setHeader("Pragma", "no-cache");
			response.setDateHeader("Expires", 0);
			// The login screen must be reachable before a session exists. Keep this
			// guard here as well as the MVC exclusion to avoid redirect loops when
			// the legacy XML interceptor mapping is loaded by Spring Boot.
			String requestUri = request.getRequestURI();
			String contextPath = request.getContextPath();
			String pathWithinApplication = requestUri.substring(Math.min(contextPath.length(), requestUri.length()));
			String forwardedFrom = (String) request.getAttribute(RequestDispatcher.FORWARD_REQUEST_URI);
			boolean loginViewForward = request.getDispatcherType() == DispatcherType.FORWARD
					&& forwardedFrom != null
					&& ("/login".equals(forwardedFrom) || forwardedFrom.endsWith("/login"));
			boolean loginJspDispatch = pathWithinApplication.endsWith("/WEB-INF/jsps/login.jsp");
			if ((handler instanceof HandlerMethod
					&& LoginController.class.isAssignableFrom(((HandlerMethod) handler).getBeanType()))
					|| "/login".equals(pathWithinApplication) || pathWithinApplication.startsWith("/login/")
					|| loginViewForward || loginJspDispatch) {
				return true;
			}
			request.setCharacterEncoding("UTF-8");
			String userName = request.getParameter("userName");
			String password = request.getParameter("password");
			String action = request.getParameter("actionName");
			String otp = request.getParameter("otp");
			String mobileNumber = request.getParameter("mobileNumber");

			if ("signout".equals(action)) {
				HttpSession session = request.getSession(false);
				// To avoid exception while already signed out and again trying to sign out
				if (session != null) {
					session.invalidate();
				}
				response.sendRedirect(request.getContextPath() + "/login?code=0");
				return false;
			} else {
				if (request.getSession(false) == null && !"login".equals(action)) {
					response.sendRedirect(request.getContextPath() + "/login?code=3");
					return false;
				} else {
					UserInfo userSessionDTO = null;
					if ((request.getSession(false)) != null
							&& (request.getSession(false)).getAttribute(Constants.USERSESSION) != null) {
						userSessionDTO = (UserInfo) (request.getSession(false)).getAttribute(Constants.USERSESSION);
					} else if (!"login".equals(action)) {
						response.sendRedirect(request.getContextPath() + "/login?code=1");
						return false;
					}

					if ("login".equals(action)) {
						// Kept the following to lines to avoid Illegal State Exception ( back &
						// re-login with out actually signed-out from the system)
						HttpSession session = request.getSession(false);
						if (session != null) {
							session.invalidate();
						}
						UserInfo userInfo = userInfoService.getUserByLoginId(userName);
						if (userInfo == null) {
							response.sendRedirect(request.getContextPath() + "/login?code=1");
							return false;
						} else {
							userInfo = userInfoService.validateIdAndPassword(userInfo.getId(), password);
							if (userInfo == null) {
								response.sendRedirect(request.getContextPath() + "/login?code=1");
								return false;
							}
							userName = userInfo.getName();
							String refresh = "";
							ThreadLocalData.set(userInfo);

							HttpSession httpSession = request.getSession(true);
							httpSession.setAttribute(Constants.USERSESSION, userInfo);
							HttpSession existingUserSession = loggedUsers.get(userName);

							if (existingUserSession != null) {
								try {
									existingUserSession.invalidate();
									httpSession.setAttribute("FORCEDLOGOUT", "1");
									refresh = "?r=1";
								} catch (Exception e) {
									LOG.trace(e.getCause());
								}
							}
							loggedUsers.put(userName, httpSession);
							Long userTypeId = userInfo.getUserType() != null ? userInfo.getUserType().getId() : null;
							Long userId = userInfo.getId();
							long roleId = userTypeId != null ? userTypeId.longValue()
									: (userId != null && userId.longValue() == 3L ? 3L
										: (userId != null && userId.longValue() == 2L ? 2L : 1L));
							String landingPage = roleId == 3L ? "/Pages/SecondaryCodesGrid.jsp"
									: (roleId == 2L ? "/Pages/PrimaryCodesGrid.jsp" : "/Pages/ProductDashboard.jsp");
							response.sendRedirect(request.getContextPath() + landingPage + refresh);
							// response.sendRedirect("QuestionBank/Question.jsp");
							return false;
						}
					} else {
						ThreadLocalData.set(userSessionDTO);
					}
					return true;
				}
			}
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return false;
		}
	}
}
