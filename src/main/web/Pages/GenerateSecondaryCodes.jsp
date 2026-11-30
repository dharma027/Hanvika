<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%
    UserInfo currentUserObj = (UserInfo) session.getAttribute(Constants.USERSESSION);
    if (currentUserObj != null && currentUserObj.getUserType() != null && currentUserObj.getUserType().getId() == 2) {
        response.sendRedirect(request.getContextPath() + "/Pages/PrimaryCodesGrid.jsp");
        return;
    }
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add New Generate Secondary Codes</title>
    
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>
<style>
    :root {
        --bg-gradient: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
        --primary-gradient: linear-gradient(135deg, #094074 0%, #10508a 100%);
        --secondary-color: #0f172a;
        --card-bg: rgba(255, 255, 255, 0.9);
        --card-border: rgba(255, 255, 255, 0.4);
        --shadow-md: 0 10px 15px -3px rgb(0 0 0 / 0.06), 0 4px 6px -4px rgb(0 0 0 / 0.06);
    }

    body {
        margin: 0;
        padding: 0;
        font-family: 'Plus Jakarta Sans', sans-serif;
        background: var(--bg-gradient);
        background-attachment: fixed;
        color: #334155;
        min-height: 100vh;
    }

    /* SOLID STRUCTURAL WINDOW WRAPPERS: 
       Enforces a balanced flex layout side-by-side with the left menu.
    */
    .dashboard-container {
        display: flex !important;
        flex-direction: row !important;
        min-height: 100vh;
        width: 100vw;
        overflow: hidden !important;
    }

    .main-wrapper {
        display: flex;
        flex-direction: column;
        height: 100vh;
        flex: 1;
        overflow: hidden;
    }

    /* SCROLL MANAGEMENT CONTAINER:
       Locks the scrolling views dynamically right above the fixed base footer bar.
    */
    .main-content {
        padding: 2rem;
        overflow-y: auto !important;
        flex: 1 !important;
    }

    /* Breadcrumbs Normalization Styling */
    .custom-breadcrumb {
        margin: 0 0 1.5rem 0;
        padding: 0;
        background: transparent;
        font-size: 0.85rem;
    }
    .custom-breadcrumb .breadcrumb-item a {
        color: #64748b;
        text-decoration: none;
        font-weight: 500;
    }
    .custom-breadcrumb .breadcrumb-item.active {
        color: #094074;
        font-weight: 600;
    }

    /* Premium Form Card Layout Wrappers */
    .glass-card {
        background: var(--card-bg);
        backdrop-filter: blur(16px);
        -webkit-backdrop-filter: blur(16px);
        border: 1px solid var(--card-border);
        border-radius: 16px;
        box-shadow: var(--shadow-md);
        padding: 2rem;
    }

    .form-section-title {
        color: var(--secondary-color);
        font-weight: 700;
        font-size: 1.35rem;
        letter-spacing: -0.5px;
    }

    /* Form Labels & Controls Properties */
    .form-group label {
        font-weight: 600;
        font-size: 0.8rem;
        text-transform: uppercase;
        letter-spacing: 0.5px;
        color: #475569;
        margin-bottom: 0.5rem;
        display: block;
    }

    .form-control, .form-select {
        border-radius: 10px !important;
        border: 1px solid #cbd5e1 !important;
        padding: 0.625rem 1rem !important;
        font-size: 0.925rem !important;
        font-weight: 500 !important;
        color: #1e293b !important;
        background-color: #ffffff;
        box-shadow: 0 1px 2px rgba(0,0,0,0.02) !important;
        transition: border-color 0.2s ease, box-shadow 0.2s ease !important;
    }

    .form-control:focus, .form-select:focus {
        border-color: #094074 !important;
        box-shadow: 0 0 0 4px rgba(9, 64, 116, 0.15) !important;
    }

    .form-control:disabled {
        background-color: #f8fafc !important;
        color: #94a3b8 !important;
        border-style: dashed !important;
    }

    .hintText {
        font-size: 0.775rem;
        color: #64748b;
        margin-top: 0.35rem;
        display: block;
    }

    /* Action Trigger Controls Button Layout */
    .btn-generate {
        background: var(--primary-gradient);
        color: #ffffff !important;
        font-weight: 600;
        font-size: 0.95rem;
        padding: 0.75rem 2rem;
        border-radius: 10px;
        border: none;
        box-shadow: 0 4px 12px rgba(9, 64, 116, 0.2);
        transition: all 0.2s ease;
        display: inline-flex;
        align-items: center;
        gap: 8px;
    }

    .btn-generate:hover:not(:disabled) {
        transform: translateY(-1px);
        box-shadow: 0 6px 16px rgba(9, 64, 116, 0.3);
    }

    .btn-generate:disabled {
        background: #cbd5e1;
        box-shadow: none;
        cursor: not-allowed;
        opacity: 0.7;
    }

    /* Processing Screen overlay backdrop setup */
    .loader-overlay, .ajax-loader2 {
        position: fixed; top: 0; left: 0; width: 100%; height: 100%;
        background: rgba(15, 23, 42, 0.45); backdrop-filter: blur(4px);
        z-index: 9999; display: none; align-items: center; justify-content: center;
    }

    .progress_img {
        width: 80px;
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
    }

    @media(max-width: 992px) {
        .dashboard-container { flex-direction: column !important; }
    }
</style>
<body id="page-top" class="hanvika-admin-page">
    <div class="ajax-loader2" id="formSubmitLoader">
        <div class="spinner-border text-primary" style="width: 3.5rem; height: 3.5rem;" role="status">
            <span class="visually-hidden">Generating Secondary Codes...</span>
        </div>
    </div>

    <div class="dashboard-container">
        <%@ include file="/common/menu.jsp"%>
        
        <div class="main-wrapper">
            <%-- Dynamic header title configuration parameters context line mapping --%>
            <% request.setAttribute("pageTitle", "Initialize Secondary Code Batch Generation"); %>
            <%@ include file="/common/topbar.jsp"%>
            
            <main class="main-content">
                <ol class="breadcrumb custom-breadcrumb">
                    <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/home">Home</a></li>
                    <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/Pages/SecondaryCodesGrid.jsp">Secondary Batches</a></li>
                    <li class="breadcrumb-item active">Add New Generate Secondary Codes</li>
                </ol>

                <div class="row justify-content-center">
                    <div class="col-xl-10 col-lg-11 col-md-12">
                        <div class="glass-card">
                            <div class="d-flex align-items-center gap-3 mb-4 border-bottom pb-3">
                                <div class="bg-primary-subtle text-primary rounded-3 p-2.5 inline-flex" style="width:42px; height:42px; align-items:center; justify-content:center;">
                                    <i class="fa-solid fa-gears fa-lg"></i>
                                </div>
                                <h4 class="form-section-title m-0">Secondary Codes Generation Configuration Engine</h4>
                            </div>

                            <form id="secondaryCodeGenerationForm">
                                <input type="hidden" id="companyid" name="companyid" value="">
                                
                                <div class="row g-4 mb-4">
                                    <div class="col-md-4">
                                        <div class="form-group">
                                            <label for="companyList">Company Profile</label>
                                            <select class="form-select" id="companyList" name="companyList">
                                                <option value="" hidden>Select Company Name</option>
                                            </select>
                                        </div>
                                    </div>
                                    
                                    <div class="col-md-4">
                                        <div class="form-group">
                                             <label for="companyId">Company Identifier Code</label>
                                             <select class="form-select" id="companyId" name="companyId">
                                                    <option value="" hidden></option>
                                            </select>
                                        </div>
                                    </div>
                                    
                                    <div class="col-md-4">
                                        <div class="form-group">
                                             <label for="plant_list">Production Plant Unit</label>
                                             <select class="form-select" id="plant_list" name="plant_list">
                                                    <option value="" hidden></option>
                                            </select>
                                        </div>
                                    </div> 
                                </div>

                                <div class="row g-4 mb-4"> 
                                    <div class="col-md-4">
                                        <div class="form-group">
                                            <label for="plantID">System Plant Code</label> 
                                            <input type="text" class="form-control" id="plantID" name="plantID" required autocomplete="off" disabled>
                                        </div>
                                    </div>
                                    <div class="col-md-4">
                                        <div class="form-group">  
                                             <label for="lineName">Production Line Designation</label>
                                             <select class="form-select" id="lineName" name="lineName">
                                                <option value="" hidden></option>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="col-md-4">
                                        <div class="form-group">
                                            <label for="lineid">System Line Code</label> 
                                            <input type="text" class="form-control" id="lineid" name="lineid" required autocomplete="off" disabled>
                                        </div>
                                    </div>
                                </div>

                                <div class="row g-4 mb-5">
                                    <div class="col-md-4">
                                        <div class="form-group">
                                            <label for="yearsList">Operational Production Year</label> 
                                            <select class="form-select" id="yearsList" name="yearsList">
                                                <option value="" hidden>Select Target Year</option>
                                            </select>
                                        </div>
                                    </div>
                                    <div class="col-md-4">
                                        <div class="form-group">
                                            <label for="noofLots">Allocation Size (No of Lots)</label> 
                                            <input type="number" class="form-control" id="noofLots" name="noofLots" placeholder="e.g. 1" min="1" max="100" required autocomplete="off">
                                            <span class="hintText"><i class="fa-solid fa-circle-info me-1"></i>(Each lot contains <b>50,000</b> codes)</span>
                                        </div>
                                    </div> 
                                </div>  
                                
                                <div class="d-flex justify-content-end border-top pt-3">
                                    <button type="button" id="ServerCompanySubmit" name="ServerCompanySubmit" class="btn btn-generate" disabled>
                                        <i class="fa-solid fa-bolt-lightning"></i> Initialize Secondary Code Generation
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>

                <div class="notify-notifications clearfix">
                    <div id="messages"></div>
                </div>
            </main>
            
            <%@ include file="/common/footer.jsp"%>
        </div>
    </div>
    <script src="<%=request.getContextPath()%>/includes/MasterJs/GenerateSecondaryCodes.js"></script>
</body>
</html>
