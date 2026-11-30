<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hanvika Product Verification</title>
    
    <%
        // Removed duplicate contextPath declaration to eliminate compilation exceptions
        String message = request.getAttribute("message") != null ? (String) request.getAttribute("message") : "";
    %>
    <link rel="icon" type="image/png" href="<%=request.getContextPath() %>/includes/images/HanvikaLogo.png">
    
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    
    <script src="<%=request.getContextPath() %>/includes/js/jquery-3.3.1.js"></script>
    <script src="<%=request.getContextPath() %>/includes/js/validation.min.js"></script>
    <script src="<%=request.getContextPath() %>/includes/js/custom.js"></script>
    
    <style type="text/css">
        @import "<%=request.getContextPath() %>/includes/css/login.css";
        @import "<%=request.getContextPath() %>/includes/css/bootstrap.min.css";
        
        :root {
            /* BRAND CHROMATIC PALETTE EXTRACTED DIRECTLY FROM LOGO */
            --dn-blue: #397844;
            --dn-green: #78a95a;
            --bg-gradient: linear-gradient(135deg, var(--dn-blue) 0%, #13558f 40%, var(--dn-green) 100%);
            --primary-gradient: linear-gradient(135deg, var(--dn-blue) 0%, #10508a 100%);
            --card-bg: rgba(255, 255, 255, 0.94);
            --text-main: #244f36;
            --text-muted: #5c6e80;
        }

        body.login-page-body {
            margin: 0;
            padding: 0;
            height: 100vh;
            width: 100vw;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'Plus Jakarta Sans', sans-serif;
            background: var(--bg-gradient);
            overflow: hidden;
            position: relative;
        }

        /* Ambient brand glow elements for background depth */
        body.login-page-body::before {
            content: '';
            position: absolute;
            width: 350px;
            height: 350px;
            background: var(--dn-green);
            border-radius: 50%;
            filter: blur(140px);
            bottom: 10%;
            right: 15%;
            opacity: 0.35;
            z-index: 1;
        }
        
        body.login-page-body::after {
            content: '';
            position: absolute;
            width: 300px;
            height: 300px;
            background: #1d72b8;
            border-radius: 50%;
            filter: blur(120px);
            top: 15%;
            left: 15%;
            opacity: 0.3;
            z-index: 1;
        }

        /* PREMIUM GLASS CONTAINER WITH INTERACTIVE HOVER ACTIONS */
        .login-card-container {
            background: var(--card-bg);
            backdrop-filter: blur(20px);
            -webkit-backdrop-filter: blur(20px);
            padding: 3rem 2.5rem;
            border-radius: 24px;
            box-shadow: 0 30px 60px -15px rgba(9, 64, 116, 0.35);
            width: 420px;
            max-width: 92%;
            border: 1px solid rgba(255, 255, 255, 0.5);
            position: relative;
            z-index: 10;
            transform: translateY(0);
            transition: transform 0.3s cubic-bezier(0.4, 0, 0.2, 1), 
                        box-shadow 0.3s cubic-bezier(0.4, 0, 0.2, 1) !important;
            will-change: transform, box-shadow;
            animation: slideUpCard 0.6s cubic-bezier(0.16, 1, 0.3, 1);
        }

        /* Micro-zoom and card depth expansion lift when hovering */
        .login-card-container:hover {
            transform: translateY(-5px) scale(1.015) !important;
            box-shadow: 0 40px 75px -20px rgba(9, 64, 116, 0.45) !important;
        }

        @keyframes slideUpCard {
            from { transform: translateY(35px); opacity: 0; }
            to { transform: translateY(0); opacity: 1; }
        }

        .brand-header-area {
            text-align: center;
            margin-bottom: 2.25rem;
        }

        .brand-header-area .logo {
            display: block;
            height: auto;
            width: 100%;
            max-width: 350px;
            object-fit: contain;
            margin: 0 auto 1.25rem;
        }

        .brand-header-area h4 {
            font-weight: 700;
            color: var(--dn-blue);
            font-size: 1.35rem;
            letter-spacing: -0.5px;
            margin-bottom: 0.35rem;
        }

        /* Styled Input Groups components */
        .custom-form-group {
            margin-bottom: 1.5rem;
            position: relative;
        }

        .custom-form-group label {
            font-size: 0.75rem;
            font-weight: 700;
            text-transform: uppercase;
            letter-spacing: 0.6px;
            color: var(--text-muted);
            margin-bottom: 0.5rem;
            display: block;
            text-align: left;
        }

        .input-wrapper {
            position: relative;
        }

        .input-wrapper i.input-icon {
            position: absolute;
            left: 16px;
            top: 50%;
            transform: translateY(-50%);
            color: #94a3b8;
            font-size: 1.05rem;
            transition: color 0.2s ease;
        }

        .form-control-custom {
            width: 100%;
            height: 50px;
            border-radius: 14px !important;
            border: 1px solid #cbd5e1 !important;
            padding: 10px 16px 10px 46px !important;
            font-size: 0.95rem !important;
            font-weight: 500 !important;
            color: var(--text-main) !important;
            background-color: #ffffff !important;
            box-shadow: inset 0 1px 2px rgba(0,0,0,0.01) !important;
            transition: all 0.2s ease-in-out !important;
            box-sizing: border-box;
        }

        .form-control-custom:focus {
            border-color: var(--dn-blue) !important;
            box-shadow: 0 0 0 4px rgba(9, 64, 116, 0.12) !important;
            outline: none;
        }

        .form-control-custom:focus + i.input-icon {
            color: var(--dn-blue);
        }

        /* Toggle visual password handler overlay button */
        .password-toggle-trigger {
            position: absolute !important;
            right: 16px;
            top: 50%;
            transform: translateY(-50%);
            color: #64748b !important;
            font-size: 1.05rem;
            cursor: pointer;
            transition: color 0.2s ease;
            z-index: 5;
        }

        .password-toggle-trigger:hover {
            color: var(--dn-blue) !important;
        }

        /* Action Component Button using full Hanvika green branding */
        .btn-submit-action {
            width: 100%;
            height: 50px;
            border: none;
            border-radius: 14px;
            background: var(--primary-gradient);
            color: #ffffff;
            font-weight: 600;
            font-size: 1rem;
            letter-spacing: 0.3px;
            margin-top: 1rem;
            box-shadow: 0 6px 16px rgba(9, 64, 116, 0.25);
            transition: all 0.2s ease;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .btn-submit-action:hover {
            transform: translateY(-1px);
            box-shadow: 0 8px 22px rgba(9, 64, 116, 0.35);
            filter: brightness(1.08);
        }

        /* Error Banner Toast Styling */
        .login_error_toast {
            position: fixed;
            top: 24px;
            left: 50%;
            transform: translateX(-50%);
            padding: 0.85rem 1.5rem;
            border-radius: 12px;
            background-color: #ef4444;
            color: #ffffff;
            font-size: 0.9rem;
            font-weight: 600;
            display: flex;
            align-items: center;
            gap: 10px;
            box-shadow: 0 10px 15px -3px rgba(239, 68, 68, 0.25);
            opacity: 0;
            transition: opacity 0.3s ease-in-out;
            z-index: 2000;
            max-width: 85%;
        }
    </style>
</head>

<body class="login-page-body">

    <% if(message != null && !message.trim().equals("")) { %>
        <div class="login_error_toast" id="errorToast">
            <i class="fa-solid fa-circle-exclamation"></i>
            <span><%= message.replace("*", "") %></span>
        </div>
    <% } %>

    <form class="login-card-container" id="LoginForm" action="home.htm?actionName=login" method="POST">
        <div class="brand-header-area">
            <img class="logo" src="<%=request.getContextPath()%>/includes/images/HanvikaLogo.png" alt="Hanvika" />
            <h4>Generate  QR Code Interface</h4>
        </div>

        <div class="custom-form-group">
            <label for="userName">User Identity</label>
            <div class="input-wrapper">
                <input type="text" class="form-control-custom" placeholder="Enter username" name="userName" id="userName" autocomplete="off" required>
                <i class="fa-solid fa-user input-icon"></i>
            </div>
        </div>

        <div class="custom-form-group">
            <label for="password">Security Credential</label>
            <div class="input-wrapper" id="show_hide_password">
                <input type="password" class="form-control-custom" placeholder="Enter password" name="password" id="password" required>
                <i class="fa-solid fa-lock input-icon"></i>
                <i class="fa-solid fa-eye-slash password-toggle-trigger" id="iconId"></i>
            </div>
        </div> 

        <button type="submit" class="btn-submit-action">
            <i class="fa-solid fa-right-to-bracket me-2"></i>Login
        </button>
    </form>

    <script type="text/javascript">
        $(document).ready(function() {
            $("#iconId").on('click', function(event) {
                event.preventDefault();
                var passwordInput = $('#show_hide_password input');
                var toggleIcon = $('#iconId');
                
                if (passwordInput.attr("type") === "text") {
                    passwordInput.attr('type', 'password');
                    toggleIcon.addClass("fa-eye-slash").removeClass("fa-eye");
                } else {
                    passwordInput.attr('type', 'text');
                    toggleIcon.removeClass("fa-eye-slash").addClass("fa-eye");
                }
            });
            
            var errorBanner = $('#errorToast');
            if (errorBanner.length) {
                errorBanner.css('opacity', 1);
                setTimeout(function() {
                    errorBanner.fadeOut(400, function() {
                        $(this).remove();
                    });
                }, 5000);
            }
        });
    </script>
</body>
</html>
