package com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.IgetCourseInfo_WSD_PortType.getCourseInfo.
 */
public class GetCourseInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1817877946421772288L;

	/**
	 * Default constructor
	 */
	public GetCourseInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.IgetCourseInfo_WSD_PortType.class, // port type proxy class
			"getCourseInfo", // method to invoke
			new String[] { "getCourseInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8756144272523631616L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfo getCourseInfo  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfo() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfo getGetCourseInfo() {
			return getCourseInfo;
		}

		public void setGetCourseInfo(com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfo getCourseInfo) {
			this.getCourseInfo = getCourseInfo;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.getCourseInfoResponse)result;
	}
	

		
}