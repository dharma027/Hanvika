/**
 * @license Copyright (c) 2003-2019, CKSource - Frederico Knabben. All rights reserved.
 * For licensing, see https://ckeditor.com/legal/ckeditor-oss-license
 */
 
CKEDITOR.editorConfig = function( config ) 
{  
			 
			config.scayt_autoStartup = true; 
			config.defaultLanguage = 'en-gb';
			config.scayt_uiTabs = '0,0,0';
			config.allowedContent = true; 
			config.extraPlugins = 'language'; 
			config.pasteFromWordRemoveStyles = false;
			config.fillEmptyBlocks = false;
			config.font_defaultLabel = 'Arial';
			config.fontSize_defaultLabel = '12';
			config.enterMode = CKEDITOR.ENTER_BR;
			config.toolbar = [ 
			         [ 'Source','-','Save','NewPage','DocProps','Preview','Print','-','Templates' ],
			  		 [ 'Cut','Copy','Paste','PasteText','PasteFromWord','-','Undo','Redo' ],
			  		 [ 'Find','Replace','-','SelectAll','-','SpellChecker', 'Scayt' ,'foundeospellchecker'],
			  		 [ 'Form', 'Checkbox', 'Radio', 'TextField', 'Textarea', 'Select', 'Button', 'ImageButton', 'HiddenField','language'],
			  		 [ 'Bold','Italic','Underline','Strike','Subscript','Superscript','-','RemoveFormat','fmath_formula','FMathEditor'],
			  		 [ 'NumberedList','BulletedList', 'Outdent','Indent','-','Blockquote','CreateDiv','SimpleSpan','-','JustifyLeft','JustifyCenter','JustifyRight','JustifyBlock','-','BidiLtr','BidiRtl' ],
			  		 [ 'Link','Unlink','Anchor' ],
			  		 [ 'Image','Flash','Table','HorizontalRule','Smiley','SpecialChar','PageBreak','Iframe' ],
			  		 [ 'Styles','Format','Font','FontSize' ],
			  		 [ 'TextColor','BGColor','Maximize', 'ShowBlocks','-','About']
			        ]; 
		    config.syntaxhighlight_hideControls = true; 
		    config.languages = 'vi';   
		    config.filebrowserUploadMethod = 'form'; 
		    var appFolder = "/" + location.pathname.split('/')[1];
		    appFolder="/OIS";
		    config.filebrowserBrowseUrl =  appFolder+'/ProductInfoGlobal/ckfinder/ckfinder.html';
		    config.filebrowserImageBrowseUrl = appFolder+'/ProductInfoGlobal/ckfinder/ckfinder.html?type=resources';
		    config.filebrowserFlashBrowseUrl = appFolder+'/ProductInfoGlobal/ckfinder/ckfinder.html?type=Flash';
		    config.filebrowserUploadUrl = appFolder+'/ProductInfoGlobal/ckfinder/core/connector/java/connector.java?command=QuickUpload&type=Files'; 
		    config.filebrowserImageUploadUrl = appFolder+'/ProductInfoGlobal/ckfinder/core/connector/java/connector.java?command=QuickUpload&type=resources'; 
		    config.filebrowserFlashUploadUrl = appFolder+'/ProductInfoGlobal/ckfinder/core/connector/java/connector.java?command=QuickUpload&type=Flash'; 
		   
	    CKFinder.setupCKEditor(null, appFolder+'/ProductInfoGlobal/ckfinder/'); 
	 
};
