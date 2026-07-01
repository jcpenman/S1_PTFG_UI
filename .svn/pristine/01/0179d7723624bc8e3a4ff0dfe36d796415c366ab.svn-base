/**
 * 
 */
package com.webmethods.caf.learneradhocqaview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class LearnerAdHocQAViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.faces.data.task.TaskDisplayProvider taskDisplayProvider = null;
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProvider.taskID}", "#{activePreferencesBean.taskID}"},
	};

	public com.webmethods.caf.faces.data.task.TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
		    taskDisplayProvider = (com.webmethods.caf.faces.data.task.TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}");
		}
	    resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "taskDisplayProvider", false, false);
		return taskDisplayProvider;
	}

	/**
	 * Cancel button action handler
	 */
	public String cancelView() {
		try {
			// just redirect to return (finish) url
			String url = getLearnerAdHocQAView().getFinishUrl();
			if (url != null && url.length() > 0) {
				getFacesContext().getExternalContext().redirect(url);
			}
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}
	}
	
	/**
	 * Complete button action handler
	 */
	public String completeTask() {
		try {
			if( !getLearnerAdHocQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getLearnerAdHocQA().completeTask(); 
		
			// then redirect to finish url
			String url = getLearnerAdHocQAView().getFinishUrl(); 
			if (url != null && url.length() > 0) {
				getFacesContext().getExternalContext().redirect(url);
			}

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}
	}	

	

	/**
	 * Submit button action handler
	 */
	public String submitTask() {
		try {
			if( !getLearnerAdHocQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getLearnerAdHocQA().applyChanges();
			

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}
	}

	private PrincipalModelList selectedPrincipalList;

	public PrincipalModelList getPrincipalList() {
		return selectedPrincipalList;
	}
	
	public void setPrincipalList(PrincipalModelList value) {
		this.selectedPrincipalList = value;
	}
	
	/**
	 * Action Event Handler for the control with id='dialogPrincipalAssignTo'
	 */
	public String assignToPrincipals() {
		try {

			// get the current assigned principals for this task
			TaskContentProvider tp = getLearnerAdHocQA();

			List<String> currentPrincipalList = new ArrayList<String>();
			String[] currentPrincipalIDs = tp.getTaskInfo().getAssignedToList();
			if (currentPrincipalIDs != null && currentPrincipalIDs.length > 0) {
				for (int ix = 0; ix < currentPrincipalIDs.length; ix++) {
					String principalID = currentPrincipalIDs[ix];
					currentPrincipalList.add( principalID );
				}
			}
			
			// get the selected principals from the picker
			if (selectedPrincipalList != null && selectedPrincipalList.size() > 0) {
				// loop and add the selected principals to the existing list
				for (int ix = 0; ix < selectedPrincipalList.size(); ix++) {
					PrincipalModel principalModel = (PrincipalModel) selectedPrincipalList.get(ix);
					String principalID = principalModel.getPrincipalID(); 
					if( !currentPrincipalList.contains( principalID)) {
						currentPrincipalList.add( principalID );
					}
				}
			}
				
			currentPrincipalIDs = currentPrincipalList.toArray( currentPrincipalIDs);
			tp.getTaskInfo().setAssignedToList(currentPrincipalIDs);
			tp.applyChangesNoAccept();
				
			// then redirect to finish url
			//String url = getRonTask36TaskView().getFinishUrl(); 
			//if (url != null && url.length() > 0) {
			//	getFacesContext().getExternalContext().redirect(url);
			//}				
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR;
		}		
		return OUTCOME_OK;
	}
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.learneradhocqaview.LearnerAdHocQAView learnerAdHocQAView = null;
	private com.webmethods.caf.taskclient.LearnerAdHocQA learnerAdHocQA = null;
	private static final String[][] LEARNERADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQA.taskID}", "#{LearnerAdHocQAView.taskID}"},
		{"#{LearnerAdHocQA.autoAccept}", "true"},
		{"#{LearnerAdHocQA.adhocRouting}", "true"},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.qaID}", ""},
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.taskStatus}", "Pend"},
		{"#{LearnerAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.unacceptTask}", null},
		{"#{LearnerAdHocQAViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.qaApproved}", "true"},
		{"#{LearnerAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerAdHocQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] FAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.qaApproved}", "false"},
		{"#{LearnerAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerAdHocQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] REQUESTLOCKLAHQA_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockLAHQA.authCredentials.requiresAuth}", "true"},
		{"#{requestLockLAHQA.autoRefresh}", "true"},
		{"#{requestLockLAHQA.endpointAddress}", "#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQAView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLockLAHQA.parameters.requestLockInput.reference_id_in}", "#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQAView.learnerID}"},
		{"#{requestLockLAHQA.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockLAHQA.parameters.requestLockInput.reference_id_type_in}", "#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQAView.referenceIDType}"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQAView.editMode}", "true"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQAView.editMode}", "false"},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.qaID}", ""},
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.taskData.taskData.taskStatus}", "In QA"},
		{"#{LearnerAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerAdHocQAViewDefaultviewView.learnerAdHocQA.unacceptTask}", null},
		{"#{LearnerAdHocQAViewDefaultviewView.cancelView}", null},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}
	


	public com.webmethods.caf.learneradhocqaview.LearnerAdHocQAView getLearnerAdHocQAView()  {
		if (learnerAdHocQAView == null) {
		    learnerAdHocQAView = (com.webmethods.caf.learneradhocqaview.LearnerAdHocQAView)resolveExpression("#{LearnerAdHocQAView}");
		}
		return learnerAdHocQAView;
	}

	public com.webmethods.caf.taskclient.LearnerAdHocQA getLearnerAdHocQA()  {
		if (learnerAdHocQA == null) {
		    learnerAdHocQA = (com.webmethods.caf.taskclient.LearnerAdHocQA)resolveExpression("#{LearnerAdHocQA}");
		}
	
	    resolveDataBinding(LEARNERADHOCQA_PROPERTY_BINDINGS, learnerAdHocQA, "learnerAdHocQA", false, false);
		return learnerAdHocQA;
	}
	
	private void setPreferencesToTaskValues(){
		try{	    
			String learner_ID = getLearnerAdHocQA().getTaskData().getLearnerData().getIlarefnum();
			getLearnerAdHocQAView().setLearnerID(learner_ID);
		}catch(Exception e){
			error(e);
			log(e);		
		}
	}
	
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getLearnerAdHocQA().refresh();
		//call private method to map task data to preferences
		this.setPreferencesToTaskValues();
	}
	

	public String releaseToOthers() {
	    resolveDataBinding(RELEASETOOTHERS_PROPERTY_BINDINGS, this, "releaseToOthers.this", true, false);
		return OUTCOME_OK;
	}

	public String pend() {
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, this, "pend.this", true, false);
		return OUTCOME_OK;
	}

	public String pass() {
	    resolveDataBinding(PASS_PROPERTY_BINDINGS, this, "pass.this", true, false);
		return OUTCOME_OK;
	}

	public String fail() {
	    resolveDataBinding(FAIL_PROPERTY_BINDINGS, this, "fail.this", true, false);
		return OUTCOME_OK;
	}

	public String enableTaskButtons() {
	    resolveDataBinding(ENABLETASKBUTTONS_PROPERTY_BINDINGS, this, "enableTaskButtons.this", true, false);
		return OUTCOME_OK;
	}

	public String disableTaskButtons() {
	    resolveDataBinding(DISABLETASKBUTTONS_PROPERTY_BINDINGS, this, "disableTaskButtons.this", true, false);
		return OUTCOME_OK;
	}
	
}