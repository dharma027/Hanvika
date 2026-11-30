CKEditor Plugin for Foundeo Spell Checker (http://foundeo.com/spell-checker/)

To Install:
===================
1) Copy this foundeospellchecker folder to your /ckeditor/plugins/ directory
2) Edit /ckeditor/config.js and add this line inside the function:

	config.extraPlugins = 'foundeospellchecker';

At this point you can now add a button to your toolbar called 'foundeospellchecker'

To Add Spell Checker Button to your CKEditor:
===================================================
Edit the /ckeditor/config.js and add:

	config.toolbar = 'SimpleSpellChecker';
	config.toolbar_SimpleSpellChecker = [ { name: 'simple', items : [ 'Bold','Italic','Underline' ] }, 
		{name:'spelling', items:['foundeospellchecker']}];	

See: http://docs.cksource.com/CKEditor_3.x/Developers_Guide/Toolbar for more info. 

Thanks to: Stuart Marshall for providing a starting point for this plugin.

Spell Checker Icon is part of the Silk Icon Set by Mark James (http://www.famfamfam.com/lab/icons/silk/) 
and is licensed under the Creative Commons Attribution 3.0 License. 