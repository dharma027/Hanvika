<%@page import="org.codehaus.jackson.map.ObjectMapper"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@ include file="/common/common.jsp"%>
<script type="text/javascript">
var forcedLogout	=	'<%=session.getAttribute("FORCEDLOGOUT")%>';
var refresh			=	'<%=request.getParameter("r")%>';
var FC_PWD_FLAG = 0;

var FC_PWD_FLAG = 0;
function checkAlreadyLoggedIn()
{
	var roleId=CURRENTUSER.ROLE_ID;
	if (!FC_PWD_FLAG)
	{
		var isSessionExists = 0;
		 $.ajax({
			  url: " ./sessionHandler?date=" + new Date()
			  ,waitMsg	: 'Checking the session info....'
			  ,success: function(resp)
			  { 
				  isSessionExists = resp;
					console.log("isSessionExists:::"+isSessionExists);
					console.log("forcedLogout:::"+forcedLogout);
					console.log("refresh:::"+refresh);
					if (isSessionExists == "1")
					{
						if (forcedLogout == "1" && refresh == "1")
						{
							alert('Another User has logged in with your credentials and his session is forcefully destroyed while you logged in.')
						}
					}
					else
					{
						location.href = "https://sc.coid.in/";
					}
			  }
		 });
	}
} 
</script>
</head>
<style>
.table .td-actions {
     
    justify-content: flex-start !important;
}
.customaddbtn{
	font-size: 22px;
    color: #367036;
    vertical-align: sub;
}
</style>
<body id="page-top" class="hanvika-admin-page"> 
	<div class="ajax-loader" style="display:none;">
		<div class="cv-spinner">
			<span class="spinner"></span>
		</div>
	</div>
	<%@ include file="/common/topbar.jsp"%>
	<div class="container-fluid">
		<%@ include file="/common/menu.jsp"%>
		<div class="main-container">
			<!-- Page header start -->
			<div class="page-header">
				<ol class="breadcrumb">
					<li class="breadcrumb-item">Home</li>
					<li class="breadcrumb-item active">Generate Codes</li>
				</ol> 
			</div>  
			<!-- Content wrapper start -->
			<div class="content-wrapper"> 
				 	<h3 class="text-center"> Seeds Unique Code Generation</h3>
			</div>
		 </div> 
		</div>
		 
	<%@ include file="/common/footer.jsp"%>
		<script src="<%=request.getContextPath()%>/includes/MasterJs/GenerateCodesGrid.js"></script>
	</div>
</body>
<script>
$(document).ready(function() {
	var path = $('#contextPath').val();
	var roleId = CURRENTUSER.ROLE_ID;
	var roleName = (CURRENTUSER.ROLE_NAME || '').toUpperCase();
	if (roleId == 3 || roleName.indexOf('SECONDARY') !== -1) {
		location.href = path + "/Pages/SecondaryCodesGrid.jsp";
	} else if (roleId == 2 || roleName.indexOf('PRIMARY') !== -1) {
		location.href = path + "/Pages/PrimaryCodesGrid.jsp";
	} else {
		location.href = path + "/Pages/ProductDashboard.jsp";
	}
});
</script>
</html>
