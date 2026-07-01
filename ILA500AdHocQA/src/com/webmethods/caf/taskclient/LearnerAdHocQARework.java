package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'LearnerAdHocQARework' task.
 */
public class LearnerAdHocQARework extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 295949244648035328L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "9BB07479-AD29-5070-5137-8A38BB1BA292";

	/**
	 * Default constructor
	 */
	public LearnerAdHocQARework() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 8255195541346024448L;
		
		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails learnerData = null;

		private java.lang.String qaType;

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData = null;

		public static final String[] INPUTS = new String[] {"learnerData", "qaType", "taskData", };

		public static final String[] OUTPUTS = new String[] {"learnerData", "qaType", "taskData", };

		public TaskData() {
		}

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails getLearnerData()  {
			if (learnerData == null) {
				learnerData = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails();
			}
			return learnerData;
		}

		public void setLearnerData(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails learnerData)  {
			this.learnerData = learnerData;
		}

		public java.lang.String getQaType()  {
			
			return qaType;
		}

		public void setQaType(java.lang.String qaType)  {
			this.qaType = qaType;
		}

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData getTaskData()  {
			if (taskData == null) {
				taskData = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData();
			}
			return taskData;
		}

		public void setTaskData(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData)  {
			this.taskData = taskData;
		}
		
	}
	
	/**
	 * Return current task data object
	 * @return current task data
	 */
	public TaskData getTaskData() {
		return (TaskData)getValue(PROPERTY_KEY_TASKDATA);
	}

	/**
	 * Creates new task data object
	 * @return newly created task data object
	 */	
	protected ITaskData newTaskData() throws ContentProviderException {
		return new TaskData();
	}

}