package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.IgetLDMenuInfo_WSD_PortType.getLDMenuInfo.
 */
public class GetLDMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1498815594167494656L;

	/**
	 * Default constructor
	 */
	public GetLDMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.IgetLDMenuInfo_WSD_PortType.class, // port type proxy class
			"getLDMenuInfo", // method to invoke
			new String[] { "getMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLDMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLDMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6192058143223214080L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfo getMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfo getGetMenuInfo() {
			return getMenuInfo;
		}

		public void setGetMenuInfo(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfo getMenuInfo) {
			this.getMenuInfo = getMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.getMenuInfoResponse)result;
	}
	

		
}