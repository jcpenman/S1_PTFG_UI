package com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.IunattachedFiles_WSD_PortType.unattachedFiles.
 */
public class UnattachedFiles_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8862325166573954048L;

	/**
	 * Default constructor
	 */
	public UnattachedFiles_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.IunattachedFiles_WSD_PortType.class, // port type proxy class
			"unattachedFiles", // method to invoke
			new String[] { "unattachedFiles", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFiles.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:unattachedFiles_WSD.wsdl");
		setMapUrls(new String[] { "classpath:unattachedFiles_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFilesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4129874233019044864L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFiles unattachedFiles  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFiles() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFiles getUnattachedFiles() {
			return unattachedFiles;
		}

		public void setUnattachedFiles(com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFiles unattachedFiles) {
			this.unattachedFiles = unattachedFiles;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFilesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.unattachedFilesResponse)result;
	}
	

		
}