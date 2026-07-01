package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.IgetProviderPayments_WSD_PortType.getProviderPayments.
 */
public class GetPayments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7393178320923121664L;

	/**
	 * Default constructor
	 */
	public GetPayments_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.IgetProviderPayments_WSD_PortType.class, // port type proxy class
			"getProviderPayments", // method to invoke
			new String[] { "getProviderPayments", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPayments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getProviderPayments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getProviderPayments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPaymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2758771898929732608L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPayments getProviderPayments  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPayments() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPayments getGetProviderPayments() {
			return getProviderPayments;
		}

		public void setGetProviderPayments(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPayments getProviderPayments) {
			this.getProviderPayments = getProviderPayments;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPaymentsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPaymentsResponse)result;
	}
	

		
}