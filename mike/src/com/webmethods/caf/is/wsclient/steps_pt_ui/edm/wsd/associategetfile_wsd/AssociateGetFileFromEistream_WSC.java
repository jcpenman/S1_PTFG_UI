package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.IassociateGetFile_WSD_PortType.associateGetFileFromEistream.
 */
@ManagedBean(name = "AssociateGetFileFromEistream")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AssociateGetFileFromEistream_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7474673995559483392L;

	/**
	 * Default constructor
	 */
	public AssociateGetFileFromEistream_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.IassociateGetFile_WSD_PortType.class, // port type proxy class
			"associateGetFileFromEistream", // method to invoke
			new String[] { "downloadFileInput", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:associateGetFile_WSD.wsdl");
		setMapUrls(new String[] { "classpath:associateGetFile_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6463790528313322496L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileInput downloadFileInput  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileInput() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileInput getDownloadFileInput() {
			return downloadFileInput;
		}

		public void setDownloadFileInput(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileInput downloadFileInput) {
			this.downloadFileInput = downloadFileInput;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.associategetfile_wsd.downloadFileOutput)result;
	}
	

		
}