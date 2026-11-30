$(document).ready(function() {
	// Highlights the active vertical menu list context item explicitly
	$("#GeneratePrimaryCodesMenu").addClass('active-page');
	getYears();
	var companies1 = getUniqueCompanies();
	
	$("#companyId").prop("disabled", true);    // CompanyCode
	$("#plantID").prop("disabled", true);      // PlantCode
	$("#lineName").prop("disabled", true);     // LineName
	$("#lineid").prop("disabled", true);       // LineCode
	$("#plant_list").prop("disabled", true);   // PlantName

	$.each(companies1, function(index, value) {
		var companylen = companies1.length;
		if (companylen == 1) {
			$('#companyList').append('<option value="' + value.companyName + '" selected>' + value.companyName + '</option>');
			$("#companyList").trigger('change');
		} else {
			$('#companyList').append('<option value="' + value.companyName + '">' + value.companyName + '</option>');
		}
	});
});

$('body').on('change', '#companyList', function(e) {
	$('#plantID').val("");
	$('#lineid').val("");
	$('#companyId').empty();
	$('#plant_list').empty();
	$('#lineName').empty();
	$("#companyId").prop("disabled", false);
	
	var companyName = $(this).val();
	var companyIdList = getUniqueCompanyCodeByCompanyName(companyName);
	var companyIdListlen = companyIdList.length;
	
	if (companyIdListlen == 1) {
		$.each(companyIdList, function(index, value) {
			$('#companyId').append('<option value="' + value.companyCode + '" selected>' + value.companyCode + '</option>');
		});
		$("#companyId").trigger('change');
		$("#companyId").prop("disabled", true);
	} else {
		$('#companyId').append('<option value="0" hidden>Select Company Code</option>');
		$.each(companyIdList, function(index, value) {
			$('#companyId').append('<option value="' + value.companyCode + '">' + value.companyCode + '</option>');
		});
	}
});

$('body').on('change', '#companyId', function(e) {
	$('#plantID').val("");
	$('#lineid').val("");
	$('#plantID').empty();
	$('#plant_list').empty();
	$('#lineName').empty();
	$('#lineid').empty();
	$("#plant_list").prop("disabled", false);
	
	var companyCode = $(this).val();
	var plantNames = getUniquePlantsByCompanyCode(companyCode);
	var plantNamesLen = plantNames.length;
	
	if (plantNamesLen == 1) {
		$('#plantID').empty();
		$.each(plantNames, function(index, value) {
			$('#plant_list').append('<option value="' + value.plantName + '" selected>' + value.plantName + '</option>');
		});
		$("#plant_list").trigger('change');
		$("#plant_list").prop("disabled", true);
	} else {
		$('#plant_list').append('<option value="0" hidden>Select Plant Name</option>');
		$.each(plantNames, function(index, value) {
			$('#plant_list').append('<option value="' + value.plantName + '">' + value.plantName + '</option>');
		});
	}
});

$('body').on('change', '#plant_list', function(e) {
	$('#lineid').val("");
	$('#plantID').empty();
	$('#lineName').empty();
	$('#lineid').empty();
	
	var plantName = $(this).val();
	var companyCode = $('#companyId').val();
	getUniquePlantCodeBycompanyCodeAndPlantName(companyCode, plantName);
	$("#lineName").prop("disabled", false);
	getUniqueLineNameBycompanyCodeAndPlantName(companyCode, plantName);
});

$('body').on('change', '#lineName', function(e) {
	$('#lineid').empty();
	$("#lineid").prop("disabled", false);
	
	var lineName = $(this).val();
	var companyCode = $('#companyId').val();
	var plantName = $('#plant_list').val();
	getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(companyCode, plantName, lineName);
	$("#lineid").prop("disabled", true);
});

$('body').on('change input', '#yearsList, #companyList, #noofLots', function(e) {
	var year = $("#yearsList").val();
	var companyId = $('#companyList').val();
	var nooflots = $('#noofLots').val();
	
	if (parseInt(nooflots) > 25) {
		alert("Max 25 lots will be allowed");
		$("#ServerCompanySubmit").prop("disabled", true);
	} else {
		if (year && companyId && nooflots && parseInt(nooflots) > 0) {
			$("#ServerCompanySubmit").prop("disabled", false);
		} else {
			$("#ServerCompanySubmit").prop("disabled", true);
		}
	}
});

$('body').on('keydown', '#noofLots', function(e) {
	if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
		(e.keyCode === 65 && (e.ctrlKey === true || e.metaKey === true)) ||
		(e.keyCode >= 35 && e.keyCode <= 40)) {
		return;
	}
	if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
		e.preventDefault();
	}
});

$('body').on('click', '#ServerCompanySubmit', function(e) {
	e.preventDefault();    
	var companyId = $('#companyId').val();
	var plantCode = $('#plantID').val();
	var linceCode = $('#lineid').val();
	var year = $('#yearsList').val();
	var noofLots = $('#noofLots').val();  

	if (companyId && year && noofLots) {
		var bodydata = {companyId:companyId, plantId:plantCode, lineId:linceCode, year:year, noOfLots:noofLots, noOfCodes:''}; 
		var reqData = JSON.stringify(bodydata);

		$.ajax({ 
			url: "../generate/generateUniqueCodeMaster",
			type: "POST", 
			beforeSend: function(){
				$("#formSubmitLoader").fadeIn(150);
			},
			contentType: 'application/json',
			data: reqData, 
			dataType: "json",
			success: function(data) {
				if (data.message == 'Success') {
					customAlert('Generate Codes','Codes Generated Successfully','success','<i class="fa-solid fa-circle-check"></i>');
					window.setTimeout(function() {
						window.location.href = "../home";
					}, 3500);
				} else {
					customAlert('Generate Codes','Codes Generate Error in Adding','danger','<i class="fa-solid fa-circle-xmark"></i>');
				}
			},
			complete: function(resp){ 
				$("#formSubmitLoader").fadeOut(150);
			}
		});
	} else {
		customAlert('Company','Missing Fields','danger','<i class="fa-solid fa-triangle-exclamation"></i>');
	}
});

function getUniqueCompanies() {
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueCompanies';
	var companies = "";
	$.ajax({
		url: customUrl,
		type: "POST",
		async: false,
		cache: true,
		contentType: "application/json",
		data: JSON.stringify({}),
		dataType: "json",
		success: function(resp) {
			companies = resp.response;
		}
	});
	return companies;
}

function getUniqueCompanyCodeByCompanyName(companyName) {
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueCompanyCodeByCompanyName';
	var companyIdList = "";
	$.ajax({
		url: customUrl,
		type: "POST",
		async: false,
		cache: true,
		data: { companyName: companyName },
		dataType: "json",
		success: function(resp) {
			companyIdList = resp.response;
		}
	});
	return companyIdList;
}

function getUniquePlantsByCompanyCode(companyCode) {
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniquePlantsByCompanyCode';
	var plantNamesList = "";
	$.ajax({
		url: customUrl,
		type: "POST",
		async: false,
		cache: true,
		data: { companyCode: companyCode },
		dataType: "json",
		success: function(resp) {
			plantNamesList = resp.response;
		}
	});
	return plantNamesList;
}

function getUniquePlantCodeBycompanyCodeAndPlantName(companyCode, plantName) {
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniquePlantCodeBycompanyCodeAndPlantName';
	$.ajax({
		url: customUrl,
		type: "GET",
		async: false,
		cache: true,
		data: { companyCode: companyCode, plantName: plantName },
		dataType: "json",
		success: function(resp) {
			var data = resp.response;
			var plant = $("#plant_list option:selected").val();
			if (plant) {
				$("#plantID").val(data.plantCode);
			} else {
				$("#plantID").val("");
			}
		}
	});
	$("#plantID").prop("disabled", true);
}

function getUniqueLineNameBycompanyCodeAndPlantName(companyCode, plantName) {
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueLineNameBycompanyCodeAndPlantName';
	$.ajax({
		url: customUrl,
		type: "POST",
		async: false,
		cache: true,
		data: { companyCode: companyCode, plantName: plantName },
		dataType: "json",
		success: function(resp) {
			var response = resp.response;
			var respLen = response.length;
			var sle = (respLen == 1) ? 'selected' : '';
			
			$('#lineName').empty();
			if (respLen == 1) {
				$.each(response, function(index, value) {
					$('#lineName').append('<option value="' + value.lineName + '" ' + sle + '>' + value.lineName + '</option>');
				});
				$("#lineName").trigger('change');
				$("#lineName").prop("disabled", true);
			} else {
				$('#lineName').append('<option value="0" hidden>Select Line Name</option>');
				$.each(response, function(index, value) {
					$('#lineName').append('<option value="' + value.lineName + '">' + value.lineName + '</option>');
				});
			}
		}
	});
}

function getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(companyCode, plantName, lineName) {
	var path = $("#contextPath").val();
	var customUrl = path + '/rest/centralDB/Company/getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName';
	$.ajax({
		url: customUrl,
		type: "POST",
		async: false,
		cache: true,
		data: { companyCode: companyCode, plantName: plantName, lineName: lineName },
		dataType: "json",
		success: function(resp) {
			var data = resp.response;
			$("#lineid").val(data.lineCode);
		}
	});
}