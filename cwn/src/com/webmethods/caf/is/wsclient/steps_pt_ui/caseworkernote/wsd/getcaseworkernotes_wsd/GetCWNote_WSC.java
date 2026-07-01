package com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.IgetCaseWorkerNotes_WSD_PortType.getCWNote.
 */
public class GetCWNote_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4510644898232705024L;

	/**
	 * Default constructor
	 */
	public GetCWNote_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.IgetCaseWorkerNotes_WSD_PortType.class, // port type proxy class
			"getCWNote", // method to invoke
			new String[] { "getCWNote", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNote.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCaseWorkerNotes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCaseWorkerNotes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNoteResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3828563212202172416L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNote getCWNote  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNote() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNote getGetCWNote() {
			return getCWNote;
		}

		public void setGetCWNote(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNote getCWNote) {
			this.getCWNote = getCWNote;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNoteResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNoteResponse)result;
	}
	

		
}