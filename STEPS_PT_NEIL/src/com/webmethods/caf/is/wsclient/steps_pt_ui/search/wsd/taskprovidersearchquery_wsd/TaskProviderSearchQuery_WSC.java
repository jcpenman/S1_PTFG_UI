package com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.ITaskProviderSearchQuery_WSD_PortType.TaskProviderSearchQuery.
 */
public class TaskProviderSearchQuery_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2173518822882143232L;

	/**
	 * Default constructor
	 */
	public TaskProviderSearchQuery_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.ITaskProviderSearchQuery_WSD_PortType.class, // port type proxy class
			"TaskProviderSearchQuery", // method to invoke
			new String[] { "taskProviderSearchQuery", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:TaskProviderSearchQuery_WSD.wsdl");
		setMapUrls(new String[] { "classpath:TaskProviderSearchQuery_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQueryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3263843226832862208L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery taskProviderSearchQuery  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery getTaskProviderSearchQuery() {
			return taskProviderSearchQuery;
		}

		public void setTaskProviderSearchQuery(com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery taskProviderSearchQuery) {
			this.taskProviderSearchQuery = taskProviderSearchQuery;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQueryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQueryResponse)result;
	}
	

		
}