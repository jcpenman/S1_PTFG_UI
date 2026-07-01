package com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType_WSD_PortType.IdDescriptionForNoteType.
 */
public class IdDescriptionForNoteType_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7687784188378238976L;

	/**
	 * Default constructor
	 */
	public IdDescriptionForNoteType_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType_WSD_PortType.class, // port type proxy class
			"IdDescriptionForNoteType", // method to invoke
			new String[] { "idDescriptionForNoteType", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:IdDescriptionForNoteType_WSD.wsdl");
		setMapUrls(new String[] { "classpath:IdDescriptionForNoteType_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5122157290264714240L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType idDescriptionForNoteType  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType getIdDescriptionForNoteType() {
			return idDescriptionForNoteType;
		}

		public void setIdDescriptionForNoteType(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType idDescriptionForNoteType) {
			this.idDescriptionForNoteType = idDescriptionForNoteType;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteTypeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteTypeResponse)result;
	}
	

		
}