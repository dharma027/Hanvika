$(document).ready(function() {
	
	$("#Location").modal('show');
    document.getElementById('locationModal').style.display = 'block';
    
    $("#messageContentModal").modal('hide'); 
    $('#Location,#messageContent').modal({ backdrop: 'static', keyboard: false });
 
    $("body").on("click", "#getlocBtn", function() {
        showPosition();
    });
});

function showPosition() {
	
	  $('.ajax-loader').show();
	  
	  if ("geolocation" in navigator) {
	        navigator.geolocation.getCurrentPosition(getPositionDetails,showError); 
	  } else {
	        console.error("Geolocation is not available in this browser.");
	  }
}

function getPositionDetails(position) {
	
   const latitude = position.coords.latitude;
   const longitude = position.coords.longitude;

   fetch(`https://apis.mapmyindia.com/advancedmaps/v1/1cwlumnqa478ldfw75zere3mqcb4qazq/rev_geocode?lng=${longitude}&lat=${latitude}`)
     .then((response) => response.json())
     .then((data) => {

   	  if (data.results.length > 0) {
   		  
         const area = data.results[0].area;
         const state = data.results[0].state;
         const city = data.results[0].city;
         const district = data.results[0].district;
         const subDistrict = data.results[0].subDistrict;
         const locality = data.results[0].locality;
         const subLocality = data.results[0].subLocality;
         const subSubLocality = data.results[0].subSubLocality;
         const village = data.results[0].village;
         const pincode = data.results[0].pincode;
         const lat = data.results[0].lat;
         const long = data.results[0].lng;
         const street = data.results[0].street;
         
         $("#area").val(area);
         $("#state").val(state);
         $("#city").val(city);
         $("#district").val(district);
         $("#subDistrict").val(subDistrict);
         $("#locality").val(locality);
         $("#subLocality").val(subLocality);
         $("#subSublocality").val(subSubLocality);
         $("#village").val(village);
         $("#street").val(street);
         $("#pincode").val(pincode);
         $("#lat").val(lat);
         $("#long").val(long);
         
         $("#Location").modal('hide');
			  $("#main").show();
			  $('.ajax-loader').hide(); 
       
       }
     })
     .catch((error) => console.error(error));
 }
	
	function showError(error) {
		
		 $("#Location").modal('show');
		 $("#locationModal").modal('show');
	 // Handle geolocation error
	    switch (error.code) {
		case error.PERMISSION_DENIED:
		$("#successMessage").hide();
		
		$("#errorMessage").empty().append(`<div style="text-align: center;">
		        <p style="font-weight: bold;text-transform: uppercase;">Location Access Required</p>
		        <p>Please allow location access to <span style="color: blue; text-decoration: underline;">http://10.20.0.79:8085/ServerApplication</span> in your site settings to continue.</p>
		        <a href="https://support.google.com/chrome/answer/142065?hl=en&co=GENIE.Platform%3DDesktop" target="_blank" style="display: inline-block; margin-top: 10px; font-weight: bold; text-decoration: underline;">
		            Steps to Enable Location Access
		        </a> </div> `);

		$("#getlocBtn").hide();
		// alert("User denied the request for geolocation.");
		break;
	    case error.POSITION_UNAVAILABLE:
	    	$("#successMessage").hide();
	    	$("#errorMessage").empty().append('<p>User denied the request for geolocation.</p>');
	    	$("#getlocBtn").hide();
		break;
	    case error.TIMEOUT:
	    	$("#successMessage").hide();
	    	$("#errorMessage").empty().append('<p>User denied the request for geolocation.</p>');
	    	$("#getlocBtn").hide();
		break;
	   case error.UNKNOWN_ERROR:
		   $("#successMessage").hide();
			$("#errorMessage").empty().append('<p>User denied the request for geolocation.</p>');
			$("#getlocBtn").hide();
		break;
		}
	}
