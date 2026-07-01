package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.IedmImages_WSD_PortType.getEdmImagesFS.
 */
@ManagedBean(name = "GetEdmImages")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetEdmImages_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 661442866357969920L;

	/**
	 * Default constructor
	 */
	public GetEdmImages_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.IedmImages_WSD_PortType.class, // port type proxy class
			"getEdmImagesFS", // method to invoke
			new String[] { "getEdmImagesFS", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFS.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:edmImages_WSD.wsdl");
		setMapUrls(new String[] { "classpath:edmImages_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFSResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8578836450112856064L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFS getEdmImagesFS  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFS() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFS getGetEdmImagesFS() {
			return getEdmImagesFS;
		}

		public void setGetEdmImagesFS(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFS getEdmImagesFS) {
			this.getEdmImagesFS = getEdmImagesFS;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFSResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.edmimages_wsd.getEdmImagesFSResponse)result;
	}
	

		
}