package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.IinsertPickList_WSD_PortType.insertPickList.
 */
@ManagedBean(name = "InsertPickList")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertPickList_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6018468003822562304L;

	/**
	 * Default constructor
	 */
	public InsertPickList_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.IinsertPickList_WSD_PortType.class, // port type proxy class
			"insertPickList", // method to invoke
			new String[] { "insertPickList", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickList.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertPickList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertPickList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickListResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6379923472556776448L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickList insertPickList  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickList() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickList getInsertPickList() {
			return insertPickList;
		}

		public void setInsertPickList(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickList insertPickList) {
			this.insertPickList = insertPickList;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickListResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.insertpicklist_wsd.insertPickListResponse)result;
	}
	

		
}