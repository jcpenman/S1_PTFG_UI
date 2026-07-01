package com.webmethods.caf.providercorrespondenceqainboxresults;


/**
 * Task Search bean for 'Provider Correspondence QA' task.
 */
public class ProviderCorrespondenceQASearchProvider extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 4304577326441458688L;
	private static final String TASK_TYPE_ID = "0ACD325B-E1ED-A864-FA67-E87BFFD60BF0";

	public ProviderCorrespondenceQASearchProvider() {
		super(TASK_TYPE_ID); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
		getSearchQuery().getTaskTypeID().setValue(TASK_TYPE_ID);
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.ProviderCorrespondenceQA.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.ProviderCorrespondenceQA.TaskData)getValue(PROPERTY_TASKDATA);
	}

	/**
	 * Typed custom search query
	 */
	public CustomInboxSearchQuery getSearchQuery() {  
		return (CustomInboxSearchQuery)m_searchQuery;
	}

	/**
	 * Custom inbox search query that can be extended
	 **/
	public class CustomInboxSearchQuery extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider.InboxSearchQuery {
		private static final long serialVersionUID = 7669835964822419456L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskStatus = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskType = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm name = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm lpID = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm referenceID = null;
		
		public CustomInboxSearchQuery() {
			super();
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getTaskStatus()  {
			if (taskStatus == null) {
				taskStatus = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return taskStatus;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getTaskType()  {
			if (taskType == null) {
				taskType = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return taskType;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getName()  {
			if (name == null) {
				name = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return name;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getLpID()  {
			if (lpID == null) {
				lpID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return lpID;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getReferenceID()  {
			if (referenceID == null) {
				referenceID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return referenceID;
		}

	}				

}
