package com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.IgetAuditInformation_WSD_PortType.getAuditList.
 */
public class GetAuditList_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7464059126217108480L;

	/**
	 * Default constructor
	 */
	public GetAuditList_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.IgetAuditInformation_WSD_PortType.class, // port type proxy class
			"getAuditList", // method to invoke
			new String[] { "getAuditData", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditData.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAuditInformation_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAuditInformation_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditDataResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7560609951218330624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditData getAuditData  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditData() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditData getGetAuditData() {
			return getAuditData;
		}

		public void setGetAuditData(com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditData getAuditData) {
			this.getAuditData = getAuditData;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditDataResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.getAuditDataResponse)result;
	}
	

		
}