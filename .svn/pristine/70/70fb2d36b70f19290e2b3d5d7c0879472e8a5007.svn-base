package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.IinsertEDM_WSD_PortType.insertEDM.
 */
@ManagedBean(name = "InsertEDM")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertEDM_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8276550821207308288L;

	/**
	 * Default constructor
	 */
	public InsertEDM_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.IinsertEDM_WSD_PortType.class, // port type proxy class
			"insertEDM", // method to invoke
			new String[] { "insertEDM", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDM.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertEDM_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertEDM_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDMResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2287294378347442176L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDM insertEDM  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDM() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDM getInsertEDM() {
			return insertEDM;
		}

		public void setInsertEDM(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDM insertEDM) {
			this.insertEDM = insertEDM;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDMResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertedm_wsd.insertEDMResponse)result;
	}
	

		
}