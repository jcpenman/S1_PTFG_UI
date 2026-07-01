package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.IgetPickListProviderDetails_WSD_PortType.getPickListProviderDetails.
 */
@ManagedBean(name = "GetPickListProviderDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetPickListProviderDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3443497361650896896L;

	/**
	 * Default constructor
	 */
	public GetPickListProviderDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.IgetPickListProviderDetails_WSD_PortType.class, // port type proxy class
			"getPickListProviderDetails", // method to invoke
			new String[] { "getPickListProviderDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getPickListProviderDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getPickListProviderDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6841976665895414784L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetails getPickListProviderDetails  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetails() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetails getGetPickListProviderDetails() {
			return getPickListProviderDetails;
		}

		public void setGetPickListProviderDetails(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetails getPickListProviderDetails) {
			this.getPickListProviderDetails = getPickListProviderDetails;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getpicklistproviderdetails_wsd.getPickListProviderDetailsResponse)result;
	}
	

		
}