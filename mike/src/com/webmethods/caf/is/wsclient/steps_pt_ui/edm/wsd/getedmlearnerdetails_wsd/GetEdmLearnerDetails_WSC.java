package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.IgetEDMLearnerDetails_WSD_PortType.getEdmLearnerDetails.
 */
@ManagedBean(name = "GetEdmLearnerDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetEdmLearnerDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1128109552745745408L;

	/**
	 * Default constructor
	 */
	public GetEdmLearnerDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.IgetEDMLearnerDetails_WSD_PortType.class, // port type proxy class
			"getEdmLearnerDetails", // method to invoke
			new String[] { "getEdmLearnerDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getEDMLearnerDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getEDMLearnerDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4180577641691213824L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetails getEdmLearnerDetails  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetails() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetails getGetEdmLearnerDetails() {
			return getEdmLearnerDetails;
		}

		public void setGetEdmLearnerDetails(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetails getEdmLearnerDetails) {
			this.getEdmLearnerDetails = getEdmLearnerDetails;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getedmlearnerdetails_wsd.getEdmLearnerDetailsResponse)result;
	}
	

		
}