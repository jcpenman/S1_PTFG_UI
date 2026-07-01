package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'Provider Correspondence QA' task.
 */
public class ProviderCorrespondenceQA extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 6134988070746577920L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "0ACD325B-E1ED-A864-FA67-E87BFFD60BF0";

	/**
	 * Default constructor
	 */
	public ProviderCorrespondenceQA() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 956603069327138816L;
		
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