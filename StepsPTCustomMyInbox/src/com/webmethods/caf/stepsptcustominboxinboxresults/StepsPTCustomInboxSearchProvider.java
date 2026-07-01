package com.webmethods.caf.stepsptcustominboxinboxresults;


/**
 * Task Search bean for 'StepsPTCustomInbox' task.
 */
public class StepsPTCustomInboxSearchProvider extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 245612508408915968L;
	private static final String TASK_TYPE_ID = "2E7C1069-4614-C6EC-E370-E188479D639F";

	public StepsPTCustomInboxSearchProvider() {
		super(); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.StepsPTCustomInbox.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.StepsPTCustomInbox.TaskData)getValue(PROPERTY_TASKDATA);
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
		private static final long serialVersionUID = 5513317340426183680L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm referenceID = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm name = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm dob = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm postcode = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskStatus = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskType = null;
		
		public CustomInboxSearchQuery() {
			super();
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getReferenceID()  {
			if (referenceID == null) {
				referenceID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return referenceID;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getName()  {
			if (name == null) {
				name = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return name;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getDob()  {
			if (dob == null) {
				dob = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return dob;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getPostcode()  {
			if (postcode == null) {
				postcode = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return postcode;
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

	}				

}
