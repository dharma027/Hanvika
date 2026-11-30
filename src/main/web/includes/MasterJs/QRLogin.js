


	$('body').on('click', '#SaveProductData', function(e)
		{
			e.preventDefault(); 
			var name=$("#name" ).val(); 
			var mobile_number=$('#mobileNumber').val();
			
			if(name && mobile_number )
			{
						var bodydata = {Name:name,MobileNumber:mobile_number}; 
						var reqData= JSON.stringify(bodydata);
						$.ajax({ 
							  url: "../rest/ois/saveUserAccessDetails",
							  type: "POST", 
						 	  contentType: 'application/json',
							  data: reqData, 
							  dataType: "json",
							  beforeSend: function(){
								  $(".ajax-loader").css('display','block');
						 	  },
							  success: function(data)
							  {  
								  debugger;
								  if(data.statusCode=='200'){
									  customAlert('Product','Save Product Sucessfully','success','<i class="icon-check"></i>');
									  window.setTimeout(function() {
										    window.location.href ="./Products.jsp";
										}, 4000); 
								  }else{
									  customAlert('Product','Error in Adding','danger','<i class="icon-circle-with-cross"></i>');
								  }
						 		    
							 },
						     complete:function(resp){ 
						    	 
						    	 $(".ajax-loader").css('display','none');
							 }  
						});
						
						
			}else{
				
				 customAlert('Product','Enter Missing Fields','danger','<i class="icon-circle-with-cross"></i>');
			}
			
		});

	////enable save btn
	$('body').on('change', '#MRP,#gtinNumber,#companyList', function(e)
	{
		var name=$("#name" ).val(); 
		var mobile_number=$('#mobileNumber').val();
			
		
		if(name && mobile_number )//&& pack_unit && gtinNumber && MRP>0 && companyId
		{
			$("#SaveProductData").prop("disabled", false); 
		}else{
			$("#SaveProductData").prop("disabled", true);
		}
	});
	
	
	