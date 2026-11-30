$(document).ready(function() {
	
    //debugger;
    var product=$("#productNameHidden").val(); // DELEGATE
    var micrositeRedirect=$("#micrositeRedirectHidden").val(); // 1 or 0 or ''
    var eCubixGenuinityPageUrl=$("#eCubixGenuinityDomainUrl").val(); 
    var eCubixLogRecordId=$("#eCubixLogRecordId").val(); // 1,2,3
    var dataFoundKey=$("#dataFoundKey").val(); // 1 or 0 or ''
    
    
    if(product && micrositeRedirect =='1'){
    	getPopupWithRegionalLanguage(eCubixLogRecordId);
    }
    else if(!eCubixGenuinityPageUrl ==''){
    	location.replace(eCubixGenuinityPageUrl);
    }
    else {
    	$("#eCubixDisplayModal").modal({
            backdrop: 'static',
            keyboard: false,
            show: true
        });
    	document.getElementById('eCubixDisplayModalPopup').style.display = 'block';
    }
    
    $("body").on("click", "#getlocBtn", function() {
        redirectToMicrosite();
    });
});


function redirectToMicrosite() {
	//debugger;
	 //var completeURL = window.location.href;
	 var completeURL=$("#eCubixUrlHidden").val();
     var state = $("#state").val();
     var district = $("#district").val();
     var village = $("#village").val();
     var pincode = $("#pincode").val();
     var lat = $("#lat").val();
     var long = $("#long").val();
     var programId = $("#programIdHidden").val();
     var language = $("#languageHidden").val();
     var product=$("#productNameHidden").val();
     
     var cropList=getCropListForRewardProgram(state,programId);
     const url = getUrlByStateAndProduct(state, product);
     var encryptedData =getEcncryptedDataforMicrositePortalRequest(product,state,district,completeURL,lat,long,cropList,pincode);
     $("#Location").modal('hide');
	 location.replace(url+encryptedData);
}


function getPopupWithRegionalLanguage(eCubixLogRecordId) {
	
    $('.ajax-loader').show();
    if ("geolocation" in navigator) {
        navigator.geolocation.getCurrentPosition(getpositionDetails,showError);
    } else {
        console.error("Geolocation is not available in this browser.");
    }
}


function getpositionDetails(position) {
    const { latitude, longitude } = position.coords;

    fetch(`https://apis.mapmyindia.com/advancedmaps/v1/1cwlumnqa478ldfw75zere3mqcb4qazq/rev_geocode?lng=${longitude}&lat=${latitude}`)
        .then(response => response.json())
        .then(data => {

        	if (data.results.length > 0) {
        		
                const area = data.results[0].area;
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
	                const state = data.results[0].state;
	                
                $("#state").val(state);
	                $("#district").val(district);
	                $("#village").val(village);
	                $("#pincode").val(pincode);
	                $("#lat").val(lat);
	                $("#long").val(long);
	                $("#area").val(area);
	                $("#city").val(city);
	                $("#subDistrict").val(subDistrict);
	                $("#locality").val(locality);
	                $("#subLocality").val(subLocality);
	                $("#subSublocality").val(subSubLocality);
	                $("#street").val(street);
	                $("#pincode").val(pincode);
	                $("#lat").val(lat);
	                $("#long").val(long);
	                
	               var product=$("#productNameHidden").val(); 
	               const language = getLanguageByStateAndProduct(state, product);
	               var eCubixLogRecordId=$("#eCubixLogRecordId").val(); 
	                updateStatePincodeLocalityInLogTable(village,district,state,pincode,locality,eCubixLogRecordId);
                
                if(language == ''){
                	var eCubixGenuinityDomainUrl=$("#eCubixGenuinityDomainUrl").val();
						 $("#Location").modal('hide');
						 document.getElementById('locationModal').style.display = 'none';
						 location.replace(eCubixGenuinityDomainUrl);	
				}
                else {
                	$("#languageHidden").val(language);
                	const messages = getMessagesByLanguage(language);
                	if (messages) {
                	    $('#successMessage').html(messages.popupMsg);
                        $('#getlocBtn').html(messages.buttonMsg);
                	} else {
//                	    alert("Messages not found for the given language.");
                		location.replace(eCubixGenuinityDomainUrl);	
                	}
                	$("#Location").modal('show');
                    document.getElementById('locationModal').style.display = 'block';
                }
            }
        })
        .catch(error => console.error(error));
}


function updateStatePincodeLocalityInLogTable(village,district,state,pincode,locality,eCubixLogRecordId) {
	
		var contextPath =$('#contextPath').val(); 
		var Custmurl = contextPath+"/rest/ecubix/updateStatePincodeLocalityByLogId";
		
		var bodydata = {state:state,pincode:pincode,locality:locality,eCubixLogRecordId:eCubixLogRecordId,village:village,district:district}; 
		var reqData= JSON.stringify(bodydata);
			$.ajax({ 
			  url: ""+Custmurl+"",
			  type: "POST",  
		 	  contentType: 'application/json',
			  data: reqData, 
			  async:false,
			  dataType: "json",
			  beforeSend: function(){
				  $(".ajax-loader").css('display','block');
		 	  },
			  success: function(data)
			  {
				 crops = data.response;  
			 } 
		});	
}

const productToStateToLanguage = [
    { product: "DELEGATE", state: "Andhra Pradesh", language: "telugu"  , url: "https://delegate.farmerconnect.in/te/?u="},
    { product: "DELEGATE", state: "Telangana"     , language: "telugu"  , url: "https://delegate.farmerconnect.in/te/?u="},
    { product: "DELEGATE", state: "Maharashtra"   , language: "marathi" , url: "https://delegate.farmerconnect.in/mr/?u="},
    { product: "DELEGATE", state: "Karnataka"     , language: "kannada" , url: "https://delegate.farmerconnect.in/ka/?u="},
    { product: "DELEGATE", state: "Rajasthan"     , language: "hindi"   , url: "https://delegate.farmerconnect.in/hi/?u="},
    { product: "DELEGATE", state: "Madhya Pradesh", language: "hindi"   , url: "https://delegate.farmerconnect.in/hi/?u="},
    { product: "DELEGATE", state: "Gujarat"       , language: "gujarati", url: "https://delegate.farmerconnect.in/gu/?u="},
    { product: "DELEGATE", state: "Haryana"       , language: "hindi"   , url: "https://delegate.farmerconnect.in/hi/?u="},
    { product: "DELEGATE", state: "Punjab"        , language: "punjabi" , url: "https://delegate.farmerconnect.in/pa/?u="},
    { product: "DELEGATE", state: "Tamil Nadu"    , language: "english" , url: "https://delegate.farmerconnect.in/en/?u="},
    
    { product: "PEXALON" , state: "Telangana"     , language: "telugu"  , url: "https://pexalon.farmerconnect.in/te/?u="},
	{ product: "PEXALON" , state: "Andhra Pradesh", language: "telugu"  , url: "https://pexalon.farmerconnect.in/te/?u="},
	{ product: "PEXALON" , state: "Haryana"       , language: "hindi"   , url: "https://pexalon.farmerconnect.in/hi/?u="},
	{ product: "PEXALON" , state: "Maharashtra"   , language: "marathi" , url: "https://pexalon.farmerconnect.in/mr/?u="},
	{ product: "PEXALON" , state: "Uttar Pradesh" , language: "hindi"   , url: "https://pexalon.farmerconnect.in/hi/?u="},
	{ product: "PEXALON" , state: "Madhya Pradesh", language: "hindi"   , url: "https://pexalon.farmerconnect.in/hi/?u="},
	{ product: "PEXALON" , state: "Punjab"        , language: "punjabi" , url: "https://pexalon.farmerconnect.in/pa/?u="},
	{ product: "PEXALON" , state: "Odisha"        , language: "Odiya"   , url: "https://pexalon.farmerconnect.in/od/?u="},
	{ product: "PEXALON" , state: "Chhattisgarh"  , language: "hindi"   , url: "https://pexalon.farmerconnect.in/hi/?u="},
	{ product: "PEXALON" , state: "Rajasthan"     , language: "hindi"   , url: "https://pexalon.farmerconnect.in/hi/?u="},
	{ product: "PEXALON" , state: "West Bengal"   , language: "Bengali" , url: "https://pexalon.farmerconnect.in/ba/?u="},
	{ product: "PEXALON" , state: "Karnataka"     , language: "kannada" , url: "https://pexalon.farmerconnect.in/ka/?u="},
	
	{ product: "ENGAGE"  , state: "Andhra Pradesh", language: "telugu"  , url: "https://engage.farmerconnect.in/te/?u="},
    { product: "ENGAGE"  , state: "Telangana"     , language: "telugu"  , url: "https://engage.farmerconnect.in/te/?u="},
    { product: "ENGAGE"  , state: "Maharashtra"   , language: "marathi" , url: "https://engage.farmerconnect.in/mr/?u="},
    { product: "ENGAGE"  , state: "Karnataka"     , language: "kannada" , url: "https://engage.farmerconnect.in/ka/?u="},
    { product: "ENGAGE"  , state: "Rajasthan"     , language: "hindi"   , url: "https://engage.farmerconnect.in/hi/?u="},
    { product: "ENGAGE"  , state: "Madhya Pradesh", language: "hindi"   , url: "https://engage.farmerconnect.in/hi/?u="},
    { product: "ENGAGE"  , state: "Gujarat"       , language: "gujarati", url: "https://engage.farmerconnect.in/gu/?u="},
    { product: "ENGAGE"  , state: "Haryana"       , language: "hindi"   , url: "https://engage.farmerconnect.in/hi/?u="},
    { product: "ENGAGE"  , state: "Punjab"        , language: "punjabi" , url: "https://engage.farmerconnect.in/pa/?u="},
    { product: "ENGAGE"  , state: "Tamil Nadu"    , language: "english" , url: "https://engage.farmerconnect.in/en/?u="},
    
    { product: "TRACER"  , state: "Andhra Pradesh", language: "english" , url: "https://tracer.farmerconnect.in/en/?u="},
    { product: "TRACER"  , state: "Telangana"     , language: "english" , url: "https://tracer.farmerconnect.in/en/?u="},
    { product: "TRACER"  , state: "Karnataka"     , language: "english" , url: "https://tracer.farmerconnect.in/en/?u="},
    { product: "TRACER"  , state: "Kerala"        , language: "english" , url: "https://tracer.farmerconnect.in/en/?u="},
    { product: "TRACER"  , state: "Tamil Nadu"    , language: "english" , url: "https://tracer.farmerconnect.in/en/?u="},

    { product: "TRACER", state: "Maharashtra"     , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Rajasthan"       , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Madhya Pradesh"  , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Gujarat"         , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Haryana"         , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Punjab"          , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Assam"           , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Bihar"           , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Chandigarh"      , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Chhattisgarh"    , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Daman & Diu"     , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Delhi"           , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Goa"             , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Himachal Pradesh", language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "International"   , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Jharkhand"       , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Lakshadweep"     , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Manipur"         , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Meghalaya"       , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Mizoram"         , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Nagaland"        , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Odisha"          , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Puducherry"      , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Sikkim"          , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Tripura"         , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Uttar Pradesh"   , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Uttarakhand"     , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "West Bengal"     , language: "hindi"   , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Andaman & Nicobar Islands", language: "hindi" , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Arunachal Pradesh"        , language: "hindi" , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Dadra & Nagar Haveli"     , language: "hindi" , url: "https://tracer.farmerconnect.in/hi/?u="},
    { product: "TRACER", state: "Jammu And Kashmir"        , language: "hindi" , url: "https://tracer.farmerconnect.in/hi/?u="}
	
]; 

function getLanguageByStateAndProduct(state, product) {
    const entry = productToStateToLanguage.find(entry => entry.state === state && entry.product === product);
    return entry ? entry.language : "";
}
function getUrlByStateAndProduct(state, product) {
    const entry = productToStateToLanguage.find(item => item.state === state && item.product === product);
    return entry ? entry.url : "";
}

const popupMsgs = [
    {
        language: "telugu",
        popupMsg: "\u0C2A\u0C4D\u0C30\u0C3F\u0C2F\u0C2E\u0C48\u0C28 \u0C30\u0C48\u0C24\u0C41 \u0C38\u0C4B\u0C26\u0C30\u0C41\u0C32\u0C3E\u0C30\u0C3E,\u00A0 \u0C2E\u0C40\u0C15\u0C41 \u0C38\u0C4D\u0C25\u0C3E\u0C28\u0C3F\u0C15 \u0C2D\u0C3E\u0C37\u0C32\u0C4B \u0C38\u0C2E\u0C3E\u0C1A\u0C3E\u0C30\u0C02 \u0C05\u0C02\u0C26\u0C3F\u0C02\u0C1A\u0C21\u0C3E\u0C28\u0C3F\u0C15\u0C3F \u0C26\u0C2F\u0C1A\u0C47\u0C38\u0C3F \u2018\u0C17\u0C46\u0C1F\u0C4D \u0C32\u0C4A\u0C15\u0C47\u0C37\u0C28\u0C4D \u2018 \u0C2A\u0C48 \u0C15\u0C4D\u0C32\u0C3F\u0C15\u0C4D \u0C1A\u0C47\u0C2F\u0C02\u0C21\u0C3F.",
        buttonMsg: "\u0C17\u0C46\u0C1F\u0C4D \u0C32\u0C4A\u0C15\u0C47\u0C37\u0C28\u0C4D"
    },
    {
        language: "marathi",
        popupMsg: "\u092A\u094D\u0930\u093F\u092F \u0936\u0947\u0924\u0915\u0930\u0940 \u092E\u093F\u0924\u094D\u0930, \u0906\u092A\u0932\u094D\u092F\u093E\u0932\u093E \u0938\u094D\u0925\u093E\u0928\u093F\u0915 \u092D\u093E\u0937\u0947\u0924 \u092E\u093E\u0939\u093F\u0924\u0940 \u0926\u0947\u0923\u094D\u092F\u093E\u0938\u093E\u0920\u0940 \u0915\u0943\u092A\u092F\u093E \u0906\u092A\u0932\u0947 \u0932\u094B\u0915\u0947\u0936\u0928 \u0936\u0947\u0905\u0930 \u0915\u0930\u0923\u094D\u092F\u093E\u0938\u093E\u0920\u0940 'ALLOW' \u0915\u094D\u0932\u093F\u0915 \u0915\u0930\u093E.",
        buttonMsg: "\u0938\u094D\u0925\u093E\u0928 \u092E\u093F\u0933\u0935\u093E"
    },
    {
        language: "kannada",
        popupMsg: "\u0C86\u0CA4\u0CCD\u0CAE\u0CC0\u0CAF \u0CB0\u0CC8\u0CA4 \u0CAE\u0CBF\u0CA4\u0CCD\u0CB0, \u0CA8\u0CBF\u0CAE\u0C97\u0CC6 \u0CB8\u0CCD\u0CA5\u0CB3\u0CC0\u0CAF \u0CAD\u0CBE\u0CB7\u0CBE \u0CAE\u0CBE\u0CB9\u0CBF\u0CA4\u0CBF \u0CA8\u0CC0\u0CA1\u0CC1\u0CB5\u0CC1\u0CA6\u0C95\u0CCD\u0C95\u0CBE\u0C97\u0CBF \u0CA8\u0CBF\u0CAE\u0CCD\u0CAE \u0CB2\u0CCA\u0C95\u0CC7\u0CB7\u0CA3\u0CCD \u0CB9\u0C82\u0C9A\u0CBF\u0C95\u0CCA\u0CB3\u0CCD\u0CB3\u0CB2\u0CC1 \u0CA6\u0CAF\u0CB5\u0CBF\u0C9F\u0CCD\u0C9F\u0CC1 \u2018\u0C85\u0CB2\u0CCB\u2019 \u0C95\u0CCD\u0CB2\u0CBF\u0C95\u0CCD \u0CAE\u0CBE\u0CA1\u0CBF.",
        buttonMsg: "\u0CB8\u0CCD\u0CA5\u0CB3\u0CB5\u0CA8\u0CCD\u0CA8\u0CC1 \u0CAA\u0CA1\u0CC6\u0CAF\u0CBF\u0CB0\u0CBF"
    },
    {
        language: "gujarati",
        popupMsg: "\u0AAA\u0ACD\u0AB0\u0ABF\u0AAF \u0A96\u0AC7\u0AA1\u0AC2\u0AA4 \u0AAD\u0ABE\u0A88\u0A93,\u0AA4\u0AAE\u0AA8\u0AC7 \u0AB8\u0ACD\u0AA5\u0ABE\u0AA8\u0ABF\u0A95 \u0AAD\u0ABE\u0AB7\u0ABE\u0AAE\u0ABE\u0A82 \u0AAE\u0ABE\u0AB9\u0ABF\u0AA4\u0AC0 \u0AAA\u0AC2\u0AB0\u0AC0 \u0AAA\u0ABE\u0AA1\u0AB5\u0ABE \u0AAE\u0ABE\u0A9F\u0AC7 \u0A95\u0AC3\u0AAA\u0ABE \u0A95\u0AB0\u0AC0\u0AA8\u0AC7 'Get Location' \u0AAA\u0AB0 \u0A95\u0ACD\u0AB2\u0ABF\u0A95 \u0A95\u0AB0\u0ACB.",
        buttonMsg: "\u0AB8\u0ACD\u0AA5\u0ABE\u0AA8 \u0AAE\u0AC7\u0AB3\u0AB5\u0ACB",
    },
    {
        language: "hindi",
        popupMsg: "\u092A\u094D\u0930\u093F\u092F \u0915\u093F\u0938\u093E\u0928 \u092E\u093F\u0924\u094D\u0930, \u0915\u0943\u092A\u092F\u093E \u0938\u094D\u0925\u093E\u0928\u0940\u092F \u092D\u093E\u0937\u093E \u0915\u0940 \u091C\u093E\u0928\u0915\u093E\u0930\u0940 \u092A\u094D\u0930\u0926\u093E\u0928 \u0915\u0930\u0928\u0947 \u0915\u0947 \u0932\u093F\u090F \u0905\u092A\u0928\u093E \u0938\u094D\u0925\u093E\u0928 \u092F\u093E\u0928\u093F \u0932\u094B\u0915\u0947\u0936\u0928 \u0938\u093E\u091D\u093E \u0915\u0930\u0928\u0947 \u0915\u0947 \u0932\u093F\u090F 'ALLOW' \u092A\u0930 \u0915\u094D\u0932\u093F\u0915 \u0915\u0930\u0947\u0902\u0964",
        buttonMsg: "\u0938\u094D\u0925\u093E\u0928 \u092A\u094D\u0930\u093E\u092A\u094D\u0924 \u0915\u0930\u0947\u0902",
    },
    {
        language: "punjabi",
        popupMsg: "\u0A2A\u0A3F\u0A06\u0A30\u0A47 \u0A15\u0A3F\u0A38\u0A3E\u0A28 \u0A26\u0A4B\u0A38\u0A24, \u0A15\u0A3F\u0A30\u0A2A\u0A3E \u0A15\u0A30\u0A15\u0A47 \u0A24\u0A41\u0A39\u0A3E\u0A28\u0A42\u0A70 \u0A24\u0A41\u0A39\u0A3E\u0A21\u0A40 \u0A38\u0A25\u0A3E\u0A28\u0A15 \u0A2D\u0A3E\u0A36\u0A3E \u0A35\u0A3F\u0A71\u0A1A \u0A1C\u0A3E\u0A23\u0A15\u0A3E\u0A30\u0A40 \u0A26\u0A47\u0A23 \u0A32\u0A08 \u0A06\u0A2A\u0A23\u0A40 \u0A32\u0A4B\u0A15\u0A47\u0A36\u0A28 \u0A38\u0A3E\u0A02\u0A1D\u0A40 \u0A15\u0A30\u0A28 \u0A32\u0A08 \u0A15\u0A3F\u0A30\u0A2A\u0A3E \u0A15\u0A30\u0A15\u0A47 \u2018ALLOW\u2019 \u2018\u0A24\u0A47 \u0A15\u0A32\u0A3F\u0A71\u0A15 \u0A15\u0A30\u0A4B\u0964",
        buttonMsg: "\u0A38\u0A25\u0A3E\u0A28 \u0A2A\u0A4D\u0A30\u0A3E\u0A2A\u0A24 \u0A15\u0A30\u0A4B",
    },
    {
        language: "english",
        popupMsg: "Hello, user! In order to offer you a more personalized experience, we kindly request to click on continue.",
        buttonMsg: "Continue",
    }
];

function getMessagesByLanguage(language) {
    const message = popupMsgs.find(msg => msg.language === language);
    return message ? { popupMsg: message.popupMsg, buttonMsg: message.buttonMsg } : "";
}

function showError(error) {
	//debugger;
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
	            Steps to Enable Location Access </a> </div> `);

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
	
function getEcncryptedDataforMicrositePortalRequest(product,state,district,url,lat,long,cropList,pincode) {
	
	var contextPath =$('#contextPath').val(); 
	var Custmurl = contextPath+"/rest/webAPI/encryptJsonData";
	var bodydata = {product:product,state:state,district:district,completeUrl:url,latitude:lat,longitude:long,cropList:cropList,pincode:pincode}; 
	var reqData= JSON.stringify(bodydata);
	var companies='';
		$.ajax({ 
		  url: ""+Custmurl+"",
		  type: "POST",  
	 	  contentType: 'application/json',
		  data: reqData, 
		  async:false,
		  dataType: "json",
		  beforeSend: function(){
			  $(".ajax-loader").css('display','block');
	 	  },
		  success: function(data)
		  {
			 companies = data.response;  
		 } 
	});
	return companies;
}
	
function getCropListForRewardProgram(state,programId) {
	
	var contextPath =$('#contextPath').val(); 
	var Custmurl = contextPath+"/rest/webAPI/getCropListForRewardProgram";
	
	var bodydata = {state:state,programId:programId}; 
	var reqData= JSON.stringify(bodydata);
	var crops=[];
		$.ajax({ 
		  url: ""+Custmurl+"",
		  type: "POST",  
	 	  contentType: 'application/json',
		  data: reqData, 
		  async:false,
		  dataType: "json",
		  beforeSend: function(){
			  $(".ajax-loader").css('display','block');
	 	  },
		  success: function(data)
		  {
			 crops = data.response;  
		 } 
	});
	return crops;
}
	
