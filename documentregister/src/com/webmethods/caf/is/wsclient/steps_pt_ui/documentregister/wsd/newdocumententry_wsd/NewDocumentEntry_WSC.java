package com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.InewDocumentEntry_WSD_PortType.newDocumentEntry.
 */
public class NewDocumentEntry_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5672150486878520320L;

	/**
	 * Default constructor
	 */
	public NewDocumentEntry_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.InewDocumentEntry_WSD_PortType.class, // port type proxy class
			"newDocumentEntry", // method to invoke
			new String[] { "newDocumentEntry", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntry.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:newDocumentEntry_WSD.wsdl");
		setMapUrls(new String[] { "classpath:newDocumentEntry_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6707794085948965888L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntry newDocumentEntry  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntry() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntry getNewDocumentEntry() {
			return newDocumentEntry;
		}

		public void setNewDocumentEntry(com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntry newDocumentEntry) {
			this.newDocumentEntry = newDocumentEntry;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.newDocumentEntryResponse)result;
	}
	

		
}