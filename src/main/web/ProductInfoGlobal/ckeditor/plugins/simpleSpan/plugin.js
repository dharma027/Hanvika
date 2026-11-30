CKEDITOR.plugins.add( 'simpleSpan',
{
	init: function( editor )
	{
		editor.addCommand( 'simpleSpanDialog', new CKEDITOR.dialogCommand( 'simpleSpanDialog' ) );
 
		editor.ui.addButton( 'SimpleSpan',
		{
			label: 'Span',
			command: 'simpleSpanDialog',
			icon: this.path + 'images/span.png'
		} );
 
		CKEDITOR.dialog.add( 'simpleSpanDialog', function( editor )
		{
			return {
				title : 'DropBox Properties',
				minWidth : 300,
				minHeight : 150,
				contents :
				[
					{
						id : 'general',
						label : 'Settings',
						elements :
						[
							{
								type : 'html',
								html : 'This dialog window adds a span.'		
							},
							{
								type : 'text',
								id : 'id',
								label : 'DropBox ID',
								validate : CKEDITOR.dialog.validate.notEmpty( 'The span must have an ID.' ),
								required : true,
								commit : function( data )
								{
									data.id = this.getValue();
								}
							}/*,
							{
								type : 'text',
								id : 'class',
								label : 'Class',
								commit : function( data )
								{
									data.class = this.getValue();
								}
							}*/
						]
					}
				],
				onOk : function()
				{
					var dialog = this,
						data = {},
						link = editor.document.createElement( 'span' );
					this.commitContent( data );
 
					link.setAttribute( 'id', data.id );
					link.setAttribute( 'class', 'dropBox' );
					link.setAttribute( 'style','border:2px solid;width:100px;margin:0px 2px;' );
 
					link.setHtml( "&nbsp;DropBox &nbsp;" );
					editor.insertElement( link );
				}
			};
		});
	}
});