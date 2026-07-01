package com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.IgetCourseLevels_WSD_PortType.getCourseLevels.
 */
public class GetCourseLevels_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8885423122156661760L;

	/**
	 * Default constructor
	 */
	public GetCourseLevels_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.IgetCourseLevels_WSD_PortType.class, // port type proxy class
			"getCourseLevels", // method to invoke
			new String[] { "getCourseLevels", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevels.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseLevels_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseLevels_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevelsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8302440428945704960L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevels getCourseLevels  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevels() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevels getGetCourseLevels() {
			return getCourseLevels;
		}

		public void setGetCourseLevels(com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevels getCourseLevels) {
			this.getCourseLevels = getCourseLevels;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevelsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.getCourseLevelsResponse)result;
	}
	

		
}