$(document).ready(
		function() {
			$("#GenerateSecondaryCodesMenu").addClass('active-page');
			var getYearsData = getYears();
			var companies = getUniqueCompanies();
			$("#companyId").prop("disabled", true);
			$("#plant_list").prop("disabled", true);
			$("#plantID").prop("disabled", true);
			$("#lineName").prop("disabled", true);
			$("#lineid").prop("disabled", true);
			var companylen = companies.length;
			$.each(companies, function(index, value) {
				if (companylen == 1) {
					$('#companyList').append('<option value="' + value.companyName + '" selected>' + value.companyName + '</option>');
					$("#companyList").trigger('change');
				} else {
					$('#companyList').append('<option value="' + value.companyName + '">' + value.companyName + '</option>');
				}
			})
		}); 

$('body').on('change', '#companyList', function(e) {
	debugger;
	$('#lineid').val("");
	$('#plantID').val("");
	$('#companyId').empty();
	$('#plant_list').empty();
	$('#lineName').empty();
	$("#companyId").prop("disabled", false);
	var companyName = $(this).val();
	var companyCodes = getUniqueCompanyCodeByCompanyName(companyName);
	var companyCodesLen = companyCodes.length;
	if (companyCodesLen == 1) {
		$.each(companyCodes, function(index, value) {
			$('#companyId').append('<option value="' + value.companyCode + '" selected>' + value.companyCode + '</option>');
		});
		$("#companyId").trigger('change');
		$("#companyId").prop("disabled", true);
	}
	else {
		$('#companyId').append('<option value="0">Select company Code</option>');
		$.each(companyCodes, function(index, value) {
			$('#companyId').append('<option value="' + value.companyCode + '">' + value.companyCode + '</option>');
		});
	}
});
////Changing companyId
$('body').on('change', '#companyId', function(e) {
	debugger;
	$("#plant_list").empty();
	$('#lineName').empty();
	$('#lineid').val("");
	$('#plantID').val("");
	$("#plant_list").prop("disabled", false);
	var companyCode = $(this).val();
	var plantNames = getUniquePlantsByCompanyCode(companyCode);
	var plantNamesLen = plantNames.length;
	if (plantNamesLen == 1) {
		$.each(plantNames, function(index, value) {
			$('#plant_list').append('<option value="' + value.plantName + '" selected>' + value.plantName + '</option>');
		});
		$("#plant_list").trigger('change');
		$("#plant_list").prop("disabled", true);
	}
	else {
		$('#plant_list').append('<option value="0">Select Plant Name</option>');
		$.each(plantNames, function(index, value) {
			$('#plant_list').append('<option value="' + value.plantName + '">' + value.plantName + '</option>');
		});
	}

});

// //Changing PLANT NAME
$('body').on('change', '#plant_list', function(e) {
	debugger;
	$('#plantID').empty();
	$('#lineid').val("");
	$('#lineName').empty();
	$("#plantID").prop("disabled", false);
	var plantName = $(this).val();
	var companyCode = $('#companyId').val();
	getUniquePlantCodeBycompanyCodeAndPlantName(companyCode, plantName);
	$("#lineName").prop("disabled", false);
	getUniqueLineNameBycompanyCodeAndPlantName(companyCode, plantName);

});

// //Changing LINE NAME
$('body').on('change','#lineName', function(e) {
			debugger;
			$('#lineid').empty();
			$("#lineid").prop("disabled", false);
			var lineName = $(this).val();
			var companyCode = $('#companyId').val();
			var plantName = $('#plant_list').val();
			getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(companyCode,plantName, lineName)
		});

$('body').on('click', '#ServerCompanySubmit', function(e)
{
	e.preventDefault();
	debugger;
	var path = $('#contextPath').val();
	var companyId=$('#companyId').val();
	var plantCode=$('#plantID').val();
	var linceCode=$('#lineid').val();
	var year=$('#yearsList').val();
	var noofLots=$('#noofLots').val();  
	
	if(companyId && year && noofLots)
	{
			var bodydata = {companyId:companyId,plantId:plantCode,lineId:linceCode,year:year,noOfLots:noofLots,noOfCodes:''}; 
			var reqData= JSON.stringify(bodydata);
		
			$.ajax({ 
				  url: "../generate/generateSecondaryUniqueCodeMaster",
				  type: "POST", 
			 	  beforeSend: function(){
					  $(".ajax-loader2").css('display','block');
			 	  },
			 	  contentType: 'application/json',
				  data: reqData, 
				  dataType: "json",
				  success: function(data)
				  {
						  if(data.message=='Success'){
							  $(".ajax-loader2").css('display','none');
							  customAlert('Generate Codes','Secondary Codes Generated Sucessfully','success','<i class="icon-check"></i>');
							  window.setTimeout(function() {
								    //window.location.href ="../home";
								    location.href = path+"/Pages/SecondaryCodesGrid.jsp";
								}, 4000);
						  }else{
							  customAlert('Generate Codes','Codes Generate Error in Adding','danger','<i class="icon-circle-with-cross"></i>');
						  }
				  }
				  /*,complete:function(resp){ 
					  $(".ajax-loader2").css('display','none');
				  }*/
		 });
	}else{
		  customAlert('Company','Missing Fields','danger','<i class="icon-circle-with-cross"></i>');
	}
});

////enable save btn
$('body').on('change', '#yearsList,#companyList,#noofLots', function(e)
{
	var year=$("#yearsList" ).val(); 
	var companyId=$('#companyList').val();
	var nooflots=$('#noofLots').val();  
	if(parseInt(nooflots)>25)
		{
		alert("Max 25 lots will be allowed");
		$("#ServerCompanySubmit").prop("disabled", true);
	}
	else{
	if(year && companyId && nooflots){
		$("#ServerCompanySubmit").prop("disabled", false); 
	}else{
		$("#ServerCompanySubmit").prop("disabled", true);
	}
	}		
}); 

$('body').on('keydown', '#noofLots', function(e) {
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
 

function getUniqueCompanies(){
	var path  = $("#contextPath").val();
	//var customUrl = path+'/rest/centralDB/Company/getUniqueCompaniesList';	
	var customUrl = path+'/rest/centralDB/Company/getUniqueCompanies';
	var companies="";
	$.ajax({ 
		 url:""+customUrl+"",
		 type: "POST",
		 async: false,  
		 cache: true,
		 contentType: "application/json",
		 data: JSON.stringify({}),
		 dataType: "json",
		 success: function(resp)
		 {  
			 companies = resp.response; 			 			 
		 } 
	});
	return companies;
}
function getUniqueCompanyCodeByCompanyName(companyName) {
	debugger;
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueCompanyCodeByCompanyName';
	var companyId = "";
	$.ajax({
		url: "" + customUrl + "",
		type: "POST",
		async: false,
		cache: true,
		data: { companyName: companyName },
		dataType: "json",
		success: function(resp) {
			companyId = resp.response;
		}
	});
	return companyId;
}

function getUniquePlantsByCompanyCode(companyCode) {
	debugger;
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniquePlantsByCompanyCode';
	var plantsList = "";
	$.ajax({
		url: "" + customUrl + "",
		type: "POST",
		async: false,
		cache: true,
		data: { companyCode: companyCode },
		dataType: "json",
		success: function(resp) {
			plantsList = resp.response;
		}
	});
	return plantsList;
}

function getUniquePlantCodeBycompanyCodeAndPlantName(companyCode, plantName) {
	debugger;
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniquePlantCodeBycompanyCodeAndPlantName';
	$.ajax({
		url: "" + customUrl + "",
		type: "GET",
		async: false,
		cache: true,
		data: { companyCode: companyCode, plantName: plantName },
		dataType: "json",
		success: function(resp) {
			debugger;
			var data = resp.response;
			$("#plantID").val(data.plantCode);			
		}
	});
	$("#plantID").prop("disabled", true);
}

function getUniqueLineNameBycompanyCodeAndPlantName(companyCode,plantName) {
	debugger;
	$("#lineName").prop("disabled", false);
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueLineNameBycompanyCodeAndPlantName';
	$.ajax({
		url: "" + customUrl + "",
		type: "POST",
		async: false,
		cache: true,
		data: { companyCode: companyCode, plantName: plantName },
		dataType: "json",
		success : function(resp) {
			debugger;
			var lineNames=resp.response
			var lineNamesLen = lineNames.length;
			if (lineNamesLen == 1) {
				$.each(lineNames, function(index, value) {
					$('#lineName').append('<option value="' + value.lineName + '" selected>' + value.lineName + '</option>');
				});
				$("#lineName").trigger('change');
				$("#lineName").prop("disabled", true);
			}
			else {								
				$('#lineName').append('<option value="0">Select Line Name</option>');
				$.each(lineNames, function(index, value) {
					$('#lineName').append('<option value="' + value.lineName + '">' + value.lineName + '</option>');
				});
			}						
		}
	});
}

function getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(companyCode,plantName,lineName) {
	debugger;
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName';
	$.ajax({
		url: "" + customUrl + "",
		type: "POST",
		async: false,
		cache: true,
		data: {companyCode: companyCode,plantName: plantName,lineName: lineName },
		dataType: "json",
		success: function(resp) {			
			var data = resp.response;
			$("#lineid").val(data.lineCode);	
		}
	});
	$("#lineid").prop("disabled", true);
}




