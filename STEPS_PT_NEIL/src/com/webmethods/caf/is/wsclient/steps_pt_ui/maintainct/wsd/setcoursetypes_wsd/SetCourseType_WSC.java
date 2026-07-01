package com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.IsetCourseTypes_WSD_PortType.setCourseType.
 */
public class SetCourseType_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5477778773373246464L;

	/**
	 * Default constructor
	 */
	public SetCourseType_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.IsetCourseTypes_WSD_PortType.class, // port type proxy class
			"setCourseType", // method to invoke
			new String[] { "setCourseType", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setCourseTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setCourseTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5932314813051868160L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseType setCourseType  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseType() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseType getSetCourseType() {
			return setCourseType;
		}

		public void setSetCourseType(com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseType setCourseType) {
			this.setCourseType = setCourseType;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseTypeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.setCourseTypeResponse)result;
	}
	

		
}