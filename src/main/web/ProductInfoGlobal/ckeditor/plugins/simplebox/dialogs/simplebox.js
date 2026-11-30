CKEDITOR.dialog.add( 'simplebox', function( editor ) {
	return {
		title: 'Add Holder Data',
		minWidth: 500,
		minHeight: 250,
		contents: [
			{
				id: 'info',
				elements: [ 
					  {
						id: 'width',
						type: 'text',
						label: 'Width',
						width: '100px',
						setup: function( widget ) {
							this.setValue( widget.data.width );
						},
						commit: function( widget ) {
							widget.setData( 'width', this.getValue() );
						}
					},
					{
					    type: 'text',
					    id: 'holder',
					    label: 'Holder',
					    'default': 'H1',
					     validate: function() {
					        if ( !this.getValue() ) {
					            api.openMsgDialog( '', 'Name cannot be empty.' );
					            return false;
					        }
					    },
					    
					},
					{
				        type: 'textarea',
				        id: 'answers',
				        label: 'Possible Answers (Enter values with ,)',
				        'default': '',
				        validate: function() {
				            if ( this.getValue().length < 5 ) {
				                api.openMsgDialog( 'The Answers is too short.' );
				                return false;
				            }
				        }
				    }
				]
			}
		]
	};
} );