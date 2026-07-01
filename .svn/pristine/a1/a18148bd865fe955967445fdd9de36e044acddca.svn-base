package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'Learner Application' task.
 */
public class LearnerApplication extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 4428256363794721792L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "41980F48-93E7-8E9B-AF58-3781AC402679";

	private static final String[][] COMPLETETASK_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.completeTask}", null},
	};

	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.taskStatus}", "Pend"},
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.unacceptTask}", null},
		{"#{LearnerApplicationViewDefaultviewView.cancelView}", null},
	};

	/**
	 * Default constructor
	 */
	public LearnerApplication() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 6730696228448362496L;
		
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