<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Hanvika</title>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="charset=UTF-8" />
<%
	String contextPath = request.getContextPath();
	String message = request.getAttribute("message") != null
			? "*" + (String) request.getAttribute("message")
			: "";
%>
<link rel="stylesheet"
	href="<%=contextPath%>/includes/css/bootstrap.min.css">
<script src="<%=contextPath%>/includes/js/popper.min.js"></script>
<script src="<%=contextPath%>/includes/js/jquery-3.3.1.js"></script>
<script src="<%=contextPath%>/includes/js/bootstrap.bundle.min.js"></script>
<script src="<%=contextPath%>/includes/customJs/location.js"></script>
<link
	href="https://fonts.googleapis.com/css?family=Roboto:300,400,500,700"
	rel="stylesheet">
<link rel="icon" type="image/png"
	href="<%=request.getContextPath()%>/includes/images/HanvikaLogo.png">
<style type="text/css">
@import url('https://fonts.googleapis.com/css?family=Open+Sans');

* {
	font-family: 'Open Sans', sans-serif;
}

#getlocBtn {
	display: block;
	margin: 0 auto;
}

.progress_img {
	width: 75px;
	height: 75px;
}

.ajax-loader {
	position: fixed;
	top: 45%;
	z-index: 100;
	width: 100%;
	height: 100%;
	left: 45%;
	right: 45%;
	display: none;
}

#error {
	color: red;
	font-size: 12px;
}

.productLogo {
	width: 90px;
	position: absolute;
	top: 1rem;
	left: 1rem;
}

body {
	margin: 0;
	padding: 0;
	background: #9fc8e2;
}

.main-container {
	width: 100%;
	height: 100vh;
	transition: 0.4s linear;
}

.box {
	width: 400px;
	position: absolute;
	top: 50%;
	left: 50%;
	transform: translate(-50%, -50%);
	background: #f8f9fa;
	padding: 40px;
	box-sizing: border-box;
	box-shadow: 0px 15px 25px rgb(159, 200, 226);
	border-radius: 10px;
	border: 1px solid #0c75ba;
}

.box2 {
	width: 600px;
	position: absolute;
	top: 50%;
	left: 50%;
	transform: translate(-50%, -50%);
	background: #f8f9fa;
	padding: 40px;
	box-sizing: border-box;
	box-shadow: 0px 15px 25px rgb(159, 200, 226);
	border-radius: 10px;
	border: 1px solid #0c75ba;
}

.logo {
	width: 220px;
}

.box h2 {
	margin: 0 0 30px;
	padding: 0;
	color: #fff;
	text-align: center;
}

.box p {
	margin-bottom: 0;
}

.box p:nth-child(even) {
	margin-top: 0;
}

.box a {
	color: #9a9d9e;
	font-size: 12px;
	text-decoration: none;
}

.box .input-box {
	position: relative;
}

.box .input-box input {
	width: 100%;
	padding: 10px 0;
	font-size: 14px;
	margin-bottom: 30px;
	color: #212529;
	border: none;
	border-bottom-style: solid;
	outline: none;
	letter-spacing: 1px;
	background: transparent;
}

.box .input-box label {
	position: absolute;
	color: #212529;
	top: 0;
	left: 0;
	padding: 10px 0;
	font-size: 13px;
	pointer-events: none;
	transition: .5s;
}

.box .input-box input:focus ~ label, .box .input-box input:valid ~ label
	{
	top: -18px;
	left: 0;
	color: #03a9f4;
	font-size: 12px;
}

.valid-img {
	display: block;
	margin: 0 auto;
	width: 50px;
}

.invalid-img {
	display: block;
	margin: 0 auto;
	width: 50px;
}

.box input[type=submit] {
	background: #03a9f4;
	border: none;
	outline: none;
	color: #fff;
	padding: 7px 16px;
	cursor: pointer;
	border-radius: 5px;
	float: right;
}

.table td, .table th {
	padding: 0.5rem;
	width: 50%;
}

.table img {
	max-width: 100px;
	max-height: 100px;
}

table {
	height: 350px;
}

tbody {
	overflow-y: scroll;
	height: 340px;
	width: 90%;
	position: absolute;
}

@media ( max-width : 768px) {
	.box {
		width: 350px;
	}
	.box2 {
		width: 99%;
		padding: 20px;
	}
	.headingText {
		font-weight: 600;
		font-size: 17px;
	}
	.valid-img, .invalid-img {
		width: 30px;
	}
}

@media ( max-width : 320px) {
	.box {
		width: 310px;
	}
	.box2 {
		width: 310px;
		height: auto;
		font-size: 12px;
	}
	.headingText {
		font-size: 14px;
		font-weight: 600;
	}
	.valid-img, .invalid-img {
		width: 30px;
	}
}

#cautionarySymbol, #customerCare, #antidote {
	text-align: left;
	letter-spacing: 0px;
}

.pdf-container {
	width: 90%;
	margin: 40px auto;
	background: #ffffff;
	padding: 30px;
	border-radius: 12px;
	box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
	position: relative;
}

.pdf-logo {
	width: 120px;
	position: absolute;
	top: 20px;
	left: 20px;
}

.pdf-heading {
	margin-top: 40px;
	font-weight: 600;
	color: #0c75ba;
}

.pdf-wrapper {
	margin-top: 30px;
	border: 1px solid #ddd;
	border-radius: 8px;
	overflow: hidden;
}
</style>
</head>
<body>
	<div class="ajax-loader" style="display: none;">
		<img src="<%=contextPath%>/includes/images/progress_new.gif"
			class="progress_img">
	</div>
	<div class="container">
		<!-- Location Modal -->
		<div class="modal fade" id="Location">
			<div class="modal-dialog modal-dialog-centered">
				<div id="locationModal" class="modal-content" style="display: none">
					<div class="modal-body p-4">
						<input type="hidden" id="area" name="area" value=""> <input
							type="hidden" id="state" name="state" value=""> <input
							type="hidden" id="pincode" name="pincode" value=""> <input
							type="hidden" id="lat" name="lat" value=""> <input
							type="hidden" id="long" name="long" value=""> <input
							type="hidden" id="city" name="city" value=""> <input
							type="hidden" id="district" name="district" value=""> <input
							type="hidden" id="subDistrict" name="subDistrict" value="">
						<input type="hidden" id="locality" name="locality" value="">
						<input type="hidden" id="subLocality" name="subLocality" value="">
						<input type="hidden" id="subSubLocality" name="subSubLocality"
							value=""> <input type="hidden" id="street" name="street"
							value=""> <input type="hidden" id="village"
							name="village" value=""> <span id="errorMessage"
							style="text-align: center"></span>
						<p id="successMessage">Hello, user! In order to offer you a
							more personalized experience, we kindly request to click on
							continue.</p>
						<button type="button" id="getlocBtn" class="btn btn-success">Continue</button>
					</div>
				</div>
			</div>
		</div>

		<!-- Name + Mobile Login Form -->
		<div id="main" class="main-container logged-in" style="display: none;">
			<div class="box">
				<h2>
					<img src="<%=contextPath%>/includes/images/HanvikaLogo.png"
						class="img-fluid logo" id="logoImageHome">
				</h2>
				<div class="input-box">
					<input type="text" id="uname" name="uname" required
						autocomplete="off" maxlength="40"> <label>Name</label>
				</div>
				<div class="input-box">
					<input type="tel" id="mobno" name="mobno" maxlength="10" required>
					<span id="mobno-error" style="color: red;"></span> <label>Mobile
						Number</label>
				</div>
				<input id="submit" type="submit" value="Verify"
					class="farmerdetails"> <span id="error"></span>
			</div>
		</div>

		<!-- Product Details -->
		<div id="product-details" style="display: none;">
			<div class="box2 pt-2 mt-4">
				<h6 class="text-center pt-2" style="margin-top: revert;">
					<strong>AN ISO 9001-2015 CERTIFIED COMPANY</strong>
				</h6>
				<h2>
					<img src="<%=contextPath%>/includes/images/HanvikaLogo.png"
						class="img-fluid productLogo" id="logoImage">
				</h2>
				<c:choose>
					<c:when test="${genuine == '1'}">
						<h4 style="color: green;" class="text-center pt-4 headingText"
							id="displayText">This is a genuine Hanvika product</h4>
						<span><img src="<%=contextPath%>/includes/images/valid.png"
							class="valid-img"></span>
					</c:when>
					<c:when test="${genuine == '2'}">
						<h4 style="color: #28a745;" class="text-center pt-4 headingText"
							id="displayText">This is a genuine Hanvika product – Full
							Verification in Progress</h4>
						<span><img src="<%=contextPath%>/includes/images/valid.png"
							class="valid-img"></span>
					</c:when>
					<c:when test="${genuine == '0'}">
						<h5 style="color: red;" class="text-center pt-4 headingText"
							id="displayTextTop">Warning: Invalid Product</h5>
						<h4 style="color: red;" class="text-center pt-4 headingText"
							id="displayText">This product could not be verified</h4>
						<span><img
							src="<%=contextPath%>/includes/images/invalid.jpg"
							class="invalid-img"></span>
					</c:when>
					<c:when test="${genuine == '3'}">
						<h5 style="color: orange;" class="text-center pt-4 headingText"
							id="displayTextTop">System Issue</h5>
						<h4 style="color: orange;" class="text-center pt-4 headingText"
							id="displayText">Unable to verify – Please try again or
							contact support</h4>
					</c:when>
					<c:otherwise>
						<h5 style="color: #0c75ba;" class="text-center pt-4 headingText"
							id="displayText">This is a genuine Hanvika product</h5>
						<h4 style="color: #0c75ba;" class="text-center pt-4 headingText"
							id="displayText">Verification in progress...</h4>
					</c:otherwise>
				</c:choose>

				<input type="hidden" name="geniuneOrNot" id="geniuneOrNot"
					value="${genuine}"> <input type="hidden"
					name="productNameHidden" id="productNameHidden"
					value="${productName}"> <input type="hidden"
					name="manufactureFor" id="manufactureFor" value="${manufactureFor}">

				<h6 class="text-center pt-2">
					<strong>Serial Number:</strong> ${serialNumber}
				</h6>

				<div class="table-responsive mx-auto">
					<table class="table table-bordered table-lg mt-4">
						<tbody>
							<c:if test="${genuine == '1'}">
								<%-- <tr>
									<th>Product</th>
									<td>${productName}</td>
								</tr>
								<tr>
									<th>Pack Size</th>
									<td>${packSize}</td>
								</tr>


								<c:if test="${batchNumber != null && batchNumber != ''}">
									<tr>
										<th>Batch No</th>
										<td>${batchNumber}</td>
									</tr>
								</c:if>
								<tr>
									<th>Mfg Date</th>
									<td>${manufactureDate}</td>
								</tr>
								<tr>
									<th>Exp. Date</th>
									<td>${expiryDate}</td>
								</tr>
								<tr>
									<th>MRP (In INR)</th>
									<td>${mrp}</td>
								</tr>
								<tr>
									<th>Unit Price (In INR)</th>
									<td>${unitPrice}</td>
								</tr> --%>
								<c:if test="${productName != null && productName != ''}">
									<tr>
										<th>Product</th>
										<td>${productName}</td>
									</tr>
								</c:if>

								<c:if test="${packSize != null && packSize != ''}">
									<tr>
										<th>Pack Size</th>
										<td>${packSize}</td>
									</tr>
								</c:if>

								<c:if test="${batchNumber != null && batchNumber != ''}">
									<tr>
										<th>Batch No</th>
										<td>${batchNumber}</td>
									</tr>
								</c:if>

								<c:if test="${manufactureDate != null && manufactureDate != ''}">
									<tr>
										<th>Mfg Date</th>
										<td>${manufactureDate}</td>
									</tr>
								</c:if>

								<c:if test="${expiryDate != null && expiryDate != ''}">
									<tr>
										<th>Exp. Date</th>
										<td>${expiryDate}</td>
									</tr>
								</c:if>

								<c:if test="${mrp != null && mrp != ''}">
									<tr>
										<th>MRP (In INR)</th>
										<td>${mrp}</td>
									</tr>
								</c:if>

								<c:if test="${unitPrice != null && unitPrice != ''}">
									<tr>
										<th>Unit Price (In INR)</th>
										<td>${unitPrice}</td>
									</tr>
								</c:if>
								<tr>
									<th>Manufactured By</th>
									<td>${companyName}<c:if
											test="${plantName != null && plantName != ''}"> - ${plantName}</c:if></td>
								</tr>
								<tr>
									<th>Marketed By</th>
									<td><c:if
											test="${productImagePath != null && productImagePath != ''}">
											<img src="${productImagePath}" alt="Marketed By"
												style="height: 120px; max-width: 100%;">
											<br>
										</c:if> ${companyName}</td>
								</tr>
								<tr>
									<th>Cautionary Symbol as per toxicity</th>
									<td><c:choose>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'blue')}">
												<img src="<%=contextPath%>/includes/images/CautionBlue.png"
													alt="Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'red')}">
												<img src="<%=contextPath%>/includes/images/CautionRed.png"
													alt="Red Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'yellow')}">
												<img
													src="<%=contextPath%>/includes/images/CautionYellow.png"
													alt="Yellow Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'green')}">
												<img src="<%=contextPath%>/includes/images/CautionGreen.png"
													alt="Pink Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:otherwise>
                                            Not Available
                                        </c:otherwise>
										</c:choose></td>
								</tr>
								<tr>
									<th>Customer Care Details</th>
									<td>${customerCareDetails}</td>
								</tr>
								<%-- <tr>
									<th>Antidote Statement</th>
									<td>${antiDotStatement}</td>
								</tr> --%>

								<c:if
									test="${antiDotStatement != null && antiDotStatement != ''}">
									<tr>
										<th>Antidote Statement</th>
										<td>${antiDotStatement}</td>
									</tr>
								</c:if>


								<tr>
									<th>Leaflet Information</th>
									<td><c:choose>
											<c:when test="${leafLetPAth != null && leafLetPAth != ''}">
												<a href="javascript:void(0);"
													onclick="openLeafletModal('${productCode}')"
													style="color: #0c75ba; font-weight: 600;"> Click to
													View Leaflet </a>
											</c:when>
											<c:otherwise>
                                            Leaflet not available
                                        </c:otherwise>
										</c:choose></td>
								</tr>
							</c:if>


							<!-- 🔥 NOT VERIFIED BUT GENUINE -->
							<c:if test="${genuine == '2'}">

								<c:if test="${productName != null && productName != ''}">
									<tr>
										<th>Product</th>
										<td>${productName}</td>
									</tr>
								</c:if>

								<c:if test="${packDisplay != null && packDisplay != ''}">
									<tr>
										<th>Pack Size</th>
										<td>${packDisplay}</td>
									</tr>
								</c:if>

								<c:if test="${batchNumber != null && batchNumber != ''}">
									<tr>
										<th>Batch No</th>
										<td>${batchNumber}</td>
									</tr>
								</c:if>

								<c:if test="${manufactureDate != null && manufactureDate != ''}">
									<tr>
										<th>Mfg Date</th>
										<td>${manufactureDate}</td>
									</tr>
								</c:if>

								<c:if test="${expiryDate != null && expiryDate != ''}">
									<tr>
										<th>Exp. Date</th>
										<td>${expiryDate}</td>
									</tr>
								</c:if>

								<c:if test="${mrp != null && mrp != ''}">
									<tr>
										<th>MRP (In INR)</th>
										<td>${mrp}</td>
									</tr>
								</c:if>

								<c:if test="${unitPrice != null && unitPrice != ''}">
									<tr>
										<th>Unit Price (In INR)</th>
										<td>${unitPrice}</td>
									</tr>
								</c:if>
								<tr>
									<th>Manufactured By</th>
									<td>${companyName}<c:if
											test="${plantName != null && plantName != ''}"> - ${plantName}</c:if></td>
								</tr>
								<tr>
									<th>Marketed By</th>
									<td><c:if
											test="${productImagePath != null && productImagePath != ''}">
											<img src="${productImagePath}" alt="Marketed By"
												style="height: 120px; max-width: 100%;">
											<br>
										</c:if> ${companyName}</td>
								</tr>
								<tr>
									<th>Cautionary Symbol as per toxicity</th>
									<td><c:choose>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'blue')}">
												<img src="<%=contextPath%>/includes/images/CautionBlue.png"
													alt="Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'red')}">
												<img src="<%=contextPath%>/includes/images/CautionRed.png"
													alt="Red Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'yellow')}">
												<img
													src="<%=contextPath%>/includes/images/CautionYellow.png"
													alt="Yellow Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:when
												test="${fn:containsIgnoreCase(cautionarySymbol, 'green')}">
												<img src="<%=contextPath%>/includes/images/CautionGreen.png"
													alt="Pink Caution Symbol" style="height: 120px;">
												<br>
												<b>DANGER</b>
												<br>
                                            Keep out of reach of children.<br>
                                            Protective clothing should be worn while mixing and spraying.<br>
                                            Avoid inhalation and direct contact with skin and eyes.
                                        </c:when>
											<c:otherwise>
                                            Not Available
                                        </c:otherwise>
										</c:choose></td>
								</tr>
								<tr>
									<th>Customer Care Details</th>
									<td>${customerCareDetails}</td>
								</tr>
								<%-- <tr>
									<th>Antidote Statement</th>
									<td>${antiDotStatement}</td>
								</tr> --%>
								<c:if
									test="${antiDotStatement != null && antiDotStatement != ''}">
									<tr>
										<th>Antidote Statement</th>
										<td>${antiDotStatement}</td>
									</tr>
								</c:if>
								<tr>
									<th>Leaflet Information</th>
									<td><c:choose>
											<c:when test="${leafLetPAth != null && leafLetPAth != ''}">
												<a href="javascript:void(0);"
													onclick="openLeafletModal('${productCode}')"
													style="color: #0c75ba; font-weight: 600;"> Click to
													View Leaflet </a>
											</c:when>
											<c:otherwise>
                                            Leaflet not available
                                        </c:otherwise>
										</c:choose></td>
								</tr>
								<tr>
									<td colspan="2" class="text-center text-muted py-3">
										Product details shown are based on QR data. Verification
										pending..</td>
								</tr>
							</c:if>
						</tbody>
					</table>

					<div style="width: 100%;">
						<img src="<%=contextPath%>/includes/images/Cautionfooter.JPG"
							alt="Disclaimer Image"
							style="width: 100%; height: auto; display: block;">
					</div>
				</div>
			</div>
		</div>

		<!-- PDF Viewer -->
		<div id="pdf-page" style="display: none;">
			<div class="pdf-container">
				<img src="<%=contextPath%>/includes/images/HanvikaLogo.png"
					class="pdf-logo">
				<h4 class="text-center pdf-heading">Product Information
					Document</h4>
				<div class="pdf-wrapper">
					<iframe id="pdfViewer" src="" width="100%" height="600px"
						style="border: none;"></iframe>
				</div>
			</div>
		</div>

		<!-- Many scans warning modal -->
		<div class="modal fade" id="messageContentModal" role="dialog"
			style="display: none;">
			<div class="modal-dialog modal-dialog-centered">
				<div class="modal-content">
					<div class="modal-body">
						<img src="<%=contextPath%>/includes/images/HanvikaLogo.png"
							class="img-fluid logo" id="logoImageHome1">
						<p class="mt-4 text-justify" id="scanCountText">This product label has been verified repeatedly. Please contact Hanvika customer care for assistance.</p>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-danger" data-dismiss="modal">Close</button>
					</div>
				</div>
			</div>
		</div>

		<!-- Leaflet Modal (Simplified - No Language Selection) -->
		<div class="modal fade" id="leafletModal" tabindex="-1">
			<div class="modal-dialog modal-xl modal-dialog-centered">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Product Leaflet</h5>
						<button type="button" class="close" data-dismiss="modal">&times;</button>
					</div>
					<div class="modal-body p-0">
						<div class="text-center p-3" id="leafletLoader"
							style="display: none;">Loading leaflet...</div>
						<div id="noLeafletMessage" class="text-center p-5 text-muted"
							style="display: none;">Leaflet not available for this
							product.</div>
						<iframe id="leafletFrame" src="" width="100%" height="600px"
							style="border: none; display: none;"></iframe>
					</div>
				</div>
			</div>
		</div>

	</div>
	<!-- end container -->

	<script>
// =============================================
// Simplified Leaflet Modal - Direct Open
// =============================================
function openLeafletModal(productCode) {
    $("#leafletModal").modal("show");
   
    $("#leafletLoader").show();
    $("#leafletFrame").hide();
    $("#noLeafletMessage").hide();

    $.ajax({
        url: "<%=contextPath%>/rest/snrg/getAllLeafletsByProductNew",
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify({
            productCode: productCode,
            state: $("#state").val() || ''
        }),
        success: function(response) {
            $("#leafletLoader").hide();
           
            if (response && response.statusCode === "200" && response.response && response.response.length > 0) {
                var leafletUrl = response.response[0].leafletUrl; // Take first available leaflet
                
                if (leafletUrl) {
                    var viewerUrl = "https://docs.google.com/gview?url=" + encodeURIComponent(leafletUrl) + "&embedded=true";
                    $("#leafletFrame").attr("src", viewerUrl).show();
                } else {
                    $("#noLeafletMessage").text("Leaflet URL not available.").show();
                }
            } else {
                $("#noLeafletMessage").text("No leaflet available for this product.").show();
            }
        },
        error: function() {
            $("#leafletLoader").hide();
            $("#noLeafletMessage").text("Failed to load leaflet.").show();
        }
    });
}

$('body').on('click', '.farmerdetails', function(e) {
    $("#error").text('');
    $('.ajax-loader').show();
    var uname = $("#uname").val().trim();
    var mbno = $("#mobno").val().trim();
    var mobileRegex = /^[6-9][0-9]{9}$/;
    if (!uname) {
        $("#error").text('Enter valid Name');
        $('.ajax-loader').hide();
        return;
    }
    if (!mobileRegex.test(mbno)) {
        $("#error").text("Enter valid 10-digit Mobile Number starting with 6, 7, 8, or 9");
        $('.ajax-loader').hide();
        return;
    }
    var bodydata = {
        name: uname,
        mobileNumber: mbno,
        uidCode: "${uidCode}",
        serialNumber: "${serialNumber}",
        state: $("#state").val() || '',
        pincode: $("#pincode").val() || '',
        city: $("#city").val() || '',
        district: $("#district").val() || '',
        subDistrict: $("#subDistrict").val() || '',
        latitude: $("#lat").val() || '',
        longitude: $("#long").val() || '',
        area: $("#area").val() || '',
        locality: $("#locality").val() || '',
        subLocality: $("#subLocality").val() || '',
        subSubLocality: $("#subSubLocality").val() || '',
        street: $("#street").val() || '',
        village: $("#village").val() || '',
        url: window.location.href,
        //cpOrSeed: "${cpOrseeds || ''}"
        cpOrSeed: "${empty cpOrseeds ? '' : cpOrseeds}"
    };
    $.ajax({
        url: "<%=contextPath%>/rest/snrg/saveUserAccessDetails",
        type: "POST",
        contentType: 'application/json',
        data: JSON.stringify(bodydata),
        dataType: "json",
        success: function(data) {
            $('.ajax-loader').hide();
            $("#main").hide();
            $("#product-details").show();
        },
        error: function(xhr, status, error) {
            $('.ajax-loader').hide();
            $("#error").text('Error saving details. Please try again.');
            console.error("AJAX Error:", error);
        }
    });
});

$('body').on('keydown', '#mobno', function(e) {
    if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
        (e.keyCode === 65 && (e.ctrlKey === true || e.metaKey === true)) ||
        (e.keyCode >= 35 && e.keyCode <= 40)) {
        return;
    }
    if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
        e.preventDefault();
    }
});

$("#uname").keydown(function(e){
    if (e.shiftKey || e.ctrlKey || e.altKey) {
        e.preventDefault();
    } else {
        var key = e.keyCode;
        if (!((key == 8) || (key == 32) || (key == 46) || (key >= 35 && key <= 40) || (key >= 65 && key <= 90) || (key == 9))) {
            e.preventDefault();
        }
    }
});

$(document).ready(function(){
    $("#messageContentModal").modal('hide');
   
    var genuine = "${genuine}";
    var productName = "${productName}";
    var manufactureFor = "${manufactureFor || ''}";
   
    if(productName == 'Pimix'){
        $(".productLogo").hide();
    }
   
    if(manufactureFor == 'COM'){
        var logoImageHome = document.getElementById('logoImageHome');
        var logoImageHome1 = document.getElementById('logoImageHome1');
        var logoImage = document.getElementById('logoImage');
        $("#scanCountText").text('This Label has been Verified many times. Please call Customer Care for Re-Verification on 1800 103 9799');
        if(logoImageHome) logoImageHome.style.display = 'none';
        if(logoImageHome1) logoImageHome1.style.display = 'none';
        if(logoImage) logoImage.style.display = 'none';
    }
   
    $('table tr td').each(function () {
        var imgsrc = $(this).find('img').attr("src");
        if(imgsrc){
            $(this).find('img').wrap('<a href="'+imgsrc+'" target="_blank"></a>');
        }
    });
});

var mobileRegex = /^[6-9][0-9]{9}$/;
$("#mobno").on("input", function () {
    let value = $(this).val().replace(/\D/g, '');
    if (value.length > 10) {
        value = value.substring(0, 10);
    }
    $(this).val(value);
    if (value.length === 10 && !mobileRegex.test(value)) {
        $("#mobno-error").text("Mobile number must start with 6, 7, 8, or 9.");
    } else {
        $("#mobno-error").text("");
    }
});
</script>
</body>
</html>