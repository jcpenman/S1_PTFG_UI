package com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.ISTEPS_PT_UICaseworkerNoteWSD_getNoteIdAndDesription_PortType.getNoteIDAndDescription.
 */
public class GetNoteIDAndDescriptionWSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6391435662770310144L;

	/**
	 * Default constructor
	 */
	public GetNoteIDAndDescriptionWSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.ISTEPS_PT_UICaseworkerNoteWSD_getNoteIdAndDesription_PortType.class, // port type proxy class
			"getNoteIDAndDescription", // method to invoke
			new String[] { "getNoteIDAndDescription", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescription.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getNoteIdAndDesription.wsdl");
		setMapUrls(new String[] { "classpath:getNoteIdAndDesription.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescriptionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7362185846485772288L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescription getNoteIDAndDescription  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescription() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescription getGetNoteIDAndDescription() {
			return getNoteIDAndDescription;
		}

		public void setGetNoteIDAndDescription(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescription getNoteIDAndDescription) {
			this.getNoteIDAndDescription = getNoteIDAndDescription;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescriptionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getnoteidanddesription.getNoteIDAndDescriptionResponse)result;
	}
	

		
}