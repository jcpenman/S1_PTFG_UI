package com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.IgetDocumentEntries_WSD_PortType.getDocumentEntries.
 */
public class GetDocumentEntries_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8054583485319617536L;

	/**
	 * Default constructor
	 */
	public GetDocumentEntries_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.IgetDocumentEntries_WSD_PortType.class, // port type proxy class
			"getDocumentEntries", // method to invoke
			new String[] { "getDocumentEntries", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntries.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDocumentEntries_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDocumentEntries_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntriesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5769873020985199616L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntries getDocumentEntries  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntries() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntries getGetDocumentEntries() {
			return getDocumentEntries;
		}

		public void setGetDocumentEntries(com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntries getDocumentEntries) {
			this.getDocumentEntries = getDocumentEntries;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntriesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentEntriesResponse)result;
	}
	

		
}