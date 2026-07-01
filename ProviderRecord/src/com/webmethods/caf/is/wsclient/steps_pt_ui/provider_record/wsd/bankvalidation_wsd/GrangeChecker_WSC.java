package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.IbankValidation_WSD_PortType.grangeChecker.
 */
public class GrangeChecker_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5894840687727299584L;

	/**
	 * Default constructor
	 */
	public GrangeChecker_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.IbankValidation_WSD_PortType.class, // port type proxy class
			"grangeChecker", // method to invoke
			new String[] { "grangeChecker", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeChecker.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:bankValidation_WSD.wsdl");
		setMapUrls(new String[] { "classpath:bankValidation_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeCheckerResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7880124612975496192L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeChecker grangeChecker  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeChecker() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeChecker getGrangeChecker() {
			return grangeChecker;
		}

		public void setGrangeChecker(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeChecker grangeChecker) {
			this.grangeChecker = grangeChecker;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeCheckerResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.grangeCheckerResponse)result;
	}
	

		
}