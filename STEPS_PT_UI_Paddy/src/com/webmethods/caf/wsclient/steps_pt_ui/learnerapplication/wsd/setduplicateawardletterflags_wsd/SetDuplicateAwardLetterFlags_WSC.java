package com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.IsetDuplicateAwardLetterFlags_WSD_PortType.setDuplicateAwardLetterFlags.
 */
public class SetDuplicateAwardLetterFlags_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2235405367647239168L;

	/**
	 * Default constructor
	 */
	public SetDuplicateAwardLetterFlags_WSC() {
		super(com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.IsetDuplicateAwardLetterFlags_WSD_PortType.class, // port type proxy class
			"setDuplicateAwardLetterFlags", // method to invoke
			new String[] { "setDuplicateAwardLetterFlags", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlags.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setDuplicateAwardLetterFlags_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setDuplicateAwardLetterFlags_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlagsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 451531195863504896L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlags setDuplicateAwardLetterFlags  = new  com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlags() ;

		public com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlags getSetDuplicateAwardLetterFlags() {
			return setDuplicateAwardLetterFlags;
		}

		public void setSetDuplicateAwardLetterFlags(com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlags setDuplicateAwardLetterFlags) {
			this.setDuplicateAwardLetterFlags = setDuplicateAwardLetterFlags;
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
	public com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlagsResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.setDuplicateAwardLetterFlagsResponse)result;
	}
	

		
}