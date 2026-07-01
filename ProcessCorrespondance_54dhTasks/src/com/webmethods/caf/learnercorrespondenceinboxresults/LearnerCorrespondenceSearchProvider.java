package com.webmethods.caf.learnercorrespondenceinboxresults;


/**
 * Task Search bean for 'Learner Correspondence' task.
 */
public class LearnerCorrespondenceSearchProvider extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 4974761311866888192L;
	private static final String TASK_TYPE_ID = "B81457B4-ACD8-E027-F8FB-D537B24463E9";

	public LearnerCorrespondenceSearchProvider() {
		super(TASK_TYPE_ID); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
		getSearchQuery().getTaskTypeID().setValue(TASK_TYPE_ID);
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.LearnerCorrespondence.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.LearnerCorrespondence.TaskData)getValue(PROPERTY_TASKDATA);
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
		private static final long serialVersionUID = 3962528490050895872L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskStatus = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskType = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm name = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm postcode = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm dob = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm ilRefNum = null;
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

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getPostcode()  {
			if (postcode == null) {
				postcode = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return postcode;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getDob()  {
			if (dob == null) {
				dob = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return dob;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getIlRefNum()  {
			if (ilRefNum == null) {
				ilRefNum = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return ilRefNum;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getReferenceID()  {
			if (referenceID == null) {
				referenceID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return referenceID;
		}

	}				

}
