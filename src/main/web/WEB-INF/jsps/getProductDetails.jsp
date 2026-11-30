<!DOCTYPE html>
<html lang="en">

<head>
    <title>Farmer-Login</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta http-equiv="Content-Type" content="charset=UTF-8" />
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.0/umd/popper.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
    <link href="https://fonts.googleapis.com/css?family=Roboto:300,400,500,700" rel="stylesheet">
    <style type="text/css">
    
    		@import url('https://fonts.googleapis.com/css?family=Open+Sans');

			* {
			  font-family: 'Open Sans', sans-serif;
			}
			 
			#error{
			    
			    color: red;
			    font-size: 12px;
			}
			.productLogo{
			    
			    width: 150px;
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
			    
    </style>
</head> 
<body>
    <div class="container">
        <div id="main" class="main-container logged-in">
            <div class="box">
                <h2><img src="../../../../../includes/images/corteva.svg" class="img-fluid logo"></h2>
                <div class="input-box">
                    <input type="text" id="uname" name="uname" required="" autocomplete="off" maxlength="40">
                    <label>Name</label>
                </div>
                <div class="input-box">
                    <input type="text" id="mobno" name="mobno" required="" autocomplete="off" maxlength="10">
                    <label>Mobile Number</label>
                </div>
                <input id="submit" type="submit" value="Verify" class="farmerdetails">
                <span id="error"></span>
            </div>
        </div>
        <div id="product-details" style="display:none;">
            <div class="box2">
                <h2><img src="../../../../../includes/images/corteva.svg" class="img-fluid productLogo"></h2>
                <h4 style="color: green;" class="text-center pt-4 headingText" id="displayText">This is a Genuine Corteva Product.</h4>
                <input type="hidden" name="geniuneOrNot" id="geniuneOrNot" value=${genuine}>
                <span><img src="../../../../../includes/images/valid.png" class="valid-img" style="display:none;"></span>
                <span><img src="../../../../../includes/images/invalid.jpg" class="invalid-img" style="display:none;"></span>
                <h6 class="text-center pt-2"><strong>Serial Number:</strong>${serialNumber}</h6>
                <div class="table-responsive">
                    <table class="table table-bordered table-sm mt-4">
                        <tbody>
                            <tr>
                                <th>Product</th>
                                <td id="productName">${productName}</td>
                            </tr>
                            <tr>
                                <th>Pack Size</th>
                                <td id="productSize">${packSize}</td>
                            </tr>
                            <tr class="">
                                <th>Batch No</th>
                                <td id="batchNo">${batchNumber}</td>
                            </tr>
                            <tr class="">
                                <th>GTIN No</th>
                                <td id="gtin">${gtinNumber}</td>
                            </tr>
                            <tr class="">
                                <th>Mfg Date</th>
                                <td id="mfgdt">${mfgDt}</td>
                            </tr>
                            <tr class="">
                                <th>Exp. Date</th>
                                <td  id="expdate">${expDt}</td>
                            </tr>
                            <tr class="">
                                <th>MRP (In INR)</th>
                                <td id="mrp">${mrp}</td>
                            </tr>
                            
                            <tr class="">
                                <th>Manufactured by</th>
                                <td id="mrp">${manufacturerName}</td>
                            </tr>
                            <tr class="">
                                <th>Registration No</th>
                                <td id="mrp">${registratonNumber}</td>
                            </tr>
                            <tr class="">
                                <th>Marketed by</th>
                                <td id="mrp">${marketedBy}</td>
                            </tr>
                            
							<tr class="">
                                <th>Cautionary symbol as per toxicity</th>
                                <td id="cautionarySymbol">${cautionarySymbol}</td>
                            </tr> 
                            <tr class="">
                                <th>Customer Care Details</th>
                                <td id="customerCare">${customerCare}</td>
                            </tr>
							<tr class="antidode">
                                <th>Antidote Statement</th>
                                <td id="antidode">${antidote}</td>
                            </tr> 
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

<script>
    $('body').on('click', '.farmerdetails', function(e) 
    {
        
        debugger;
        
         $("#error").text(''); 
         
        var uname  = $("#uname").val();
        var mbno = $("#mobno").val();
        
        if(uname==''){ 
            $("#uname").css('color','red'); 
        }else{ 
            $("#uname").css('color','green'); 
        }
        
        if(mbno==''){ 
            $("#mobno").css('color','red'); 
        }else{ 
            $("#mobno").css('color','green'); 
        } 
        
        if(uname && mbno)
        {
       	 var bodydata = {name:uname,mobileNumber:mbno}; 
   		 var reqData= JSON.stringify(bodydata);
       	 $.ajax({ 
   			  url: "../../../../../rest/ois/saveUserAccessDetails",
   			  type: "POST", 
   		 	  contentType: 'application/json',
   			  data: reqData, 
   			  dataType: "json", 
   			  success: function(data)
   			  {  
   	   			  if(data.message=='Success'){
   			         $(".logged-in").hide();
   			         $("#product-details").show();
   	   			  }
   			  }  
   			});
        }
        else{
            $("#error").text('Enter all fields');
        } 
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

        /// debugger;
         console.log($("#batchNo").val());
        var geniueornot = $("#geniuneOrNot").val();

        if(geniueornot=='1'){

        	
        	$("#displayText").text('This is a Genuine Corteva Product.');
        	$(".valid-img").show();
        	$(".invalid-img").hide();
        	

         }else{
        	 $("#displayText").text('Product Not yet verified.');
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
     
   

    
    </script>
</body>
</html>