package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.IhandleWithdrawal_WSD_PortType.handleWithdrawal.
 */
public class HandleWithdrawal_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2067186990007544832L;

	/**
	 * Default constructor
	 */
	public HandleWithdrawal_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.IhandleWithdrawal_WSD_PortType.class, // port type proxy class
			"handleWithdrawal", // method to invoke
			new String[] { "handleWithdrawal", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawal.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:handleWithdrawal_WSD.wsdl");
		setMapUrls(new String[] { "classpath:handleWithdrawal_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawalResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2830364042560203776L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawal handleWithdrawal  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawal() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawal getHandleWithdrawal() {
			return handleWithdrawal;
		}

		public void setHandleWithdrawal(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawal handleWithdrawal) {
			this.handleWithdrawal = handleWithdrawal;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawalResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.handleWithdrawalResponse)result;
	}
	

		
}