package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.IupdateEDM_WSD_PortType.updateEDM.
 */
@ManagedBean(name = "UpdateEDM")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateEDM_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1186490748677149696L;

	/**
	 * Default constructor
	 */
	public UpdateEDM_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.IupdateEDM_WSD_PortType.class, // port type proxy class
			"updateEDM", // method to invoke
			new String[] { "updateEDM", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDM.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateEDM_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateEDM_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDMResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 366253030272625664L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDM updateEDM  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDM() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDM getUpdateEDM() {
			return updateEDM;
		}

		public void setUpdateEDM(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDM updateEDM) {
			this.updateEDM = updateEDM;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDMResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.updateedm_wsd.updateEDMResponse)result;
	}
	

		
}