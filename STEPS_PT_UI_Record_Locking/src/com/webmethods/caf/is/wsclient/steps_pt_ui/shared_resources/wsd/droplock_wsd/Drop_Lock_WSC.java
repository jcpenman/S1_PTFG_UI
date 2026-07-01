package com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.IdropLock_WSD_PortType.dropLock.
 */
public class Drop_Lock_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8773400382809545728L;

	/**
	 * Default constructor
	 */
	public Drop_Lock_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.IdropLock_WSD_PortType.class, // port type proxy class
			"dropLock", // method to invoke
			new String[] { "dropLock", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLock.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:dropLock_WSD.wsdl");
		setMapUrls(new String[] { "classpath:dropLock_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLockResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2311204534689932288L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLock dropLock  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLock() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLock getDropLock() {
			return dropLock;
		}

		public void setDropLock(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLock dropLock) {
			this.dropLock = dropLock;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLockResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.dropLockResponse)result;
	}
	

		
}