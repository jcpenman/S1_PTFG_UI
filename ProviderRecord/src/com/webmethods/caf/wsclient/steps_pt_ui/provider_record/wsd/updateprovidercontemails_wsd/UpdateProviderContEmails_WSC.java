package com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.IupdateProviderContEmails_WSD_PortType.updateProviderContEmails.
 */
public class UpdateProviderContEmails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2485090024039261184L;

	/**
	 * Default constructor
	 */
	public UpdateProviderContEmails_WSC() {
		super(com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.IupdateProviderContEmails_WSD_PortType.class, // port type proxy class
			"updateProviderContEmails", // method to invoke
			new String[] { "updateProviderContEmails", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateProviderContEmails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateProviderContEmails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1064044038721959936L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmails updateProviderContEmails  = new  com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmails() ;

		public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmails getUpdateProviderContEmails() {
			return updateProviderContEmails;
		}

		public void setUpdateProviderContEmails(com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmails updateProviderContEmails) {
			this.updateProviderContEmails = updateProviderContEmails;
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
	public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmailsResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.updateProviderContEmailsResponse)result;
	}
	

		
}