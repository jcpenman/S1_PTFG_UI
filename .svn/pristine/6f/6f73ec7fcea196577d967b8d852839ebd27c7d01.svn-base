package com.webmethods.caf.learneradhocqainboxresults;


/**
 * Task Search bean for 'LearnerAdHocQA' task.
 */
public class LearnerAdHocQASearchProvider2 extends com.webmethods.caf.faces.data.task.impl.TaskInboxSearchContentProvider {

	private static final long serialVersionUID = 1476709554415325184L;
	private static final String TASK_TYPE_ID = "2B4B2010-0F91-C3D1-A0EC-FDD6410A2848";

	public LearnerAdHocQASearchProvider2() {
		super(TASK_TYPE_ID); // task type id to search
		m_searchQuery = new CustomInboxSearchQuery(); 
		getSearchQuery().getTaskTypeID().setValue(TASK_TYPE_ID);
	}

	/**
	 * Typed ITaskData getter
	 * @return current task data
	 */
	public com.webmethods.caf.taskclient.LearnerAdHocQA.TaskData getTaskData() {
		return (com.webmethods.caf.taskclient.LearnerAdHocQA.TaskData)getValue(PROPERTY_TASKDATA);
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
		private static final long serialVersionUID = 2281050284442528768L;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm ilarefnum = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm name = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm userID = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm taskStatus = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm dob = null;
		private com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm postcode = null;
		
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

	}				

}
