$('.datepicker').pickadate()

$('.datepicker-custom-labels').pickadate({
  weekdaysShort: ['Su', 'Mo', 'Tu', 'We', 'Th', 'Fr', 'Sa'],
	showMonthsShort: true
})

$('.datepicker-custom-buttons').pickadate({
	today: '',
	clear: 'Clear',
	close: 'Cancel'
})

$('.datepicker-date-format').pickadate({
	// Escape any “rule” characters with an exclamation mark (!).
	 
	format: 'dd-mmm-yyyy',
	formatSubmit: 'dd-mm-yyyy',
	hiddenPrefix: 'prefix__',
	hiddenSuffix: '__suffix'
})

$('.datepicker-date-format2').pickadate({
	// Escape any “rule” characters with an exclamation mark (!).
	formatSubmit: 'yyyy/mm/dd',
	hiddenName: true
})

$('.datepicker-date-limit').pickadate({
	min: new Date(2019,3,20),
	max: new Date(2019,10,15)
})

$('.datepicker-min-max').pickadate({
	// An integer (positive/negative) sets it relative to today.
	min: -15,
	// `true` sets it to today. `false` removes any limits.
	max: true
})

$('.datepicker-disable-weeks').pickadate({
	disable: [
	  1, 4, 7
	]
})

$('.datepicker-container').pickadate({
	container: '#root-picker-outlet'
})

$('.datepicker-dropdowns').pickadate({
	selectYears: true,
	selectMonths: true
})


$('.datepicker-set-years').pickadate({
	// `true` defaults to 10.
	selectYears: 4
})



//////////////custom date format in OI Project

var today = new Date();
 


$('.FromDateFormat').pickadate({
	// Escape any “rule” characters with an exclamation mark (!). 
	min: today, 
    today: "",
    close: "",
    clear: "", 
	format: 'dd mmm yyyy',
	formatSubmit: 'dd-mm-yyyy',
	hiddenPrefix: 'prefix__',
	hiddenSuffix: '__suffix', 
})

 

$('.ToDateFormat').pickadate({ 
    //selectMonths: true, // Creates a dropdown to control month  
    format: 'dd mmm yyyy',
    formatSubmit: 'yyyy-mm-dd',
})

