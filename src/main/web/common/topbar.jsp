<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@page import="java.util.List"%>
<%
    UserInfo userInfo1 = ((UserInfo) session.getAttribute(Constants.USERSESSION));
%>  
<script type="text/javascript">
function signOut()
{	
	localStorage.removeItem("showSettings");
	var curURL = ((location.href).split('Pages/'))[0];
	location.href = curURL + "home?actionName=signout"; 
}

document.addEventListener('DOMContentLoaded', function () {
    var sidebar = document.getElementById('hanvikaSidebar');
    var toggle = document.getElementById('hanvikaSidebarToggle');
    if (!sidebar || !toggle) return;

    var collapsed = localStorage.getItem('hanvika.sidebar.collapsed') === 'true';
    document.body.classList.toggle('sidebar-collapsed', collapsed);
    toggle.setAttribute('aria-expanded', String(!collapsed));

    toggle.addEventListener('click', function () {
        collapsed = !document.body.classList.contains('sidebar-collapsed');
        document.body.classList.toggle('sidebar-collapsed', collapsed);
        localStorage.setItem('hanvika.sidebar.collapsed', String(collapsed));
        toggle.setAttribute('aria-expanded', String(!collapsed));
        toggle.setAttribute('title', collapsed ? 'Expand sidebar' : 'Collapse sidebar');
    });
});
</script>

<style>
/* ======================================= */
/* BRANDED CUSTOM TOPBAR LAYOUT            */
/* ======================================= */
.custom-topbar {
    background: #ffffff;
    height: 70px;
    padding: 0 2rem;
    display: flex;
    align-items: center;
    justify-content: space-between;
    border-bottom: 1px solid #e2e8f0;
    box-shadow: 0 2px 4px rgba(9, 64, 116, 0.02);
}

.topbar-title-area h5 {
    margin: 0;
    font-weight: 700;
    color: #397844; /* Updated to brand Corporate Navy Blue */
    font-family: 'Plus Jakarta Sans', sans-serif;
    font-size: 1.1rem;
}

.topbar-user-link {
    display: flex;
    align-items: center;
    gap: 10px;
    text-decoration: none !important;
    color: #244f36 !important;
    font-weight: 600;
    font-size: 0.95rem;
    padding: 6px 14px;
    border-radius: 50px;
    transition: background-color 0.2s ease;
}

.topbar-user-link:hover {
    background-color: #f1f5f9;
}

.topbar-avatar {
    width: 38px;
    height: 38px;
    border-radius: 50%;
    background: linear-gradient(135deg, #397844 0%, #78a95a 100%); /* Brand Custom Gradient Roll */
    color: #ffffff;
    display: flex;
    align-items: center;
    justify-content: center;
    font-weight: 700;
    font-size: 0.95rem;
    box-shadow: 0 2px 8px rgba(9, 64, 116, 0.2);
    position: relative;
}

.topbar-avatar .status-dot {
    position: absolute;
    bottom: 1px;
    right: 1px;
    width: 10px;
    height: 10px;
    background-color: #78a95a; /* Hanvika status indicator */
    border: 2px solid #ffffff;
    border-radius: 50%;
}

.custom-profile-menu {
    border: 1px solid #e2e8f0 !important;
    border-radius: 16px !important;
    box-shadow: 0 10px 25px -5px rgba(9,64,116,0.1) !important;
    padding: 1rem !important;
    min-width: 240px !important;
    margin-top: 8px !important;
}

.profile-menu-header {
    text-align: center;
    padding-bottom: 0.75rem;
    margin-bottom: 0.5rem;
    border-bottom: 1px solid #f1f5f9;
}

.profile-menu-avatar-wrap {
    width: 50px;
    height: 50px;
    margin: 0 auto 8px auto;
    border-radius: 50%;
    overflow: hidden;
    background-color: #f1f5f9;
}

.profile-menu-avatar-wrap img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.profile-menu-header h6 {
    margin: 0;
    font-weight: 700;
    color: #397844;
}

.profile-action-item {
    display: flex;
    align-items: center;
    gap: 10px;
    padding: 0.6rem 0.8rem;
    color: #ef4444 !important;
    font-weight: 600;
    font-size: 0.9rem;
    text-decoration: none;
    border-radius: 8px;
    transition: background-color 0.15s ease;
}

.profile-action-item:hover {
    background-color: #fef2f2;
}
</style>

<header class="custom-topbar">
    <input type="hidden" name="userID" id="userID" value="<%=userInfo1!=null?userInfo1.getId():""%>">
    <input type="hidden" name="contextPath" id="contextPath" value="<%=request.getContextPath()%>">

    <div class="topbar-heading-group">
        <button type="button" class="sidebar-toggle" id="hanvikaSidebarToggle" aria-label="Toggle navigation sidebar" aria-controls="hanvikaSidebar" aria-expanded="true" title="Collapse sidebar">
            <i class="fa-solid fa-bars" aria-hidden="true"></i>
        </button>
        <div class="topbar-title-area">
        <h5><%= request.getAttribute("pageTitle") != null ? request.getAttribute("pageTitle") : "Hanvika Product Master" %></h5>
        </div>
    </div>

    <div class="dropdown">
        <a href="#" id="userSettings" class="topbar-user-link dropdown-toggle" data-bs-toggle="dropdown" aria-expanded="false">
            <span class="user-name d-none d-sm-inline"><%=userInfo1!=null?userInfo1.getName():""%></span> 
            <span class="topbar-avatar">
                <%=userInfo1!=null?userInfo1.getName().substring(0, 1).toUpperCase():""%>
                <span class="status-dot"></span>
            </span>
        </a>
        
        <ul class="dropdown-menu dropdown-menu-end custom-profile-menu" aria-labelledby="userSettings">
            <li>
                <div class="profile-menu-header">
                    <div class="profile-menu-avatar-wrap">
                        <img src="<%=request.getContextPath()%>/includes/images/user.png" alt="Profile avatar" onerror="this.src='https://cdn-icons-png.flaticon.com/512/149/149071.png';">
                    </div>
                    <h6><%=userInfo1!=null?userInfo1.getName():""%></h6> 
                </div>
            </li>
            <li>
                <a class="dropdown-item profile-action-item" href="#" onclick="signOut();">
                    <i class="fa-solid fa-right-from-bracket"></i> Sign Out
                </a>
            </li>
        </ul>
    </div>
</header>

<div class="ajax-loader" style="display:none;">
	<div class="cv-spinner">
		<span class="spinner"></span>
	</div>
</div>
