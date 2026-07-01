package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.IgetGeneratedReference_WSD_PortType.getGeneratedReference.
 */
public class GetGeneratedRef_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1135796272003209216L;

	/**
	 * Default constructor
	 */
	public GetGeneratedRef_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.IgetGeneratedReference_WSD_PortType.class, // port type proxy class
			"getGeneratedReference", // method to invoke
			new String[] { "getGeneratedReference", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReference.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getGeneratedReference_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getGeneratedReference_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReferenceResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7049317627129875456L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReference getGeneratedReference  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReference() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReference getGetGeneratedReference() {
			return getGeneratedReference;
		}

		public void setGetGeneratedReference(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReference getGeneratedReference) {
			this.getGeneratedReference = getGeneratedReference;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReferenceResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.getGeneratedReferenceResponse)result;
	}
	

		
}