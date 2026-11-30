$(document).ready(function() {
	debugger;
	$("#UploadExcelCodesMenu").addClass('active-page');
});

$('body').on('click', '#btnFileUpload', function(e)
{
debugger;
var flag=true;
//var schoolId=$("#schoolsListt").val();
//var curriculumnId=$("#curriculumMapList").val();
//var academicYear=$("#academicYears").val();
var file_data =$('#multipartFile')[0].files[0];

if(file_data==undefined){
alert('Please Browse Attachment');
flag=false;
}
// Allowing file type
alert(file_data.name);
var allowedExtensions =/(\xlsx|\xls|\csv)$/i;
alert(allowedExtensions.exec(file_data.name));
if (!allowedExtensions.exec(file_data.name)) {
alert('Invalid file type');
return false;
}
if(flag==true)
{
var form_data = new FormData();
var file_data =$('#multipartFile')[0].files[0];
form_data.append('multipartFile',file_data);
/*form_data.append('schoolId', schoolId);
form_data.append('cutticulumnId', curriculumnId);
form_data.append('academicYear',academicYear);*/
$.ajax({
type: "POST",
enctype: 'multipart/form-data',
processData: false,
contentType: false,
data: form_data,
// url: "../uploadExcel/uploadSchoolParentsDataExcelFile",
url: "../uploadExcel/uploadPrintedData",
beforeSend: function(){
$("#loader").show();
$("#downLoadExcelFile").prop('disabled', true);
$("#btnFileUpload").prop('disabled', true);
$("#resetData").prop('disabled', true);
},
success : function(resp)
{
debugger;
//var respValues = $.parseJSON(resp);
console.log(respValues.fileName);
if(resp.success!='false')
{
debugger;

alert(resp.message);
alert("Successfully Uploaded codes");

window.open(resp.fileName);
location.reload();
}
else{

alert(resp.message);
alert("Error while Saving ");

location.reload();
}
},
complete:function(resp){
$("#loader").hide();
$("#downLoadExcelFile").prop('disabled', false);
$("#btnFileUpload").prop('disabled', false);
$("#resetData").prop('disabled', false);
},
error: function(xhr, resp, text)
{
alert("Remote Exception");
}
});
/*var fileupload = $("#FileUpload1");
var filePath = $("#spnFilePath");
var button = $("#btnFileUpload");
button.click(function () {
fileupload.click();
});
fileupload.change(function (e)
{
});*/
}
});

