package com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.ITaskLearnerSearchQuery_WSD_PortType.TaskLearnerSearchQuery.
 */
public class TaskLearnerSearchQuery_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7415669076434764800L;

	/**
	 * Default constructor
	 */
	public TaskLearnerSearchQuery_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.ITaskLearnerSearchQuery_WSD_PortType.class, // port type proxy class
			"TaskLearnerSearchQuery", // method to invoke
			new String[] { "taskLearnerSearchQuery", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:TaskLearnerSearchQuery_WSD.wsdl");
		setMapUrls(new String[] { "classpath:TaskLearnerSearchQuery_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQueryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 531439746857146368L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery taskLearnerSearchQuery  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery getTaskLearnerSearchQuery() {
			return taskLearnerSearchQuery;
		}

		public void setTaskLearnerSearchQuery(com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery taskLearnerSearchQuery) {
			this.taskLearnerSearchQuery = taskLearnerSearchQuery;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQueryResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQueryResponse)result;
	}
	

		
}