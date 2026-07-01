package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.IsetLearnerDetails_WSD_PortType.setLearnerDetails.
 */
@ManagedBean(name = "SetLearnerDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SetLearnerDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6816394131751178240L;

	/**
	 * Default constructor
	 */
	public SetLearnerDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.IsetLearnerDetails_WSD_PortType.class, // port type proxy class
			"setLearnerDetails", // method to invoke
			new String[] { "setLearnerDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setLearnerDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setLearnerDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8639401795383060480L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetails setLearnerDetails  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetails() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetails getSetLearnerDetails() {
			return setLearnerDetails;
		}

		public void setSetLearnerDetails(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetails setLearnerDetails) {
			this.setLearnerDetails = setLearnerDetails;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.setLearnerDetailsResponse)result;
	}
	

		
}