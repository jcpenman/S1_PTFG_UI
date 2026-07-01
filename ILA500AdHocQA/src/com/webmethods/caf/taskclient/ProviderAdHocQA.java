package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'ProviderAdHocQA' task.
 */
public class ProviderAdHocQA extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 7067212648786727936L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "83759B10-7C1A-EB12-3D6E-2FA1BF1CBE97";

	/**
	 * Default constructor
	 */
	public ProviderAdHocQA() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 8723873433407712256L;
		
		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_ProviderDetails providerData = null;

		private java.lang.String qaType;

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData = null;

		public static final String[] INPUTS = new String[] {"providerData", "qaType", "taskData", };

		public static final String[] OUTPUTS = new String[] {"providerData", "qaType", "taskData", };

		public TaskData() {
		}

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_ProviderDetails getProviderData()  {
			if (providerData == null) {
				providerData = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_ProviderDetails();
			}
			return providerData;
		}

		public void setProviderData(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_ProviderDetails providerData)  {
			this.providerData = providerData;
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