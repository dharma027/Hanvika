var foundeoSpellCheckerElement = null;
var foundeoSpellcheckerCommand= {
    exec:function(editor){
        var selection = null;
        foundeoSpellCheckerElement = editor.document.$.body;
		selection = foundeoSpellCheckerElement.innerHTML;
        if (selection.length != 0 && selection != "<DIV></DIV>" && selection != "<div><br></div>") {
			if (typeof(spell) != 'function') {
				alert('The Foundeo Spell Checker spell.js file was not loaded. Please include it with a script tag.')
			} else {
				spell('foundeoSpellCheckerElement.innerHTML');
			}
		}
		else {
			alert('No Content to Spell Check.');
			console.dir(editor);
		}
    },
	modes: {wysiwyg:1}
};

CKEDITOR.plugins.add('foundeospellchecker',{
	init:function(editor){
		editor.addCommand('foundeospellchecker',foundeoSpellcheckerCommand);
		editor.ui.addButton('foundeospellchecker',{
			label:'Check Spelling',
			icon: this.path + 'spellcheck.png',   
			command:'foundeospellchecker'
		});
		
	}
});                                                                                           
