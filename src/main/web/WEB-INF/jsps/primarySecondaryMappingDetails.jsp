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
			    width: 1000px;
			  /*   position: absolute;
			    top: 50%;
			    left: 50%;
			    transform: translate(-50%, -50%); */
			    background: #f8f9fa;
		    padding: 15px;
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
			.table td, .table th { 
			font-size: .86rem;
		    padding: 0.3rem;
		    vertical-align: middle;
		    border-top: 1px solid #dee2e6;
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
			/* .table td, .table th {
			    padding: 0.5rem; 
			    width: 50%;
			} */
			.table img{
			max-width:100px;
			max-height:100px;
			}
						
			/* table{
			 height:350px;             
			  
			}  
			/* tbody{
			  overflow-y: scroll;      
			  height: 340px;            
			  width: 90%;
			  position: absolute;
			} */
			
			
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
			        margin-top:2px;
			    }
				.valid-img{
					
					width:30px;
				}
				.invalid-img{ 
					width:30px;
				}
			    .table td, .table th {
    			font-size: 0.6rem;
     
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
			  .headingText{
			  font-weight: 600;
			  }
	  
thead {
    position: sticky;
    top: 0;
    background-color: #0c75ba;
    color: #fff;
}
	th, td {
  padding: 8px;
  text-align: left;
  border: 1px solid #ddd;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}		    
    </style>
</head> 
<body> 

     <div class="container">
        <div id="main" class="main-container logged-in" style="display:none;">
        <div class="box">
            <h2><img src="././../../../../../../../../../../../../../../../../../../includes/images/corteva.svg" class="img-fluid logo"></h2>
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
    <div id="product-details" style="display: flex;align-items: center;justify-content: center; padding: 0;
    margin: 0;height:100vh" >
        <div class="box2">
            <img src="././../../../../../../../../../../../../../../../../../../includes/images/corteva.svg" class="img-fluid productLogo">
            <!-- <h5 style="color: green;" class="text-center headingText" id="displayText">This is a Genuine Corteva Product.</h5> -->
            <input type="hidden" name="geniuneOrNot" id="geniuneOrNot" value=${genuine}>
            <span><img src="../../../../../includes/images/valid.png" class="valid-img" style="display:none;"></span>
            <span><img src="../../../../../includes/images/invalid.jpg" class="invalid-img" style="display:none;"></span>
            <h6 class="text-center pt-1"><strong>Secondary Pack Details</strong></h6>
              
   <div class="table-responsive">
	<table class="table table-bordered">
 	<!-- <thead>
    <tr>
      <th class="text-center w-25" style="font-weight: 500;">Parameter</th>
      <th class="text-center w-25" style="font-weight: 500;">Value</th>
      <th class="text-center w-25" style="font-weight: 500;">Parameter</th>
      <th class="text-center w-25" style="font-weight: 500;">Value</th>
     </tr>
  </thead>  --> 
  <tbody>
    <!-- <tr>
      <th class="font-bold">SUID</th> 
      <td colspan="3" id="secondary_uid"></td>
     </tr> -->
     <!-- <tr>
      <th class="font-bold">Company</th> 
      <td colspan="3" id="secondary_cmpny"></td>
     </tr> -->
     <tr>
      <th>Company Name</th>
      <td id="secondary_cmpny">${manufacturerName}</td>
      <th>UID</th>
      <td id="secondary_uid">${suid}</td>
     </tr>
    <tr>
    <tr>
      <th>Marketed By</th>
      <td id="secondary_mrktby">${marketedBy}</td>
      <!-- <th>Year</th>
      <td id="secondary_year"></td> -->
      <th>Batch No</th>
      <td id="secondary_bacthno">${batchNumber}</td>
     </tr>
    <tr>
      <th>Category</th>
      <td id="secondary_catg">${category}</td>
      <!-- <th>Plant</th>
      <td id="secondary_plant"></td> -->
      <th>Weight</th>
      <td id="secondary_weight">${packUnit}</td>
     </tr>
     <tr>
      <th>Sub Category</th>
      <td id="secondary_subCatg">${subCategory}</td>
      <th>Lot No</th>
      <td id="secondary_lotNo">${lotNumber}</td>
     </tr>
     
     <tr>
      <th>GTIN</th>
      <td id="secondary_gtinNo">${gtinNumber}</td>
      <th>No of Units</th>
      <td id="secondary_pouches">${noofUnits}</td>
     </tr>
     <tr>
      <th>product</th>
      <td id="secondary_product">${productName}</td>
      <th>Brand</th>
      <td id="secondary_brand">${variety}</td>
     </tr>
     <tr>
      <th>Mfg Date</th>
      <td id="secondary_mftDt">${mfgDt} </td>
      <th>Expiry Date</th>
      <td id="secondary_expDt">${expDt}</td>
     </tr>
    <!--  <tr>
      <th>Units</th>
      <td id="secondary_units"></td>
      <th>Weight</th>
      <td id="secondary_weight"></td>
     </tr> -->
  </tbody>
</table>
</div>
        <br/>
        <h6 class="text-center pt-1"><strong>Primary Pack Details</strong></h6>      
           <!--    
              <table class="table table-bordered table-sm mt-4">
                    <tbody id="secondaryPackDetails"> 
                    </tbody>
                </table>   -->
                
                     <div class="table-responsive"  style="max-height:250px;">
                     <table class="table table-bordered table-sm" style="min-height:100px;">
                        <thead>
                        	<th class="text-center"  style="font-weight: 500;">Sno</th>
                        	<th class="text-center" style="font-weight: 500;">UID Code</th>
                        	<th class="text-center" style="font-weight: 500;">Variety</th>
                        	<th class="text-center" style="font-weight: 500;">Lot Number</th>
                        	<th class="text-center" style="font-weight: 500;">Manufacture Date</th>
                        	<th class="text-center" style="font-weight: 500;">Label Number</th>
                        	<th class="text-center" style="font-weight: 500;">MRP</th>
                        	<th class="text-center" style="font-weight: 500;">Pack Size</th>
                        </thead>
                        <tbody id="primaryPackDetails"></tbody> 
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
	   			  url: "././../../../../../../../../../../../../../../../../../../rest/ois/saveUserAccessDetails",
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


$(document).ready(function() {
	
	 // var url = "https://sc.coid.in/01/?suid=cv1ODf4MDp5aNwqAdg0wqyi7&year=2023&plant=P5&line=L8&batchno=5898736&lotno=KP23S0100&company=Corteva&marketedBy=Seed Dealer&category=Sowing Seeds&subCategory=Oil Seeds&gtin=5465464645464&product=corn&brand=P3302&noofpouchesinbag=20&mfgDate=01 Jan 2023&expDate=31 Dec 2023&units=kg&weight=1.5";
	  
	  // Extract URL parameters
	  /*var params = {};
	  url.slice(url.indexOf('?') + 1).split('&').forEach(function(param) {
	    var keyValue = param.split('=');
	    params[keyValue[0]] = keyValue[1];
	  });


	  $("#secondary_uid").text(params.suid);
	  $("#secondary_year").text(params.year);
	  $("#secondary_plant").text(params.plant);
	  $("#secondary_bacthno").text(params.batchno);
	  $("#secondary_lotNo").text(params.lotno);
	  $("#secondary_cmpny").text(params.company);
	  $("#secondary_mrktby").text(params.marketedBy);
	  $("#secondary_catg").text(params.category);
	  $("#secondary_subCatg").text(params.subCategory);
	  $("#secondary_gtinNo").text(params.gtin);

	  $("#secondary_product").text(params.product);
	  $("#secondary_brand").text(params.brand);
	  $("#secondary_pouches").text(params.noofpouchesinbag);
	  $("#secondary_mftDt").text( params.mfgDate);
	  $("#secondary_expDt").text( params.expDate);
	  $("#secondary_units").text( params.units);
	  $("#secondary_weight").text( params.weight);
	  */
	  

	   /////primary 
	  var url = "https://unlb.co/csd/?id=e1~12_257,2n1nk0rlnih1mmh6,2:N1:27P37:YP22S1217:18-04-2023:3230789227:1275.00:3.00";

	  debugger;

	  let name = [[${primaryDataList}]][];
	  console.log("primaryDataList: ", name)


	  var urlParts = url.split("?");
		// Split the second part of the URL by colon and extract the data
		var dataParts = urlParts[1].split(":");
		var uidCode = "https://unlb.co/csd/"+dataParts[1];
		var variety = dataParts[2];
		var lotNumber = dataParts[3];
		var manufacturedate = dataParts[4];
		var labelNumber = dataParts[5];
		var mrp = dataParts[6];
		var packsize = dataParts[7];
	
		var serialNumber = 1;
		
		// Create a table with the data
		var tableHtml = "<tr>"+
		  "<td>" + serialNumber + "</td>" +
		  "<td>" + uidCode + "</td>" + 
		  "<td>" + variety + "</td>" +
		  "<td>" + lotNumber + "</td>" +
		  "<td>" + manufacturedate + "</td>" +
		  "<td>" + labelNumber + "</td>" +
		  "<td>" + mrp + "</td>" +
		  "<td>" + packsize + "</td>"+
		  "</tr>";
		  
		  serialNumber++;
		 
		 $("#primaryPackDetails").html(tableHtml);
	 

});
   
</script>
</body>
</html>