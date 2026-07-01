package com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.ISimpleLearnerSearchQuery_WSD_PortType.SimpleLearnerSearchQuery.
 */
public class SimpleLearnerSearchQuery_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4210427728837445632L;

	/**
	 * Default constructor
	 */
	public SimpleLearnerSearchQuery_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.ISimpleLearnerSearchQuery_WSD_PortType.class, // port type proxy class
			"SimpleLearnerSearchQuery", // method to invoke
			new String[] { "simpleLearnerSearchQuery", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:SimpleLearnerSearchQuery_WSD.wsdl");
		setMapUrls(new String[] { "classpath:SimpleLearnerSearchQuery_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQueryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8013463571761757184L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery simpleLearnerSearchQuery  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery getSimpleLearnerSearchQuery() {
			return simpleLearnerSearchQuery;
		}

		public void setSimpleLearnerSearchQuery(com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery simpleLearnerSearchQuery) {
			this.simpleLearnerSearchQuery = simpleLearnerSearchQuery;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQueryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQueryResponse)result;
	}
	

		
}