package com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.IdeleteProviderContEmail_WSD_PortType.deleteProviderContEmail.
 */
public class DeleteProviderContEmail_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4920854358668831744L;

	/**
	 * Default constructor
	 */
	public DeleteProviderContEmail_WSC() {
		super(com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.IdeleteProviderContEmail_WSD_PortType.class, // port type proxy class
			"deleteProviderContEmail", // method to invoke
			new String[] { "deleteProviderContEmail", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmail.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteProviderContEmail_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteProviderContEmail_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmailResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 361577901946913792L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmail deleteProviderContEmail  = new  com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmail() ;

		public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmail getDeleteProviderContEmail() {
			return deleteProviderContEmail;
		}

		public void setDeleteProviderContEmail(com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmail deleteProviderContEmail) {
			this.deleteProviderContEmail = deleteProviderContEmail;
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
	public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmailResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.deleteProviderContEmailResponse)result;
	}
	

		
}