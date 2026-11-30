$(document).ready(function() { 
$( "#LoginForm" ).submit(function( event ) { 
	event.preventDefault();
	var form = $("#LoginForm");
	form.validate({
		errorElement: 'label',
		errorClass: 'error',
		highlight: function(element, errorClass, validClass) {
			$(element).closest('.form-group').removeClass('has-success').addClass('has-error');
			$(element).closest('.form-check').removeClass('has-success').addClass('has-error');
		},
		unhighlight: function(element, errorClass, validClass) {
			$(element).closest('.form-group').removeClass('has-error').addClass('has-success');
			$(element).closest('.form-check').removeClass('has-error').addClass('has-success');
		},
		rules: {
			"userName": "required",
			"password": "required"
		},
		errorPlacement: function(error, element) {
			$(element).closest('.form-group').append(error).addClass('has-error');
		},
		messages: {
			"userName": "User Name  is required",
			"password": "Password is required"
		}
	});
	if (form.valid() === true)
	{	
		$('#LoginForm')[0].submit();
	}
});
});


$(".nav-link").removeClass("active-page");
 