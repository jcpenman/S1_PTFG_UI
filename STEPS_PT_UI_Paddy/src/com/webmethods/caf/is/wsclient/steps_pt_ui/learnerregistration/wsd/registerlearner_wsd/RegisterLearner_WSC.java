package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.IRegisterLearner_WSD_PortType.RegisterLearner.
 */
@ManagedBean(name = "RegisterLearner")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class RegisterLearner_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4483376569763313664L;

	/**
	 * Default constructor
	 */
	public RegisterLearner_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.IRegisterLearner_WSD_PortType.class, // port type proxy class
			"RegisterLearner", // method to invoke
			new String[] { "registerLearner", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:RegisterLearner_WSD.wsdl");
		setMapUrls(new String[] { "classpath:RegisterLearner_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearnerResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5722856043708894208L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner registerLearner  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner getRegisterLearner() {
			return registerLearner;
		}

		public void setRegisterLearner(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner registerLearner) {
			this.registerLearner = registerLearner;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearnerResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearnerResponse)result;
	}
	

		
}