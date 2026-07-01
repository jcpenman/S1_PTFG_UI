package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'StepsPTCustomInbox' task.
 */
public class StepsPTCustomInbox extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 4552711959707968512L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "2E7C1069-4614-C6EC-E370-E188479D639F";

	/**
	 * Default constructor
	 */
	public StepsPTCustomInbox() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 6532607326797772800L;
		
		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData = null;

		public static final String[] INPUTS = new String[] {"taskData", };

		public static final String[] OUTPUTS = new String[] {"taskData", };

		public TaskData() {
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