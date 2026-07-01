package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.IgetLearnerApplication_WSD_PortType.getLearnerApplication.
 */
@ManagedBean(name = "GetLearnerApplication")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetLearnerApp_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8484901800909091840L;

	/**
	 * Default constructor
	 */
	public GetLearnerApp_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.IgetLearnerApplication_WSD_PortType.class, // port type proxy class
			"getLearnerApplication", // method to invoke
			new String[] { "getLearnerApplication", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplication.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLearnerApplication_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLearnerApplication_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplicationResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8428074548485603328L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplication getLearnerApplication  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplication() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplication getGetLearnerApplication() {
			return getLearnerApplication;
		}

		public void setGetLearnerApplication(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplication getLearnerApplication) {
			this.getLearnerApplication = getLearnerApplication;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplicationResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.getLearnerApplicationResponse)result;
	}
	

		
}