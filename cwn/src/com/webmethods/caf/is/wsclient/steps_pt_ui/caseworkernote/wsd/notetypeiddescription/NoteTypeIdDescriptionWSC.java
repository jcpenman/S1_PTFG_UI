package com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.ISTEPS_PT_UICaseworkerNoteWSD_noteTypeIdDescription_PortType.noteTypeIdAndDescription.
 */
public class NoteTypeIdDescriptionWSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7556837532302880768L;

	/**
	 * Default constructor
	 */
	public NoteTypeIdDescriptionWSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.ISTEPS_PT_UICaseworkerNoteWSD_noteTypeIdDescription_PortType.class, // port type proxy class
			"noteTypeIdAndDescription", // method to invoke
			new String[] { "noteTypeIdAndDescription", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescription.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:noteTypeIdDescription.wsdl");
		setMapUrls(new String[] { "classpath:noteTypeIdDescription.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescriptionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1345354575162281984L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescription noteTypeIdAndDescription  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescription() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescription getNoteTypeIdAndDescription() {
			return noteTypeIdAndDescription;
		}

		public void setNoteTypeIdAndDescription(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescription noteTypeIdAndDescription) {
			this.noteTypeIdAndDescription = noteTypeIdAndDescription;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescriptionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.notetypeiddescription.noteTypeIdAndDescriptionResponse)result;
	}
	

		
}