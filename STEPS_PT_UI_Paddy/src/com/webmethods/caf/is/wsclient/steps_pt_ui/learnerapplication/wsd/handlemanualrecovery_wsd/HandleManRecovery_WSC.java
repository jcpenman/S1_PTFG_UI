package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.IhandleManualRecovery_WSD_PortType.handleManualRecovery.
 */
public class HandleManRecovery_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1886406906321486848L;

	/**
	 * Default constructor
	 */
	public HandleManRecovery_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.IhandleManualRecovery_WSD_PortType.class, // port type proxy class
			"handleManualRecovery", // method to invoke
			new String[] { "handleManualRecovery", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecovery.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:handleManualRecovery_WSD.wsdl");
		setMapUrls(new String[] { "classpath:handleManualRecovery_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecoveryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3860785559426963456L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecovery handleManualRecovery  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecovery() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecovery getHandleManualRecovery() {
			return handleManualRecovery;
		}

		public void setHandleManualRecovery(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecovery handleManualRecovery) {
			this.handleManualRecovery = handleManualRecovery;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecoveryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.handleManualRecoveryResponse)result;
	}
	

		
}