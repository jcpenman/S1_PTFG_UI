package com.webmethods.caf.learneradhocqareworkinboxresults;


/**
 * Task Search bean for 'LearnerAdHocQARework' task.
 */
public class LearnerAdHocQAReworkSearchProvider2 extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 3162870577193070592L;
	private static final String TASK_TYPE_ID = "9BB07479-AD29-5070-5137-8A38BB1BA292";

	public LearnerAdHocQAReworkSearchProvider2() {
		super(TASK_TYPE_ID); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
		getSearchQuery().getTaskTypeID().setValue(TASK_TYPE_ID);
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.LearnerAdHocQARework.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.LearnerAdHocQARework.TaskData)getValue(PROPERTY_TASKDATA);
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
		private static final long serialVersionUID = 533951327186697216L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm ilarefnum = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm name = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm dob = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm postcode = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm userID = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskStatus = null;
		
		public CustomInboxSearchQuery() {
			super();
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getIlarefnum()  {
			if (ilarefnum == null) {
				ilarefnum = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return ilarefnum;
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

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getUserID()  {
			if (userID == null) {
				userID = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return userID;
		}

		public com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm getTaskStatus()  {
			if (taskStatus == null) {
				taskStatus = new com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm();
			}
			return taskStatus;
		}

	}				

}
