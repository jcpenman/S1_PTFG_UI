package com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.IgetAppStatus_WSD_PortType.getAppStatus.
 */
public class GetAppStatusLC_WSD extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3871482590470609920L;

	/**
	 * Default constructor
	 */
	public GetAppStatusLC_WSD() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.IgetAppStatus_WSD_PortType.class, // port type proxy class
			"getAppStatus", // method to invoke
			new String[] { "getAppStatus", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAppStatus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAppStatus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4359714785482132480L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatus getAppStatus  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatus() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatus getGetAppStatus() {
			return getAppStatus;
		}

		public void setGetAppStatus(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatus getAppStatus) {
			this.getAppStatus = getAppStatus;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatusResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.getAppStatusResponse)result;
	}
	

		
}