package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.IgetTypeList_WSD_PortType.getTypeArray.
 */
public class GetTypeArray_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6434701534847108096L;

	/**
	 * Default constructor
	 */
	public GetTypeArray_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.IgetTypeList_WSD_PortType.class, // port type proxy class
			"getTypeArray", // method to invoke
			new String[] { "getTypeArray", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArray.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTypeList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTypeList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArrayResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1263024506225118208L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArray getTypeArray  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArray() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArray getGetTypeArray() {
			return getTypeArray;
		}

		public void setGetTypeArray(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArray getTypeArray) {
			this.getTypeArray = getTypeArray;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArrayResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.getTypeArrayResponse)result;
	}
	

		
}