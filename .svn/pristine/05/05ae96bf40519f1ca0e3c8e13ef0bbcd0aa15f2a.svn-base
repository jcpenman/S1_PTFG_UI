package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'Learner Correspondence' task.
 */
public class LearnerCorrespondence extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 2428116161157755904L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "B81457B4-ACD8-E027-F8FB-D537B24463E9";

	/**
	 * Default constructor
	 */
	public LearnerCorrespondence() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 7867475281219632128L;
		
		private com.webmethods.caf.is.document.StEPS_PartTime_documents_Correspondence correspondence = null;

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData = null;

		private java.lang.String qaType;

		public static final String[] INPUTS = new String[] {"correspondence", "taskData", "qaType", };

		public static final String[] OUTPUTS = new String[] {"correspondence", "taskData", "qaType", };

		public TaskData() {
		}

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_Correspondence getCorrespondence()  {
			if (correspondence == null) {
				correspondence = new com.webmethods.caf.is.document.StEPS_PartTime_documents_Correspondence();
			}
			return correspondence;
		}

		public void setCorrespondence(com.webmethods.caf.is.document.StEPS_PartTime_documents_Correspondence correspondence)  {
			this.correspondence = correspondence;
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

		public java.lang.String getQaType()  {
			
			return qaType;
		}

		public void setQaType(java.lang.String qaType)  {
			this.qaType = qaType;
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