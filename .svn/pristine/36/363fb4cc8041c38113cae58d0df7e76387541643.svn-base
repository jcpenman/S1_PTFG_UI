package com.webmethods.caf.provideradhocqainboxresults;


/**
 * Task Search bean for 'ProviderAdHocQA' task.
 */
public class ProviderAdHocQASearchProvider2 extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 2932326866725376000L;
	private static final String TASK_TYPE_ID = "83759B10-7C1A-EB12-3D6E-2FA1BF1CBE97";

	public ProviderAdHocQASearchProvider2() {
		super(TASK_TYPE_ID); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
		getSearchQuery().getTaskTypeID().setValue(TASK_TYPE_ID);
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.ProviderAdHocQA.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.ProviderAdHocQA.TaskData)getValue(PROPERTY_TASKDATA);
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
		private static final long serialVersionUID = 8160990286393135104L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm providerID = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm name = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskStatus = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm userID = null;
		
		public CustomInboxSearchQuery() {
			super();
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getProviderID()  {
			if (providerID == null) {
				providerID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return providerID;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getName()  {
			if (name == null) {
				name = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return name;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getTaskStatus()  {
			if (taskStatus == null) {
				taskStatus = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return taskStatus;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getUserID()  {
			if (userID == null) {
				userID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return userID;
		}

	}				

}
