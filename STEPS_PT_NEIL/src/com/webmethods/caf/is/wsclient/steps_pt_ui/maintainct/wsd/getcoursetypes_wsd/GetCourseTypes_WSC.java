package com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.IgetCourseTypes_WSD_PortType.getCourseTypes.
 */
public class GetCourseTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7205288534898137088L;

	/**
	 * Default constructor
	 */
	public GetCourseTypes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.IgetCourseTypes_WSD_PortType.class, // port type proxy class
			"getCourseTypes", // method to invoke
			new String[] { "getCourseTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6179043451584196608L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypes getCourseTypes  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypes() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypes getGetCourseTypes() {
			return getCourseTypes;
		}

		public void setGetCourseTypes(com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypes getCourseTypes) {
			this.getCourseTypes = getCourseTypes;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.getCourseTypesResponse)result;
	}
	

		
}