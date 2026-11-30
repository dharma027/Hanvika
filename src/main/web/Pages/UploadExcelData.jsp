<%@page import="org.codehaus.jackson.map.ObjectMapper"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%-- <%@ include file="/common/common.jsp"%> --%>
<%@ include file="/common/common.jsp"%>
<script type="text/javascript">
var forcedLogout	=	'<%=session.getAttribute("FORCEDLOGOUT")%>';
var refresh			=	'<%=request.getParameter("r")%>';
var FC_PWD_FLAG = 0;
</script>
</head>
<body id="page-top" class="hanvika-admin-page">
	<%@ include file="/common/topbar.jsp"%>
	<div class="container-fluid">
	<%@ include file="/common/menu.jsp"%>
	<div class="main-container">
		<!-- Page header start -->
		<div class="page-header">
			<ol class="breadcrumb">
				<li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/home">Home</a></li>
				<li class="breadcrumb-item active">EXCEL UPLOAD</li>
			</ol>
		</div>
		<!-- Page header end -->

		<!-- Content wrapper start -->
		<div class="content-wrapper"> 
			<!-- Fixed body scroll start -->
			<div class="fixedBodyScroll">
				<div class="row justify-content-center gutters  mb-4"> 
					<div class="col-xl-7 col-lg-7 col-md-8 col-sm-10">
						<div class="modal-body">
						<form id="parentSchoolExcelForm" method="POST" class="myform" name="parentSchoolExcelForm">
							<div class="col-md-8 mb-8">
								<div class="form-group">
									<label for="currMap"></label>
									<input type="file" class="form-control" id="multipartFile" name="multipartFile" style=" margin-top: -5px; margin-left: 8rem;"   accept=".csv, .xls, .xlsx, text/csv, application/csv,
											text/comma-separated-values, application/csv, application/excel,
											application/vnd.msexcel, text/anytext, application/vnd. ms-excel,
											application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"><!-- accept=".xlsx" -->
									</div>
									</div>
									<div class="col-md-5 mb-5">
									<div class="form-group">
									<input type="button" id="btnFileUpload" class="btn-primary btn btn-info float-right btnFileUpload" style=" margin-top: -5px; position: absolute; margin-left: 8rem;" value="Upload" />
								</div>
							</div>
			           	</form>
						</div>
						</div>
						<div class="notify-notifications clearfix">
							<div id="messages"></div>
						</div>
				</div>
				 
				 
				
				
			
			<!-- Fixed body scroll end -->
		</div>
		<!-- Content wrapper end -->

	</div> 
	<%@ include file="/common/footer.jsp"%>
	<script src="<%=request.getContextPath()%>/includes/MasterJs/ExcelUpload.js"></script>
	<script>
	$("#settingsDropdown").addClass('active-page');
	</script>
	</div>
</body>
</html>
