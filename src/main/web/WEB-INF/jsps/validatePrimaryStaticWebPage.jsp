<!DOCTYPE html>
<html lang="en">

<head>
<title>DN</title>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="charset=UTF-8" />
<!--     <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css"> -->
<!--     <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script> -->
<!--     <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.0/umd/popper.min.js"></script> -->
<!--     <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script> -->
<!--     <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script> -->
<% 
        String contextPath  =   request.getContextPath();
        String message    =   request.getAttribute("message") != null ? "*"+(String) request.getAttribute("message") : "";
    %>

<link rel="stylesheet"
	href="<%=contextPath %>/includes/css/bootstrap.min.css">
<script src="<%=contextPath %>/includes/js/popper.min.js"></script>
<script src="<%=contextPath %>/includes/js/jquery-3.3.1.js"></script>
<script src="<%=contextPath %>/includes/js/bootstrap.bundle.min.js"></script>
<script src="<%=contextPath %>/includes/customJs/location.js"></script>
<link
	href="https://fonts.googleapis.com/css?family=Roboto:300,400,500,700"
	rel="stylesheet">
<link rel="icon" type="image/png"
	href="<%=request.getContextPath()%>/includes/images/DN.png">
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
	border: 1px solid #fff;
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
	background: transparent;
	border: none;
	outline: none;
	background: #03a9f4;
	color: #fff;
	padding: 7px 16px;
	cursor: pointer;
	border-radius: 5px;
	float: right;
}

#logged-in {
	width: 100%;
	height: auto;
	text-align: center;
	margin: auto;
	position: absolute;
	top: 50px;
	display: none;
}

.login-true {
	opacity: 0;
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
	.valid-img {
		width: 30px;
	}
	.invalid-img {
		width: 30px;
	}
	.box3 {
		width: 99%;
		padding: 20px;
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
	.valid-img {
		width: 30px;
	}
}

#cautionarySymbol, #customerCare, #antidode {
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
		<img src="<%=contextPath %>/includes/images/progress_new.gif"
			class="progress_img">
	</div>
	<div class="container">


		<!--  Know Your Location -->
		<div class="modal fade" id="Location">
			<div class="modal-dialog modal-dialog-centered">
				<div id="locationModal" class="modal-content" style="display: none">

					<!-- Modal body -->
					<div id="locationModal" class="modal-body p-4">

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
						<button type="button" id="getlocBtn" class="btn btn-success"
							id="getLocation">Continue</button>

					</div>
				</div>
			</div>
		</div>
		<div id="main" class="main-container logged-in" style="display: none;">
			<div class="box">
				<h2>
					<img src="./includes/images/DN.png" class="img-fluid logo"
						id="logoImageHome">
				</h2>
				<div class="input-box">
					<input type="text" id="uname" name="uname" required=""
						autocomplete="off" maxlength="40"> <label>Name</label>
				</div>

				<div class="input-box">
					<input type="tel" id="mobno" name="mobno"
						title="Your 10-digit mobile number" maxlength="10" required>
					<span id="mobno-error" style="color: red;"></span> <label>Mobile
						Number</label>
				</div>
				<input id="submit" type="submit" value="Verify"
					class="farmerdetails"> <span id="error"></span>
			</div>
		</div>
		<div id="product-details" style="display: none;">
			<div class="box2 pt-2 mt-4">
				<h6 class="text-center pt-2" style="margin-top: revert;">
					<strong>AN ISO 9001-2015 CERTIFIED COMPANY</strong>
				</h6>
				<h2>
					<img src="./includes/images/DN.png"
						class="img-fluid productLogo" id="logoImage">
				</h2>
				<h5 style="color: green;" class="text-center pt-4 headingText"
					id="displayTextTop"></h5>
				<h4 style="color: green;" class="text-center pt-4 headingText"
					id="displayText">This is a Genuine DN Product.</h4>
				<input type="hidden" name="geniuneOrNot" id="geniuneOrNot"
					value=${genuine}> <input type="hidden"
					name="productNameHidden" id="productNameHidden" value=${productName}>
				<input type="hidden" name="manufactureFor" id="manufactureFor"
					value=${manufactureFor}> <span><img
					src="./includes/images/valid.png" class="valid-img"
					style="display: none;"></span> <span><img
					src="./includes/images/invalid.jpg" class="invalid-img"
					style="display: none;"></span>
				<%--                 <h6 class="text-center pt-2"><strong>Serial Number:</strong>${serialNumber}</h6> --%>
				<h6 class="text-center pt-2">
					<strong>Serial Number:</strong>10000000009
				</h6>
				<div class="table-responsive mx-auto">
					<table class="table table-bordered table-lg mt-4">
						<tbody>

							<tr>
								<th>Product</th>
								<td>WEEDSYN (Imazathapyr 10% SL)</td>
							</tr>
							<tr>
								<th>Pack Size</th>
								<td>4 X 1000 ML</td>
							</tr>
							
							<tr>
								<th>Batch No</th>
								<td>${batchNumber}</td>
							</tr>

							<tr>
								<th>Mfg Date</th>
								<td>${mfgDt}</td>
							</tr>

							<tr>
								<th>Exp. Date</th>
								<td>${expDt}</td>
							</tr>
							
							<tr>
								<th>MRP (In INR)</th>
								<%-- <td id="mrp">${mrp}</td> 
								<td>2300.00L</td>--%>
								<td>2300.00</td>
							</tr>
							<tr>
								<th>Unit Price (In INR)</th>
								<%-- <td id="unitPrice">${unitPrice}</td> --%>
								<!-- <td>2.300 ML</td> -->
								<td>2.300</td>
							</tr>
							<tr>
								<th>Manufactured By</th>
								<td>DN Solutions Hyderabad Pvt. Ltd.</td>
							</tr>
							<tr>
								<th>Registration No</th>
								<td>CIR-152768/2018 - Imazethapyr (SL) (389)-331</td>
							</tr>
							<tr>
								<th>Marketed By</th>
								<td><img
									src="<%=contextPath %>/includes/images/weedsyn.png"
									alt="Caution Symbol" style="height: 120px;"><br>DN
									Agro Chemicals Hyderabad Pvt. Ltd.</td>
							</tr>
							<tr>
								<th>Cautionary Symbol as per toxicity</th>
								<td><img
									src="<%=contextPath %>/includes/images/CautionGreen.png"
									alt="Caution Symbol" style="height: 120px;"><br> <b>DANGER</b><br>
									Keep out of reach of children.<br> Protective clothing
									should be worn while mixing and spraying.<br> Avoid
									inhalation and direct contact with skin and eyes.</td>
							</tr>
							<tr>
								<th>Customer Care Details</th>
								<td>Phone: 404-24443075 | Email: info@dntech.in</td>
							</tr>
							<tr>
								<th>Antidote Statement</th>
								<td>No specific antidote known. Treat symptomatically.</td>
							</tr>
							<tr>
								<th>Leaflet Information</th>
								<td><a
									href="https://dntech.in/ProductLeafLetPdfs/1776672964483_leaflet_Imazethapyr_10__SL-Weedsyn_Lft.pdf"
									target="_blank">Click on the link to see</a></td>
							</tr>

						</tbody>

					</table>

					<div style="width:100%;">
					    <img src="<%=contextPath%>/includes/images/Cautionfooter.png" 
					         alt="Disclaimer Image"
					         style="width:100%; height:auto; display:block;">
					</div>
				</div>
			</div>
		</div>
		<div id="pdf-page" style="display: none;">
			<div class="pdf-container">

				<!-- Logo Top Left -->
				<img src="./includes/images/DN.png" class="pdf-logo">

				<!-- Heading -->
				<h4 class="text-center pdf-heading">Product Information
					Document</h4>

				<!-- PDF Viewer -->
				<div class="pdf-wrapper">
					<iframe id="pdfViewer"
						src="<%=contextPath%>/includes/pdf/Propanil 80- DF Lft.pdf#toolbar=0&navpanes=0&scrollbar=0"
						width="100%" height="600px" style="border: none;"> </iframe>
				</div>

			</div>
		</div>

		<div class="modal fade" id="messageContentModal" role="dialog"
			style="display: none;">
			<div class="modal-dialog modal-dialog-centered">
				<!-- Modal content-->
				<div class="modal-content">
					<div class="modal-body">
						<img src="./includes/images/DN.png" class="img-fluid logo"
							id="logoImageHome1">
						<p class="mt-4 text-justify" id="scanCountText">This DN
							Label has been Verified many times. Please call DN Customer
							Care for Re-Verification on 1800 1003 0000</p>
					</div>
					<div class="modal-footer">
						<button type="button" class="btn btn-danger" data-dismiss="modal">Close</button>
					</div>
				</div>

			</div>
		</div>
	</div>

	<script>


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
            cpOrSeed: "${cpOrseeds || ''}"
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