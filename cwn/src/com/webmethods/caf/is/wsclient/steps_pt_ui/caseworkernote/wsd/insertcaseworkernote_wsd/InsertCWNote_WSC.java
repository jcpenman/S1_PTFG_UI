package com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.IinsertCaseWorkerNote_WSD_PortType.insertCWNote.
 */
public class InsertCWNote_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8470386612493985792L;

	/**
	 * Default constructor
	 */
	public InsertCWNote_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.IinsertCaseWorkerNote_WSD_PortType.class, // port type proxy class
			"insertCWNote", // method to invoke
			new String[] { "insertCWNote", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNote.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertCaseWorkerNote_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertCaseWorkerNote_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNoteResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4398610940940577792L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNote insertCWNote  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNote() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNote getInsertCWNote() {
			return insertCWNote;
		}

		public void setInsertCWNote(com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNote insertCWNote) {
			this.insertCWNote = insertCWNote;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNoteResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.insertCWNoteResponse)result;
	}
	

		
}