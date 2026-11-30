<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@page import="com.hanvika.Constants"%>
<%
    // Universal evaluation of application path environment parameters
    String globalContextPath = request.getContextPath();
%>
<script type="text/javascript">
	var LNP = window.LNP || { };
	LNP.APPLICATION_MODE = 'DEVELOPMENT'; // DEPLOYMENT / DEVELOPMENT
	var contextPath = '<%=globalContextPath%>'; 
	// If a browser restores a protected page from its back/forward cache, ask the server to authorize it again.
	window.addEventListener('pageshow', function (event) {
		if (event.persisted) window.location.reload();
	});
</script>

<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=5, user-scalable=yes">
<meta http-equiv="Cache-Control" content="no-cache, no-store, must-revalidate" />
<meta http-equiv="Pragma" content="no-cache" />
<meta http-equiv="Expires" content="-1" />		

<title>Hanvika Product Verification</title>		
<link rel="shortcut icon" href="<%=globalContextPath %>/includes/images/hanvika-mark.svg" type="image/png" />
		
<%
	UserInfo userInfo = ((UserInfo) session.getAttribute(Constants.USERSESSION));
%>		
 
<!-- Upgraded Modern Corporate Typography Engine Blueprint Linkages -->
<link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@200;300;400;500;600;700;800;900&display=swap" rel="stylesheet">

<!-- CSS CORE FRAMEWORK DEPENDENCIES -->
<link rel="stylesheet" href="<%=globalContextPath%>/includes/css/custom.css">
<link rel="stylesheet" href="<%=globalContextPath%>/includes/css/bootstrap.min.css">
<link rel="stylesheet" href="<%=globalContextPath%>/includes/fonts/style.css">
<link rel="stylesheet" href="<%=globalContextPath%>/includes/css/main.css"> 
<link rel="stylesheet" href="<%=globalContextPath%>/includes/css/hanvika-admin.css">

<!-- Datepicker Component Assets -->
<link rel="stylesheet" href="<%=globalContextPath%>/includes/vendor/datepicker/css/classic.css" />
<link rel="stylesheet" href="<%=globalContextPath%>/includes/vendor/datepicker/css/classic.date.css" />

<!-- Relational Data Tables Theme Plugins Configurations -->
<link rel="stylesheet" href="<%=globalContextPath%>/includes/vendor/datatables/dataTables.bs4.css" />
<link rel="stylesheet" href="<%=globalContextPath%>/includes/vendor/datatables/dataTables.bs4-custom.css" />
<link rel="stylesheet" href="<%=globalContextPath%>/includes/vendor/datatables/buttons.bs.css" />

<!-- Global Notification Alert Component Assets -->
<link rel="stylesheet" href="<%=globalContextPath%>/includes/vendor/notify/notify-flat.css" />

<script type="text/javascript"> 
var CURRENTUSER = 
{
	ID            : <%=userInfo!=null?userInfo.getId():0%>,
	NAME          : '<%=userInfo!=null?userInfo.getName():""%>',
	EMAIL         : '<%=userInfo!=null?userInfo.getEmailId():""%>',
	MOBILE_NUMBER : '<%=userInfo!=null?userInfo.getMobileNo():""%>',
	ROLE_ID       : '<%=userInfo!=null?(userInfo.getUserType()!=null?userInfo.getUserType().getId():(userInfo.getId()==3?3:(userInfo.getId()==2?2:1))):""%>',
	ROLE_NAME     : '<%=userInfo!=null?(userInfo.getUserType()!=null?userInfo.getUserType().getName():(userInfo.getId()==3?"SECONDARY":(userInfo.getId()==2?"PRIMARY":"ADMIN"))):""%>',
}

var CONSTANTS = 
{
	STATUS : 
	{
		ACTIVE_KEY   : <%=Constants.Status.ACTIVE_KEY%>,
		INACTIVE_KEY : <%=Constants.Status.INACTIVE_KEY%>,
		ACTIVE       : '<%=Constants.Status.ACTIVE%>',
		INACTIVE     : '<%=Constants.Status.INACTIVE%>'
	}
}
</script>
