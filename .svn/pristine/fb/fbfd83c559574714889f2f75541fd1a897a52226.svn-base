package com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.IgetLearnerDetails_WSD_PortType.getLearnerDetails.
 */
@ManagedBean(name = "GetLearnerDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetLearnerDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8782233882022177792L;

	/**
	 * Default constructor
	 */
	public GetLearnerDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.IgetLearnerDetails_WSD_PortType.class, // port type proxy class
			"getLearnerDetails", // method to invoke
			new String[] { "getLearnerDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLearnerDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLearnerDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1187171793931831296L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetails getLearnerDetails  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetails() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetails getGetLearnerDetails() {
			return getLearnerDetails;
		}

		public void setGetLearnerDetails(com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetails getLearnerDetails) {
			this.getLearnerDetails = getLearnerDetails;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.getLearnerDetailsResponse)result;
	}
	

		
}