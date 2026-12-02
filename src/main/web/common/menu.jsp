<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@page import="java.util.List"%>
<%
	String roleName="";	
	Long roleId=0l;
	UserInfo userInfo2 = ((UserInfo) session.getAttribute(Constants.USERSESSION));
	if(userInfo2!=null){
		if (userInfo2.getUserType() != null) {
			roleName = userInfo2.getUserType().getName();
			roleId = userInfo2.getUserType().getId();
		} else {
			if (userInfo2.getId() == 3 || "secondary".equalsIgnoreCase(userInfo2.getEmpId())) {
				roleId = 3L;
				roleName = "SECONDARY";
			} else if (userInfo2.getId() == 2 || "primary".equalsIgnoreCase(userInfo2.getEmpId())) {
				roleId = 2L;
				roleName = "PRIMARY";
			} else {
				roleId = 1L;
				roleName = "ADMIN";
			}
		}
	}
	else
		response.sendRedirect(request.getContextPath()+"/login?code=3");
%>
<style>
:root{--hanvika-green:#397844;--hanvika-deep:#205532;--hanvika-pale:#f3f8ef}.sidebar-wrapper{background:#fff;height:100vh;width:260px;min-width:260px;border-right:1px solid #e4eddf;display:flex;flex-direction:column;box-shadow:4px 0 24px #28613c0d}.sidebar-brand{height:90px;display:flex;align-items:center;justify-content:flex-start;padding:0 22px;border-bottom:1px solid #eef3ea}.sidebar-brand img{display:block;width:100%;max-width:210px;height:auto;object-fit:contain}.sidebar-nav-container{padding:24px 16px}.sidebar-menu{list-style:none;margin:0;padding:0}.sidebar-link,.sidebar-submenu-link{display:flex;align-items:center;gap:12px;padding:13px 14px;border-radius:12px;color:#435546;text-decoration:none;font-weight:600}.sidebar-submenu-link{margin:5px 0 5px 12px;font-weight:500}.sidebar-link:hover,.sidebar-submenu-link:hover,.sidebar-submenu-link.active-sub{background:#eef7e9;color:var(--hanvika-deep)}
</style>
<aside class="sidebar-wrapper" id="hanvikaSidebar"><div class="sidebar-brand"><a href="<%=request.getContextPath()%>/Pages/ProductDashboard.jsp"><img src="<%=request.getContextPath()%>/includes/images/HanvikaLogo.png" alt="Hanvika" /></a></div><nav class="sidebar-nav-container"><ul class="sidebar-menu"><% if(roleId==1){ %><li><a class="sidebar-submenu-link<%=request.getRequestURI().endsWith("/ProductDashboard.jsp") ? " active-sub" : ""%>" id="ProductDashboardMenu" title="Dashboard" href="<%=request.getContextPath()%>/Pages/ProductDashboard.jsp" <%=request.getRequestURI().endsWith("/ProductDashboard.jsp") ? "aria-current=\"page\"" : ""%>><i class="fa-solid fa-chart-pie"></i><span>Dashboard</span></a></li><li><a class="sidebar-submenu-link<%=request.getRequestURI().endsWith("/CentralDBProductMaster.jsp") ? " active-sub" : ""%>" id="CentralProductMasterMenu" title="Product Master" href="<%=request.getContextPath()%>/Pages/CentralDBProductMaster.jsp" <%=request.getRequestURI().endsWith("/CentralDBProductMaster.jsp") ? "aria-current=\"page\"" : ""%>><i class="fa-solid fa-box"></i><span>Product Master</span></a></li><li><a class="sidebar-submenu-link<%=request.getRequestURI().endsWith("/CompanyMaster.jsp") ? " active-sub" : ""%>" id="CompanyMasterMenu" title="Company Master" href="<%=request.getContextPath()%>/Pages/CompanyMaster.jsp" <%=request.getRequestURI().endsWith("/CompanyMaster.jsp") ? "aria-current=\"page\"" : ""%>><i class="fa-solid fa-building"></i><span>Company Master</span></a></li><li><a class="sidebar-submenu-link<%=request.getRequestURI().endsWith("/UserMaster.jsp") ? " active-sub" : ""%>" id="UserMasterMenu" title="User Master" href="<%=request.getContextPath()%>/Pages/UserMaster.jsp" <%=request.getRequestURI().endsWith("/UserMaster.jsp") ? "aria-current=\"page\"" : ""%>><i class="fa-solid fa-users"></i><span>User Master</span></a></li><% } %></ul></nav></aside>
