package com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.IgetLatestApplication_WSD_PortType.getLatestApplication.
 */
public class GetLatestApp_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4973695925178341376L;

	/**
	 * Default constructor
	 */
	public GetLatestApp_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.IgetLatestApplication_WSD_PortType.class, // port type proxy class
			"getLatestApplication", // method to invoke
			new String[] { "getLatestApplication", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplication.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLatestApplication_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLatestApplication_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplicationResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5964703813849339904L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplication getLatestApplication  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplication() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplication getGetLatestApplication() {
			return getLatestApplication;
		}

		public void setGetLatestApplication(com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplication getLatestApplication) {
			this.getLatestApplication = getLatestApplication;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplicationResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.getLatestApplicationResponse)result;
	}
	

		
}