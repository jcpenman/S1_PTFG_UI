package com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.ISTEPS_PT_UIShared_ResourcesWSD_getSession_PortType.getSession.
 */
public class GetSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8308708710652665856L;

	/**
	 * Default constructor
	 */
	public GetSession_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.ISTEPS_PT_UIShared_ResourcesWSD_getSession_PortType.class, // port type proxy class
			"getSession", // method to invoke
			new String[] { "getSession", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSession.wsdl");
		setMapUrls(new String[] { "classpath:getSession.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2948923801278447616L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSession getSession  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSession() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSession getGetSession() {
			return getSession;
		}

		public void setGetSession(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSession getSession) {
			this.getSession = getSession;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSessionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getsession.getSessionResponse)result;
	}
	

		
}