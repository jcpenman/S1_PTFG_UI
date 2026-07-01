package com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.IdropAllLocks_WSD_PortType.dropAllLocks.
 */
public class DropAllLocks_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1662861823025680384L;

	/**
	 * Default constructor
	 */
	public DropAllLocks_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.IdropAllLocks_WSD_PortType.class, // port type proxy class
			"dropAllLocks", // method to invoke
			new String[] { "dropAllLocks", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocks.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:dropAllLocks_WSD.wsdl");
		setMapUrls(new String[] { "classpath:dropAllLocks_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocksResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3397577254633295872L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocks dropAllLocks  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocks() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocks getDropAllLocks() {
			return dropAllLocks;
		}

		public void setDropAllLocks(com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocks dropAllLocks) {
			this.dropAllLocks = dropAllLocks;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocksResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.dropAllLocksResponse)result;
	}
	

		
}