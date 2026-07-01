package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.IgetLearnerDetailsReg_WSD_PortType.getLearnerDetails.
 */
public class GetLnrDetsReg_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7666619052281616384L;

	/**
	 * Default constructor
	 */
	public GetLnrDetsReg_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.IgetLearnerDetailsReg_WSD_PortType.class, // port type proxy class
			"getLearnerDetails", // method to invoke
			new String[] { "getLearnerDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLearnerDetailsReg_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLearnerDetailsReg_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2225255175266985984L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetails getLearnerDetails  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetails() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetails getGetLearnerDetails() {
			return getLearnerDetails;
		}

		public void setGetLearnerDetails(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetails getLearnerDetails) {
			this.getLearnerDetails = getLearnerDetails;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.getLearnerDetailsResponse)result;
	}
	

		
}