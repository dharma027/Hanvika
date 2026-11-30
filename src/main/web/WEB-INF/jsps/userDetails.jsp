<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<%
    UserInfo userInfo = ((UserInfo) session.getAttribute(Constants.USERSESSION));
	//String Emp_Id = (String) session.getAttribute("Emp_Id");
	//String Password = (String) session.getAttribute("Password");
	
%>
<script type="text/javascript">
var CURRENTUSER = 
{
	<%-- ROLE	: <%=userInfo.getRole().getId()%>, --%>
	ID	: <%=userInfo.getId()%>,
	NAME 	: '<%=userInfo.getName()%>',
	EMAIL	:	'<%=userInfo.getEmailId()%>',
	MOBILE_NUMBER : <%=userInfo.getMobileNo()%>,
	ROLE_ID : <%=userInfo.getUserType().getId()%>,
	ROLE_NAME : '<%=userInfo.getUserType().getName()%>',
}
var CONSTANTS = 
{
		STATUS	: 
				{
					ACTIVE_KEY		: <%=Constants.Status.ACTIVE_KEY%>,
					INACTIVE_KEY	: <%=Constants.Status.INACTIVE_KEY%>,
					ACTIVE			: '<%=Constants.Status.ACTIVE%>',
					INACTIVE		: '<%=Constants.Status.INACTIVE%>'
				}
		,ROLES	: 
				{
					ROLE_ID			:	<%=Constants.Roles.ADMIN%>,
					ROLE_NAME		:	'<%=Constants.Roles.ADMIN_NAME%>'
				}
}


</script>
</head>
<body>
</body>
</html>
