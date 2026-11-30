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
:root{--hanvika-green:#4d8c46;--hanvika-deep:#28613c;--hanvika-pale:#f0f7e9}.sidebar-wrapper{background:#fff;height:100vh;width:260px;min-width:260px;border-right:1px solid #e4eddf;display:flex;flex-direction:column;box-shadow:4px 0 24px #28613c0d}.sidebar-brand{height:90px;display:flex;align-items:center;justify-content:flex-start;padding:0 22px;border-bottom:1px solid #eef3ea}.sidebar-brand img{display:block;width:100%;max-width:210px;height:auto;object-fit:contain}.sidebar-nav-container{padding:24px 16px}.sidebar-menu{list-style:none;margin:0;padding:0}.sidebar-link,.sidebar-submenu-link{display:flex;align-items:center;gap:12px;padding:13px 14px;border-radius:12px;color:#435546;text-decoration:none;font-weight:600}.sidebar-submenu-link{margin:5px 0 5px 12px;font-weight:500}.sidebar-link:hover,.sidebar-submenu-link:hover,.sidebar-submenu-link.active-sub{background:#eef7e9;color:var(--hanvika-deep)}
</style>
<aside class="sidebar-wrapper"><div class="sidebar-brand"><a href="<%=request.getContextPath()%>/Pages/ProductDashboard.jsp"><img src="<%=request.getContextPath()%>/includes/images/HanvikaLogo.png" alt="Hanvika" /></a></div><nav class="sidebar-nav-container"><ul class="sidebar-menu"><% if(roleId==1){ %><li><a class="sidebar-submenu-link" id="ProductDashboardMenu" href="<%=request.getContextPath()%>/Pages/ProductDashboard.jsp"><i class="fa-solid fa-chart-pie"></i> Dashboard</a></li><li><a class="sidebar-submenu-link" id="CentralProductMasterMenu" href="<%=request.getContextPath()%>/Pages/CentralDBProductMaster.jsp"><i class="fa-solid fa-box"></i> Product Master</a></li><li><a class="sidebar-submenu-link" id="CompanyMasterMenu" href="<%=request.getContextPath()%>/Pages/CompanyMaster.jsp"><i class="fa-solid fa-building"></i> Company Master</a></li><li><a class="sidebar-submenu-link" id="UserMasterMenu" href="<%=request.getContextPath()%>/Pages/UserMaster.jsp"><i class="fa-solid fa-users"></i> User Master</a></li><% } %></ul></nav></aside>
