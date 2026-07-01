package com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.IgetSummary_WSD_PortType.getSummary.
 */
@ManagedBean(name = "GetSummary")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetSummary_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3560281428722563072L;

	/**
	 * Default constructor
	 */
	public GetSummary_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.IgetSummary_WSD_PortType.class, // port type proxy class
			"getSummary", // method to invoke
			new String[] { "getSummary", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummary.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSummary_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSummary_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummaryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1884707139938589696L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummary getSummary  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummary() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummary getGetSummary() {
			return getSummary;
		}

		public void setGetSummary(com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummary getSummary) {
			this.getSummary = getSummary;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummaryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.getSummaryResponse)result;
	}
	

		
}