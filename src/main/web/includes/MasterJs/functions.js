//////////////////////////////alerts
function customAlert(heading,message,type,icon)
{
	// alert('hi');	 
	 messages.show(""+message+"",
	 {
			type: ''+type+'',
			title: '<strong>'+heading+'</strong>',
			icon: ''+icon+'',
			delay: 3300,
			timer: 3000, 
			animate: {
				enter: 'animated fadeInUp',
				exit: 'animated fadeOutDown'
			}
	 });
} 
/////get count of printings done

function getYears()
{ 
	debugger;
	var currentYear = new Date().getFullYear(); 
	var  nextYear =  currentYear+1;
	 
	$('#yearsList').append('<option value="'+currentYear+'" >'+currentYear+'</option><option value="'+nextYear+'" >'+nextYear+'</option>');
}