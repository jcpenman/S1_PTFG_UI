package com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.IsendPaymentReports_WSD_PortType.sendPaymentReports.
 */
public class SendPaymentReports_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8439715592138778624L;

	/**
	 * Default constructor
	 */
	public SendPaymentReports_WSC() {
		super(com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.IsendPaymentReports_WSD_PortType.class, // port type proxy class
			"sendPaymentReports", // method to invoke
			new String[] { "sendPaymentReports", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReports.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:sendPaymentReports_WSD.wsdl");
		setMapUrls(new String[] { "classpath:sendPaymentReports_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReportsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7746081533268688896L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReports sendPaymentReports  = new  com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReports() ;

		public com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReports getSendPaymentReports() {
			return sendPaymentReports;
		}

		public void setSendPaymentReports(com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReports sendPaymentReports) {
			this.sendPaymentReports = sendPaymentReports;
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
	public com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReportsResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.sendPaymentReportsResponse)result;
	}
	

		
}