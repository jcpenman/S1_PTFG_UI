package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.Iviewed_WSD_PortType.viewed.
 */
@ManagedBean(name = "Viewed")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Viewed_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4614697687346356224L;

	/**
	 * Default constructor
	 */
	public Viewed_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.Iviewed_WSD_PortType.class, // port type proxy class
			"viewed", // method to invoke
			new String[] { "viewed", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewed.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:viewed_WSD.wsdl");
		setMapUrls(new String[] { "classpath:viewed_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewedResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5904406942362652672L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewed viewed  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewed() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewed getViewed() {
			return viewed;
		}

		public void setViewed(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewed viewed) {
			this.viewed = viewed;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewedResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.viewed_wsd.viewedResponse)result;
	}
	

		
}