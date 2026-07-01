/**
 * 
 */
package com.webmethods.caf.learnercorrespondenceqaview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class LearnerCorrespondenceQAViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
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
			String url = getLearnerCorrespondenceQAView().getFinishUrl();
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
			if( !getLearnerCorrespondenceQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getLearnerCorrespondenceQA().completeTask(); 
		
			// then redirect to finish url
			String url = getLearnerCorrespondenceQAView().getFinishUrl(); 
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
			if( !getLearnerCorrespondenceQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getLearnerCorrespondenceQA().applyChanges();
			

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
			TaskContentProvider tp = getLearnerCorrespondenceQA();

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
	private com.webmethods.caf.learnercorrespondenceqaview.LearnerCorrespondenceQAView learnerCorrespondenceQAView = null;
	private com.webmethods.caf.taskclient.LearnerCorrespondenceQA learnerCorrespondenceQA = null;
	private static final String[][] LEARNERCORRESPONDENCEQA_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQA.taskID}", "#{LearnerCorrespondenceQAView.taskID}"},
		{"#{LearnerCorrespondenceQA.autoAccept}", "false"},
		{"#{LearnerCorrespondenceQA.adhocRouting}", "true"},
	};
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.qaApproved}", "true"},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] FAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.taskStatus}", "In QA (rework)"},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.qaApproved}", "false"},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.qaID}", ""},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.taskStatus}", "Pend"},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.unacceptTask}", null},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock.authCredentials.requiresAuth}", "true"},
		{"#{requestLock.parameters.requestLockInput.reference_id_in}", "#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQAView.learnerID}"},
		{"#{requestLock.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLock.parameters.requestLockInput.reference_id_type_in}", "#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQAView.referenceIDType}"},
		{"#{requestLock.endpointAddress}", "#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQAView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLock.autoRefresh}", "true"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQAView.editMode}", "true"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQAView.editMode}", "false"},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.qaID}", ""},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.taskData.taskData.taskStatus}", "In QA"},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.learnerCorrespondenceQA.unacceptTask}", null},
		{"#{LearnerCorrespondenceQAViewDefaultviewView.cancelView}", null},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		    this.getLearnerCorrespondenceQAView().setShowDebug(false);
		    
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.learnercorrespondenceqaview.LearnerCorrespondenceQAView getLearnerCorrespondenceQAView()  {
		if (learnerCorrespondenceQAView == null) {
		    learnerCorrespondenceQAView = (com.webmethods.caf.learnercorrespondenceqaview.LearnerCorrespondenceQAView)resolveExpression("#{LearnerCorrespondenceQAView}");
		}
		return learnerCorrespondenceQAView;
	}

	public com.webmethods.caf.taskclient.LearnerCorrespondenceQA getLearnerCorrespondenceQA()  {
		if (learnerCorrespondenceQA == null) {
		    learnerCorrespondenceQA = (com.webmethods.caf.taskclient.LearnerCorrespondenceQA)resolveExpression("#{LearnerCorrespondenceQA}");
		}
	
	    resolveDataBinding(LEARNERCORRESPONDENCEQA_PROPERTY_BINDINGS, learnerCorrespondenceQA, "learnerCorrespondenceQA", false, false);
		return learnerCorrespondenceQA;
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

	public String releaseToOthers() {
	    resolveDataBinding(RELEASETOOTHERS_PROPERTY_BINDINGS, this, "releaseToOthers.this", true, false);
		return OUTCOME_OK;
	}

	private void setPreferencesToTaskValues(){
		try{	    
			String learner_ID = getLearnerCorrespondenceQA().getTaskData().getCorrespondence().getIlRefNum();
			getLearnerCorrespondenceQAView().setLearnerID(learner_ID);
		}catch(Exception e){
			error(e);
			log(e);		
		}
	}
	
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getLearnerCorrespondenceQA().refresh();
		//call private method to map task data to preferences
		this.setPreferencesToTaskValues();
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