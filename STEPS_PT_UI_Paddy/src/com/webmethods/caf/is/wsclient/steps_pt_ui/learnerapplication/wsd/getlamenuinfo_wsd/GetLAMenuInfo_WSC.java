package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.IgetLAMenuInfo_WSD_PortType.getLAMenuInfo.
 */
public class GetLAMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5374815787718986752L;

	/**
	 * Default constructor
	 */
	public GetLAMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.IgetLAMenuInfo_WSD_PortType.class, // port type proxy class
			"getLAMenuInfo", // method to invoke
			new String[] { "getLAMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLAMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLAMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5245919280398916608L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfo getLAMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfo getGetLAMenuInfo() {
			return getLAMenuInfo;
		}

		public void setGetLAMenuInfo(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfo getLAMenuInfo) {
			this.getLAMenuInfo = getLAMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.getLAMenuInfoResponse)result;
	}
	

		
}