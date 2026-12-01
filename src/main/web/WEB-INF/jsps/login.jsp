<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="theme-color" content="#063b56">
    <title>Sign in | Hanvika Product Verification</title>
    <link rel="icon" type="image/png" href="<%=request.getContextPath()%>/includes/images/HanvikaLogo.png">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/includes/css/all.min.css?v=20261201-icons">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/includes/css/login.css?v=20261201-height-fix1">
    <script src="<%=request.getContextPath()%>/includes/js/jquery-3.3.1.js"></script>
    <%
        String message = request.getAttribute("message") != null ? (String) request.getAttribute("message") : "";
        boolean showLoginError = message != null && !message.trim().isEmpty() && !"You successfully logged out".equalsIgnoreCase(message.trim()) && !"Session Unavailable".equalsIgnoreCase(message.trim());
    %>
</head>
<body class="login-page-body">
    <main class="login-shell">
        <aside class="login-story" aria-label="Hanvika product verification">
            <div class="story-brand">
                <img src="<%=request.getContextPath()%>/includes/images/HanvikaLogo.png" alt="Hanvika Organic Innovations">
                <span class="story-brand-caption">ORGANIC INNOVATIONS</span>
            </div>

            <div class="story-copy">
                <p class="story-eyebrow"><span></span> ENTERPRISE AGRI-TECH</p>
                <h1>Product Verification<br>&amp; Admin Portal</h1>
                <p class="story-description">Verify <span aria-hidden="true">·</span> Manage <span aria-hidden="true">·</span> Trace <span aria-hidden="true">·</span> Ensure Quality</p>
            </div>

            <div class="story-benefits" aria-label="Portal capabilities">
                <div><i class="fas fa-qrcode" aria-hidden="true"></i><span>Product<br>Verification</span></div>
                <div><i class="fas fa-layer-group" aria-hidden="true"></i><span>Batch<br>Management</span></div>
                <div><i class="fas fa-chart-bar" aria-hidden="true"></i><span>Compliance<br>&amp; Reports</span></div>
                <div><i class="fas fa-users" aria-hidden="true"></i><span>User<br>Administration</span></div>
            </div>
        </aside>

        <section class="login-main" aria-label="Sign in">
            <div class="login-card-container">
                <div class="brand-header-area">
                    <p class="login-kicker">SECURE ENTERPRISE PORTAL</p>
                    <h2>Sign in to Hanvika</h2>
                    <p>Enter your account details to continue</p>
                </div>

                <% if (showLoginError) { %>
                    <div class="login-error" id="errorToast" role="alert">
                        <i class="fas fa-exclamation-circle" aria-hidden="true"></i>
                        <span><%=message.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;").replace("*", "")%></span>
                    </div>
                <% } %>

                <form id="LoginForm" class="login-form" action="home.htm?actionName=login" method="POST" autocomplete="on">
                    <div class="custom-form-group">
                        <label class="login-form-label" for="userName">Username</label>
                        <div class="input-wrapper">
                            <i class="fas fa-user input-icon" aria-hidden="true"></i>
                            <input type="text" class="form-control-custom" placeholder="Username" aria-label="Username" name="userName" id="userName" autocomplete="username" required>
                        </div>
                    </div>
                    <div class="custom-form-group">
                        <label class="login-form-label" for="password">Password</label>
                        <div class="input-wrapper">
                            <i class="fas fa-lock input-icon" aria-hidden="true"></i>
                            <input type="password" class="form-control-custom" placeholder="Password" aria-label="Password" name="password" id="password" autocomplete="current-password" required>
                            <button class="password-toggle-trigger" type="button" id="togglePassword" aria-label="Show password" aria-pressed="false">
                                <i class="fas fa-eye" aria-hidden="true"></i>
                            </button>
                        </div>
                    </div>
                    <button type="submit" class="btn-submit-action">
                        <i class="fas fa-sign-in-alt" aria-hidden="true"></i><span>Sign in</span>
                    </button>
                </form>

                <div class="login-security-note"><strong>Secure Enterprise Portal</strong><span>Role-based access <b aria-hidden="true">·</b> Encrypted &amp; Audited</span></div>
                <p class="login-powered-by">Powered by <strong>DN Tech Solutions</strong></p>
            </div>
        </section>
    </main>

    <script>
        (function () {
            var toggle = document.getElementById('togglePassword');
            var password = document.getElementById('password');
            if (toggle && password) {
                toggle.addEventListener('click', function () {
                    var show = password.type === 'password';
                    password.type = show ? 'text' : 'password';
                    toggle.setAttribute('aria-label', show ? 'Hide password' : 'Show password');
                    toggle.setAttribute('aria-pressed', String(show));
                    toggle.innerHTML = '<i class="fas ' + (show ? 'fa-eye-slash' : 'fa-eye') + '" aria-hidden="true"></i>';
                });
            }
        }());
    </script>
</body>
</html>
