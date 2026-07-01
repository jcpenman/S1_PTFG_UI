/**
 * 
 */
package com.webmethods.caf.learnerapplicationqaview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class LearnerApplicationQAViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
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
			String url = getLearnerApplicationQAView().getFinishUrl();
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
			if( !getLearnerApplicationQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getLearnerApplicationQA().completeTask(); 
		
			// then redirect to finish url
			String url = getLearnerApplicationQAView().getFinishUrl(); 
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
			if( !getLearnerApplicationQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getLearnerApplicationQA().applyChanges();
			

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
			TaskContentProvider tp = getLearnerApplicationQA();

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
	private com.webmethods.caf.learnerapplicationqaview.LearnerApplicationQAView learnerApplicationQAView = null;
	private com.webmethods.caf.taskclient.LearnerApplicationQA learnerApplicationQA = null;
	private static final String[][] LEARNERAPPLICATIONQA_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQA.taskID}", "#{LearnerApplicationQAView.taskID}"},
		{"#{LearnerApplicationQA.autoAccept}", "false"},
		{"#{LearnerApplicationQA.adhocRouting}", "true"},
	};
	private static final String[][] FAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.taskStatus}", "In QA (rework)"},
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.qaApproved}", "false"},
		{"#{LearnerApplicationQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.qaApproved}", "true"},
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerApplicationQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.qaID}", ""},
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.taskStatus}", "Pend"},
		{"#{LearnerApplicationQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.unacceptTask}", null},
		{"#{LearnerApplicationQAViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] LEARNERAPPLICATIONQAVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{learnerApplicationQAView.learner_ID}", "#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.application.application.sectionA.ilarefnum}"},
		{"#{learnerApplicationQAView.learnerApplicationID}", "#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.meta.appID}"},
	};
	private static final String[][] REQUESTLOCKMB_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockMB.authCredentials.requiresAuth}", "true"},
		{"#{requestLockMB.autoRefresh}", "true"},
		{"#{requestLockMB.parameters.requestLockInput.reference_id_in}", "#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQAView.learner_ID}"},
		{"#{requestLockMB.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockMB.endpointAddress}", "#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQAView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLockMB.parameters.requestLockInput.reference_id_type_in}", "#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQAView.referenceIDType}"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQAView.editMode}", "true"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQAView.editMode}", "false"},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.qaID}", ""},
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.taskData.taskData.taskStatus}", "In QA"},
		{"#{LearnerApplicationQAViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationQAViewDefaultviewView.learnerApplicationQA.unacceptTask}", null},
		{"#{LearnerApplicationQAViewDefaultviewView.cancelView}", null},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    
		    this.getLearnerApplicationQAView().setShowDebug(false);
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.learnerapplicationqaview.LearnerApplicationQAView getLearnerApplicationQAView()  {
		if (learnerApplicationQAView == null) {
		    learnerApplicationQAView = (com.webmethods.caf.learnerapplicationqaview.LearnerApplicationQAView)resolveExpression("#{LearnerApplicationQAView}");
		}
		return learnerApplicationQAView;
	}

	public com.webmethods.caf.taskclient.LearnerApplicationQA getLearnerApplicationQA()  {
		if (learnerApplicationQA == null) {
		    learnerApplicationQA = (com.webmethods.caf.taskclient.LearnerApplicationQA)resolveExpression("#{LearnerApplicationQA}");
		}
	
	    resolveDataBinding(LEARNERAPPLICATIONQA_PROPERTY_BINDINGS, learnerApplicationQA, "learnerApplicationQA", false, false);
		return learnerApplicationQA;
	}

	public String fail() {
	    resolveDataBinding(FAIL_PROPERTY_BINDINGS, this, "fail.this", true, false);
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

	public String releaseToOthers() {
	    resolveDataBinding(RELEASETOOTHERS_PROPERTY_BINDINGS, this, "releaseToOthers.this", true, false);
		return OUTCOME_OK;
	}
	
	protected void beforeInvokeApplication(){
		super.beforeInvokeApplication();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRestoreView()
	 */
	@Override
	protected void beforeRestoreView() {
		super.beforeRestoreView();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRestoreView()
	 */
	@Override
	protected void afterRestoreView() {
		super.afterRestoreView();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeApplyRequestValues()
	 */
	@Override
	protected void beforeApplyRequestValues() {
		super.beforeApplyRequestValues();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterApplyRequestValues()
	 */
	@Override
	protected void afterApplyRequestValues() {
		super.afterApplyRequestValues();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeProcessValidations()
	 */
	@Override
	protected void beforeProcessValidations() {
		super.beforeProcessValidations();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterProcessValidations()
	 */
	@Override
	protected void afterProcessValidations() {
		super.afterProcessValidations();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeUpdateModelValues()
	 */
	@Override
	protected void beforeUpdateModelValues() {
		super.beforeUpdateModelValues();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterUpdateModelValues()
	 */
	@Override
	protected void afterUpdateModelValues() {
		super.afterUpdateModelValues();

		//checkTaskLearnerApplicationId();
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterInvokeApplication()
	 */
	@Override
	protected void afterInvokeApplication() {
		super.afterInvokeApplication();

	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getLearnerApplicationQA().refresh();
		//call private method to map task data to preferences
		this.setPreferencesToTaskValues();
	}
	
	/*
	 * Map task data to preference values where necessary
	 */
	private void setPreferencesToTaskValues(){
		try {
		    String learner_ID = getLearnerApplicationQA().getTaskData().getApplication().getApplication().getSectionA().getIlarefnum();
		    String learner_Application_ID = getLearnerApplicationQA().getTaskData().getMeta().getAppID();
		    this.getLearnerApplicationQAView().setLearnerApplicationID(learner_Application_ID);
		    this.getLearnerApplicationQAView().setLearner_ID(learner_ID);
		    } catch (Exception e) {
				log(e);
			}		
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();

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