package com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.IgetCurrentSession_WSD_PortType.getCurrentSession.
 */
@ManagedBean(name = "GetCurrentSession")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCurrentSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6868606610360453120L;

	/**
	 * Default constructor
	 */
	public GetCurrentSession_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.IgetCurrentSession_WSD_PortType.class, // port type proxy class
			"getCurrentSession", // method to invoke
			new String[] { "getCurrentSession", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCurrentSession_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCurrentSession_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5541593113125696512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSession getCurrentSession  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSession() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSession getGetCurrentSession() {
			return getCurrentSession;
		}

		public void setGetCurrentSession(com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSession getCurrentSession) {
			this.getCurrentSession = getCurrentSession;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSessionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.edm.wsd.getcurrentsession_wsd.getCurrentSessionResponse)result;
	}
	

		
}