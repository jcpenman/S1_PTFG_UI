package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.IgetNextPaymentDate_WSD_PortType.getNextPaymentDate.
 */
public class GetNextPaymentDate_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3403353120019001344L;

	/**
	 * Default constructor
	 */
	public GetNextPaymentDate_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.IgetNextPaymentDate_WSD_PortType.class, // port type proxy class
			"getNextPaymentDate", // method to invoke
			new String[] { "getNextPaymentDate", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDate.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getNextPaymentDate_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getNextPaymentDate_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDateResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4112900216626404352L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDate getNextPaymentDate  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDate() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDate getGetNextPaymentDate() {
			return getNextPaymentDate;
		}

		public void setGetNextPaymentDate(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDate getNextPaymentDate) {
			this.getNextPaymentDate = getNextPaymentDate;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDateResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.getNextPaymentDateResponse)result;
	}
	

		
}