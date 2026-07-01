package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.IgetStatusList_WSD_PortType.getStatusArray.
 */
public class GetStatusArray_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3200475072498463744L;

	/**
	 * Default constructor
	 */
	public GetStatusArray_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.IgetStatusList_WSD_PortType.class, // port type proxy class
			"getStatusArray", // method to invoke
			new String[] { "getStatusArray", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArray.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStatusList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStatusList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArrayResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 35557195669806080L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArray getStatusArray  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArray() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArray getGetStatusArray() {
			return getStatusArray;
		}

		public void setGetStatusArray(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArray getStatusArray) {
			this.getStatusArray = getStatusArray;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArrayResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.getStatusArrayResponse)result;
	}
	

		
}