package com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.IgetAvailableLearnerSessions_WSD_PortType.getAvailableLearnerSessions.
 */
public class GetSess_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1445185606494358528L;

	/**
	 * Default constructor
	 */
	public GetSess_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.IgetAvailableLearnerSessions_WSD_PortType.class, // port type proxy class
			"getAvailableLearnerSessions", // method to invoke
			new String[] { "getAvailableLearnerSessions", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessions.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAvailableLearnerSessions_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAvailableLearnerSessions_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessionsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3035640095718749184L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessions getAvailableLearnerSessions  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessions() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessions getGetAvailableLearnerSessions() {
			return getAvailableLearnerSessions;
		}

		public void setGetAvailableLearnerSessions(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessions getAvailableLearnerSessions) {
			this.getAvailableLearnerSessions = getAvailableLearnerSessions;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessionsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.getAvailableLearnerSessionsResponse)result;
	}
	

		
}