package com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.IsetHandleWithdrawal_WSD_PortType.setHandleWithdrawal.
 */
public class SetHandleWithdrawal_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5188087254911821824L;

	/**
	 * Default constructor
	 */
	public SetHandleWithdrawal_WSC() {
		super(com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.IsetHandleWithdrawal_WSD_PortType.class, // port type proxy class
			"setHandleWithdrawal", // method to invoke
			new String[] { "setHandleWithdrawal", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawal.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setHandleWithdrawal_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setHandleWithdrawal_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawalResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8261164896760590336L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawal setHandleWithdrawal  = new  com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawal() ;

		public com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawal getSetHandleWithdrawal() {
			return setHandleWithdrawal;
		}

		public void setSetHandleWithdrawal(com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawal setHandleWithdrawal) {
			this.setHandleWithdrawal = setHandleWithdrawal;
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
	public com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawalResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.setHandleWithdrawalResponse)result;
	}
	

		
}