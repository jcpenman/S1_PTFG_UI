package com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.IsetDocumentEntry_WSD_PortType.setDocumentEntry.
 */
public class SetDocumentEntry_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3349091212441943040L;

	/**
	 * Default constructor
	 */
	public SetDocumentEntry_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.IsetDocumentEntry_WSD_PortType.class, // port type proxy class
			"setDocumentEntry", // method to invoke
			new String[] { "setDocumentEntry", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntry.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setDocumentEntry_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setDocumentEntry_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 677416529732044800L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntry setDocumentEntry  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntry() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntry getSetDocumentEntry() {
			return setDocumentEntry;
		}

		public void setSetDocumentEntry(com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntry setDocumentEntry) {
			this.setDocumentEntry = setDocumentEntry;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.setDocumentEntryResponse)result;
	}
	

		
}