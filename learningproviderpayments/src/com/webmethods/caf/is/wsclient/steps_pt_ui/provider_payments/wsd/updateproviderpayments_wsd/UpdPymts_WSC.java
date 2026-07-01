package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.IupdateProviderPayments_WSD_PortType.updateProviderPayments.
 */
public class UpdPymts_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2736532279208315904L;

	/**
	 * Default constructor
	 */
	public UpdPymts_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.IupdateProviderPayments_WSD_PortType.class, // port type proxy class
			"updateProviderPayments", // method to invoke
			new String[] { "updateProviderPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateProviderPayments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateProviderPayments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 9216173985459393536L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPayments updateProviderPayments  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPayments() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPayments getUpdateProviderPayments() {
			return updateProviderPayments;
		}

		public void setUpdateProviderPayments(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPayments updateProviderPayments) {
			this.updateProviderPayments = updateProviderPayments;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.updateProviderPaymentsResponse)result;
	}
	

		
}