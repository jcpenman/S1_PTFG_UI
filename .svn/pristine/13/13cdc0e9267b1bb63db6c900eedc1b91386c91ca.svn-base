package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.IgetDocType_WSD_PortType.getDocType.
 */
@ManagedBean(name = "GetDocType")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetDocType_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8390813019481529344L;

	/**
	 * Default constructor
	 */
	public GetDocType_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.IgetDocType_WSD_PortType.class, // port type proxy class
			"getDocType", // method to invoke
			new String[] { "getDocType", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocType.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDocType_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDocType_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocTypeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7598568273232292864L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocType getDocType  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocType() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocType getGetDocType() {
			return getDocType;
		}

		public void setGetDocType(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocType getDocType) {
			this.getDocType = getDocType;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocTypeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getdoctype_wsd.getDocTypeResponse)result;
	}
	

		
}