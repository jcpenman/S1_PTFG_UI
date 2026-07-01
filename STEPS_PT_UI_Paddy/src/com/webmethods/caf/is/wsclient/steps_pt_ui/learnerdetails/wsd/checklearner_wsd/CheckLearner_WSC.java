package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.IcheckLearner_WSD_PortType.checkLearner.
 */
public class CheckLearner_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3502205613267914752L;

	/**
	 * Default constructor
	 */
	public CheckLearner_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.IcheckLearner_WSD_PortType.class, // port type proxy class
			"checkLearner", // method to invoke
			new String[] { "checkLearner", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearner.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:checkLearner_WSD.wsdl");
		setMapUrls(new String[] { "classpath:checkLearner_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearnerResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6532021229493243904L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearner checkLearner  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearner() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearner getCheckLearner() {
			return checkLearner;
		}

		public void setCheckLearner(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearner checkLearner) {
			this.checkLearner = checkLearner;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearnerResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.checkLearnerResponse)result;
	}
	

		
}