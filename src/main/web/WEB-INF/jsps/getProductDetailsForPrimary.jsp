<!DOCTYPE html>
<html lang="en">

<head>
    <title>DN SOLUTIONS</title>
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

	<link rel="stylesheet" href="<%=contextPath %>/includes/css/bootstrap.min.css">
	<script src="<%=contextPath %>/includes/js/popper.min.js"></script>
	<script src="<%=contextPath %>/includes/js/jquery-3.3.1.js"></script>
	<script src="<%=contextPath %>/includes/js/bootstrap.bundle.min.js"></script>
	<script src="<%=contextPath %>/includes/customJs/location.js"></script>
    <link href="https://fonts.googleapis.com/css?family=Roboto:300,400,500,700" rel="stylesheet">
    <link rel="icon" type="image/png" href="<%=request.getContextPath()%>/includes/images/DN.png">
    <style type="text/css">
    
    		@import url('https://fonts.googleapis.com/css?family=Open+Sans');

			* {
			  font-family: 'Open Sans', sans-serif;
			}
			#getlocBtn{
			display: block;
    		margin: 0 auto;
			}
			.progress_img{
			width:75px;
			height:75px;
			
			}
						
			.ajax-loader {
			   position: fixed;
			top: 45%;
			z-index: 100;
			width: 100%;
			height: 100%;
			left: 45%;
			right: 45%;
  			 display:none;
			   
			}
			 
			#error{
			    
			    color: red;
			    font-size: 12px;
			}
			.productLogo{
			    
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
			    box-shadow: 0px 15px 25px rgb(159 200 226);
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
			    box-shadow: 0px 15px 25px rgb(159 200 226);
			    border-radius: 10px;
			    border: 1px solid #0c75ba; 
			    
			}
			.logo{
			    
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
			  color:#212529;
			  top: 0;
			  left: 0;
			  padding: 10px 0;
			  font-size: 13px;
			  pointer-events: none;
			  transition: .5s;
			}
			
			.box .input-box input:focus ~ label,
			.box .input-box input:valid ~ label{
			  top: -18px;
			  left: 0;
			  color: #03a9f4;
			  font-size: 12px;
			}
			.valid-img{
			    display: block;
			    margin: 0 auto;
			    width: 50px;
			}
			.invalid-img{
			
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
			.table img{
			max-width:100px;
			max-height:100px;
			}
						
			table{
			 height:350px;             
			  
			}
			tbody{
			  overflow-y: scroll;      
			  height: 340px;            
			  width: 90%;
			  position: absolute;
			}
			
			
			 @media (max-width: 768px) {
			    .box{
			        width: 350px;
			    }
			    .box2{
			       width: 99%;
			           padding: 20px;
			    }
			    .headingText{
			        font-weight: 600;
			        font-size: 17px;
			    }
				.valid-img{
					
					width:30px;
				}
				.invalid-img{ 
					width:30px;
				}
				.box3{
			       width: 99%;
			           padding: 20px;
			    }
			    
			}
			
			
			
			
			 @media (max-width: 320px) {
			    .box{
			        width: 310px;
			    }
			    .box2{
						width: 310px;
						height: auto;
						font-size: 12px;
			    }
			    .headingText{
			        
			        font-size: 14px;
					font-weight: 600;
			    }
				.valid-img{
					
					width:30px;
				}
			    
			}
  
  
			  #cautionarySymbol,#customerCare,#antidode{
			  	text-align: left;
    			letter-spacing: 0px;
			  }
			  
			  .pdf-container {
				    width: 90%;
				    margin: 40px auto;
				    background: #ffffff;
				    padding: 30px;
				    border-radius: 12px;
				    box-shadow: 0 10px 30px rgba(0,0,0,0.1);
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
		<img src="<%=contextPath %>/includes/images/progress_new.gif" class="progress_img">
	</div>
    <div class="container">
    
    
		      <!--  Know Your Location -->
		  <div class="modal fade" id="Location">
		    <div class="modal-dialog modal-dialog-centered">
		      <div id="locationModal" class="modal-content" style="display:none">
		      
		        <!-- Modal body -->
		        <div id="locationModal" class="modal-body p-4" >
				
					<input type="hidden" id="area" name="area" value="">
 					<input type="hidden" id="state" name="state" value="">
					<input type="hidden" id="pincode" name="pincode" value="">
					<input type="hidden" id="lat" name="lat" value="">
					<input type="hidden" id="long" name="long" value="">
					<input type="hidden" id="city" name="city" value="">
					<input type="hidden" id="district" name="district" value="">
					<input type="hidden" id="subDistrict" name="subDistrict" value="">
					<input type="hidden" id="locality" name="locality" value="">
					<input type="hidden" id="subLocality" name="subLocality" value="">
					<input type="hidden" id="subSubLocality" name="subSubLocality" value="">
					<input type="hidden" id="street" name="street" value="">
					<input type="hidden" id="village" name="village" value="">
					
		       
		        <span id="errorMessage" style="text-align:center"></span>
		        <p id="successMessage">Hello, user! In order to offer you a more personalized experience, we kindly request to click on continue. </p>
		         <button type="button" id="getlocBtn" class="btn btn-success" id="getLocation">Continue</button> 
		       
		        </div> 
		      </div>
		    </div>
		  </div>
        <div id="main" class="main-container logged-in" style="display:none;">
            <div class="box">
                <h2><img src="./includes/images/DN.png" class="img-fluid logo" id="logoImageHome"></h2>
                <div class="input-box">
                    <input type="text" id="uname" name="uname" required="" autocomplete="off" maxlength="40">
                    <label>Name</label>
                </div>
                
                <div class="input-box">
                            <input type="tel" id="mobno" name="mobno" title="Your 10-digit mobile number" maxlength="10" required>
					<span id="mobno-error" style="color: red;"></span>
                    <label>Mobile Number</label>
                </div>
                 <input id="submit" type="submit" value="Verify" class="farmerdetails">               
					<span id="error"></span>
            </div>
        </div>
        <div id="product-details" style="display:none;">
            <div class="box2 pt-2 mt-4">
            	<h6 class="text-center pt-2" style="margin-top: revert;"><strong>AN ISO 9001-2015 CERTIFIED COMPANY</strong></h6>
                <h2><img src="./includes/images/DN.png"  class="img-fluid productLogo" id="logoImage"></h2>
                <h5 style="color: green;" class="text-center pt-4 headingText" id="displayTextTop"></h5>
                <h4 style="color: green;" class="text-center pt-4 headingText" id="displayText">This is a Genuine DN Product.</h4>
                <input type="hidden" name="geniuneOrNot" id="geniuneOrNot" value=${genuine}>
                <input type="hidden" name="productNameHidden" id="productNameHidden" value=${productName}>
                <input type="hidden" name="manufactureFor" id="manufactureFor" value=${manufactureFor}>
                <span><img src="./includes/images/valid.png" class="valid-img" style="display:none;"></span>
                <span><img src="./includes/images/invalid.jpg" class="invalid-img" style="display:none;"></span>
<%--                 <h6 class="text-center pt-2"><strong>Serial Number:</strong>${serialNumber}</h6> --%>
                <h6 class="text-center pt-2"><strong>Serial Number:</strong>10000000004</h6>
                <div class="table-responsive mx-auto">
                    <table class="table table-bordered table-lg mt-4">
                        <tbody>
                            <!--<tr>
                                <th>Crop Name</th>
                                <td id="productName">${productName.toUpperCase()}</td>
                            </tr> 
                              
                            <tr>
                                <th>Variety</th>
                                <td id="variety">${variety}</td>
                            </tr>
                            <tr class="">
                                <th>Lot Number</th>
                                <td id="lotNumber">${lotNumber}</td>
                            </tr>
                            <tr class="">
                                <th>Label Number</th>
                                <td id="labelNumber">${labelNumber}</td>
                            </tr>
                            
                            <tr class="">
                                <th>Mfg Date</th>
                                <td id="mfgdt">${mfgDt}</td>
                            </tr>
                            
                            <tr class="">
                                <th>MRP (In INR)</th>
                                <td id="mrp">${mrp}</td>
                            </tr>
                            <tr class="">
                                <th>UNIT PRICE (In INR)</th>
                                <td id="unitPrice">${unitPrice}</td>
                            </tr>
                            
                            <tr class="">
                                <th>Net Quantity</th>
                                <td id="packSize">${packSize}</td>
                            </tr>
<!--                             <tr> -->
<!--                                 <th>CP Seed</th> -->
<%--                                 <td id="cpOrseeds">${cpOrseeds}</td> --%>
<!--                             </tr> -->
							<tr>
								<th>Product</th>
								<td>Synzer - Topramezone 336 g/l (w/v) SC (Selective Herbicide)</td>
							</tr>
							<tr>
								<th>Pack Size</th>
								<td>Synzer 30 ml + Allright 300 ml</td>
							</tr>
							<tr>
								<th>Batch No</th>
								<td>C691O13MI1</td>
							</tr>
<!-- 							<tr> -->
<!-- 								<th>GTIN No</th> -->
<!-- 								<td>-</td> -->
<!-- 							</tr> -->
							<tr>
								<th>Mfg Date</th>
								<td>03 JAN 2026</td>
							</tr>
							<tr>
								<th>Exp. Date</th>
								<td>02 JAN 2027</td>
							</tr>
							<tr>
								<th>MRP (In INR)</th>
								<td>452.00 (Inclusive of all taxes)</td>
							</tr>
							<tr>
								<th>Unit Price (In INR)</th>
								<td>0.90</td>
							</tr>
							<tr>
								<th>Manufactured By</th>
								<td>DN Solutions Hyderabad Pvt. Ltd.</td>
							</tr>
							<tr>
								<th>Registration No</th>
								<td>CIR-276701 - Topramezone (SC) (445)-129</td>
							</tr>
							<tr>
								<th>Marketed By</th>
								<td><img src="<%=contextPath %>/includes/images/product.png" alt="Caution Symbol"
																	style="height: 120px;"><br>DN Solutions Hyderabad Pvt. Ltd.</td>
							</tr>
							<tr>
								<th>Cautionary Symbol as per toxicity</th>
								<td><img src="<%=contextPath %>/includes/images/Caution.jpg" alt="Caution Symbol"
																	style="height: 120px;"><br> <b>DANGER</b><br>
																	Keep out of reach of children.<br> Protective clothing
																	should be worn while mixing and spraying.<br> Avoid
																	inhalation and direct contact with skin and eyes.</td>
							</tr>
							<tr>
								<th>Customer Care Details</th>
								<td>Phone: +91-7997777001 | Email: info@dntech.in</td>
							</tr>
							<tr>
								<th>Antidote Statement</th>
								<td>No specific antidote known. Treat symptomatically.</td>
							</tr>
							<tr>
								<th>Leaflet Information</th>
								<td><a href="<%=contextPath%>/includes/pdf/Penoxylam.pdf" target="_blank">Click on the link to see</a></td>
							</tr>
 
                        </tbody>
                        
                    </table>
                                         
					<div style="width:100%;">
					    <img src="<%=contextPath%>/includes/images/Cautionfooter.JPG" 
					         alt="Disclaimer Image"
					         style="width:100%; height:auto; display:block;">
					</div>
                </div>
            </div>
        </div> 
        <div id="pdf-page" style="display:none;">
		    <div class="pdf-container">
		        
		        <!-- Logo Top Left -->
		        <img src="./includes/images/DN.png" class="pdf-logo">
		
		        <!-- Heading -->
		        <h4 class="text-center pdf-heading">
		            Product Information Document
		        </h4>
		
		        <!-- PDF Viewer -->
		        <div class="pdf-wrapper">
		            <iframe 
		                id="pdfViewer"
		                src="<%=contextPath%>/includes/pdf/Propanil 80- DF Lft.pdf#toolbar=0&navpanes=0&scrollbar=0"
		                width="100%" 
		                height="600px"
		                style="border:none;">
		            </iframe>
		        </div>
		
		    </div>
		</div>
		        
		   <div class="modal fade" id="messageContentModal" role="dialog" style="display:none;">
		    <div class="modal-dialog modal-dialog-centered"> 
		      <!-- Modal content-->
		      <div class="modal-content"> 
		        <div class="modal-body">
		           <img src="./includes/images/DN.png" class="img-fluid logo" id="logoImageHome1">
		          <p class="mt-4 text-justify" id="scanCountText">This DN Label has been Verified many times. Please call DN Customer Care for Re-Verification on 1800 1003 0000</p>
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
    
    var uname = $("#uname").val();
    var mbno = $("#mobno").val();
    
    // Basic validation
    if (!uname || !mbno) {
        $("#error").text('Enter all fields');
        $('.ajax-loader').hide();
        return;
    }
    
    var bodydata = {
        name: uname,
        mobileNumber: mbno,
        uidCode: "${uidCode}",
        serialNumber: "${serialNumber}",
        state: $("#state").val(),
        pincode: $("#pincode").val(),
        city: $("#city").val(),
        district: $("#district").val(),
        subDistrict: $("#subDistrict").val(),
        latitude: $("#lat").val(),
        longitude: $("#long").val(),
        area: $("#area").val(),
        locality: $("#locality").val(),
        subLocality: $("#subLocality").val(),
        subSubLocality: $("#subSubLocality").val(),
        street: $("#street").val(),
        village: $("#village").val(),
        url: window.location.href,
        cpOrSeed: "${cpOrseeds}"
    };
    
    var reqData = JSON.stringify(bodydata);
    $.ajax({ 
        url: "./rest/snrg/saveUserAccessDetails",
        type: "POST", 
        contentType: 'application/json',
        data: reqData, 
        dataType: "json", 
        success: function(data) { 
            $('.ajax-loader').hide();
            
            // Debug the response
            console.log("Response data:", data);
            
            var geniueornot = $("#geniuneOrNot").val();
            
            // Hide login form
            $(".logged-in").hide();
            
            // Handle different scenarios based on mobile number and genuine status
            if (mbno === '0000000000' || geniueornot === '1') {
              $("#product-details").show();
//             	$("#pdf-page").fadeIn();
				
            } 
            else if (geniueornot === '0') {
               // $("#messageContentModal").modal('show');
//                 $("#scanCountText").text('This is not a Genuine DN Product. Please call Customer Care Immediately to Report on: 1800 660 9988');
//             	$("#pdf-page").fadeIn();
            	$("#product-details").show();
				
            }
            else if (geniueornot === '3') {
//                 $("#messageContentModal").modal('show');
//                 $("#scanCountText").text('Invalid Product. Please call Customer Care Immediately to Report on: 1800 660 9988');
//             	$("#pdf-page").fadeIn();
            	$("#product-details").show();
				
            }
            else {
                // If no special conditions met, show product details
                $("#product-details").show();
//             	$("#pdf-page").fadeIn();
                
            }
        },
        error: function(xhr, status, error) {
            console.error("AJAX Error:", error);
            $('.ajax-loader').hide();
            $("#error").text('Error saving details. Please try again.');
        }
    });
});


     $('body').on('keydown', '#mobno', function(e) {
         // Allow: backspace, delete, tab, escape, enter and .
         if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
              // Allow: Ctrl+A, Command+A
             (e.keyCode === 65 && (e.ctrlKey === true || e.metaKey === true)) || 
              // Allow: home, end, left, right, down, up
             (e.keyCode >= 35 && e.keyCode <= 40)) {
                  // let it happen, don't do anything
                  return;
         }
         // Ensure that it is a number and stop the keypress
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
	 
	 //$("#messageContentModal").show();
	 $("#messageContentModal").modal('hide'); 
        var geniueornot = $("#geniuneOrNot").val();
        var productNameHidden = $("#productNameHidden").val();
        var manufactureFor = $("#manufactureFor").val();
		if(productNameHidden=='Pimix'){
			 $(".productLogo").hide();
		}
		else{
			 $(".productLogo").show();
		}

		console.log("Page initialized");
	    console.log("Genuine status:", $("#geniuneOrNot").val());
		
		if(manufactureFor=='COM'){
			var logoImageHome = document.getElementById('logoImageHome');
			var logoImageHome1 = document.getElementById('logoImageHome1');
			var logoImage = document.getElementById('logoImage');
			$("#scanCountText").text('This Label has been Verified many times. Please call Customer Care for Re-Verification on 1800 103 9799');
		  	// Set the display property of the image to "none" to hide it
		  	logoImageHome.style.display = 'none';
		  	logoImageHome1.style.display = 'none';
		  	logoImage.style.display = 'none';
		}
		
        
        if(geniueornot=='1'){
        	if(productNameHidden=='Pimix'){
        		$("#displayText").text('This is Genuine PI Industries Product');
        	}
        	else if(manufactureFor=='COM'){
        		$("#displayText").text('This is a Genuine Product.');
            	}
        	else{
        		$("#displayText").text('This is a Genuine DN Product.');
            }
        	
        	$(".valid-img").show();
        	$(".invalid-img").hide();
         }
        else if(geniueornot=='3'){
        	$("#displayText").text('Invalid Product');
       	 	$(".valid-img").hide();
        	 $(".invalid-img").show();
        }
        else{
        	 //$("#displayText").text('Product Not yet verified.');
        	 $("#displayText").text('This is a Genuine Product.');
        	 $(".valid-img").show();
         	 $(".invalid-img").hide();
         }
 
         $('table tr td').each(function () {  
      	    //debugger;
			//console.log($(this));
      	    var imgsrc = $(this).find('img').attr("src");
      	    if(imgsrc){
          	    $(this).find('img').wrap('<a href="'+imgsrc+'" target="_blank"></a>'); 
             }
   	  	 });

   });
     

     function formatNumber(number) {
	    	  const parsedNumber = parseFloat(number);
	    	  if (!isNaN(parsedNumber)) {
	    	    /*// If the number is an integer, remove trailing zeros after the decimal point
	    	    if (Number.isInteger(parsedNumber)) {
	    	      return parsedNumber.toString();
	    	    } else {
	    	      // For numbers with decimal points, use toFixed to format with two decimal places
	    	      return parsedNumber.toFixed(2);
	    	    }
	    		*/
	    		 var formattedNumber = parseFloat(number).toString();
	    	  return formattedNumber.endsWith('.0') ? formattedNumber.slice(0, -2) : formattedNumber;
	    	  } else {
	    	    // Handle the case when the input is not a valid number
	    	    return "Invalid Number";
	    	  }
    	}

    function removeTextFromString(numberString) {
    	  // Use a regular expression to remove non-digit characters from the string
    	  var cleanedString = numberString.replace(/\.D/g, '');
    	  // Convert the cleaned string back to a number
    	  var number = parseFloat(cleanedString, 10);
    	  return number;
    	}


    	document.getElementById("mobno").addEventListener("input", function() {
    	    var mobnoInput = this.value;
    	    mobnoInput = mobnoInput.replace(/\D/g, '');

    	    if (mobnoInput.length > 10) {
    	        mobnoInput = mobnoInput.substr(0, 10);
    	    }

    	    this.value = mobnoInput;

    	    validateInput();
    	});

    	document.getElementById("mobno").addEventListener("blur", function() {
    	    validateInput();
    	});

    	function validateInput() {
    	    var mobnoInput = document.getElementById("mobno").value;
    	    var errorSpan = document.getElementById("mobno-error");
    	    var submitBtn = document.getElementById("submit");

    	    if (mobnoInput.length !== 10) {
    	        errorSpan.textContent = "Please enter a valid 10-digit mobile number.";
    	        submitBtn.disabled = true;
    	    } else {
    	        errorSpan.textContent = "";
    	        submitBtn.disabled = false;
    	    }
    	}

    
    </script>
</body>
</html>