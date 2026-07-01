package com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.IsetCourseLevel_WSD_PortType.setCourseLevel.
 */
public class SetCourseLevel_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8548727924181057536L;

	/**
	 * Default constructor
	 */
	public SetCourseLevel_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.IsetCourseLevel_WSD_PortType.class, // port type proxy class
			"setCourseLevel", // method to invoke
			new String[] { "setCourseLevel", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevel.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setCourseLevel_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setCourseLevel_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevelResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3788385149337446400L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevel setCourseLevel  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevel() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevel getSetCourseLevel() {
			return setCourseLevel;
		}

		public void setSetCourseLevel(com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevel setCourseLevel) {
			this.setCourseLevel = setCourseLevel;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevelResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.setCourseLevelResponse)result;
	}
	

		
}