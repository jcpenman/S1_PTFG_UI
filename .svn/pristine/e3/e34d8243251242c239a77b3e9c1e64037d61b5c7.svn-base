package com.webmethods.caf.taskclient;


import com.webmethods.caf.faces.data.task.ITaskData;
import com.webmethods.caf.faces.data.ContentProviderException;

/**
 * Task Client bean for 'LearnerAdHocQA' task.
 */
public class LearnerAdHocQA extends com.webmethods.caf.faces.data.task.impl.TaskContentProvider {

	private static final long serialVersionUID = 3643617739131018240L;
	
	/**
	 * Globally unique task type id
	 */
	private static final String TASK_TYPE_ID = "2B4B2010-0F91-C3D1-A0EC-FDD6410A2848";

	/**
	 * Default constructor
	 */
	public LearnerAdHocQA() {
		super();
		setTaskTypeID(TASK_TYPE_ID);
	}
	
	/**
	 * Task Data Object
	 */
	public static class TaskData extends com.webmethods.caf.faces.data.task.impl.TaskData {

		private static final long serialVersionUID = 1238575415686564864L;
		
		private java.lang.String qaType;

		public static String[][] FIELD_NAMES = new String[][] {
		};

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_TaskData taskData = null;

		private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails learnerData = null;

		public static final String[] INPUTS = new String[] {"qaType", "taskData", "learnerData", };

		public static final String[] OUTPUTS = new String[] {"qaType", "taskData", "learnerData", };

		public TaskData() {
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

		public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails getLearnerData()  {
			if (learnerData == null) {
				learnerData = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails();
			}
			return learnerData;
		}

		public void setLearnerData(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PersonalDetails learnerData)  {
			this.learnerData = learnerData;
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