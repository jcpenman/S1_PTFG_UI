package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'Learner Application QA' task.
 */
public class LearnerApplicationQA extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 122985765597353984L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "A8F71658-E953-C566-065B-ED93D2AA172E";

	/**
	 * Default constructor
	 */
	public LearnerApplicationQA() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 285875955466299392L;
		
		private com.webmethods.caf.is.document.StEPS_PartTime_documents_LearnerApplication application = null;

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData meta = null;

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData = null;

		private java.lang.String qaType;

		public static final String[] INPUTS = new String[] {"application", "meta", "taskData", "qaType", };

		public static final String[] OUTPUTS = new String[] {"application", "meta", "taskData", "qaType", };

		public TaskData() {
		}

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_LearnerApplication getApplication()  {
			if (application == null) {
				application = new com.webmethods.caf.is.document.StEPS_PartTime_documents_LearnerApplication();
			}
			return application;
		}

		public void setApplication(com.webmethods.caf.is.document.StEPS_PartTime_documents_LearnerApplication application)  {
			this.application = application;
		}

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData getMeta()  {
			if (meta == null) {
				meta = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData();
			}
			return meta;
		}

		public void setMeta(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData meta)  {
			this.meta = meta;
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