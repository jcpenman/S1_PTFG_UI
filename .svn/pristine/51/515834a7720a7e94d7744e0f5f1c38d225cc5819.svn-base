/**
 * 
 */
package com.webmethods.caf.learnerapplicationview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class LearnerApplicationViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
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
			String url = getLearnerApplicationView().getFinishUrl();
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
			if( !getLearnerApplication().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}
		
			// do the work
			getLearnerApplication().applyChanges();
			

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
			TaskContentProvider tp = getLearnerApplication();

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
	
	/**
	 * Complete button action handler
	 */
	public String completeTask() {
		try {
			if( !getLearnerApplication().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getLearnerApplication().completeTask(); 
		
			// then redirect to finish url
			String url = getLearnerApplicationView().getFinishUrl(); 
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
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.learnerapplicationview.LearnerApplicationView learnerApplicationView = null;
	private com.webmethods.caf.taskclient.LearnerApplication learnerApplication = null;
	private static final String[][] LEARNERAPPLICATION_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplication.taskID}", "#{LearnerApplicationView.taskID}"},
		{"#{LearnerApplication.autoAccept}", "false"},
		{"#{LearnerApplication.adhocRouting}", "true"},
	};
	private static final String[][] COMPLETEWORKITEM_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerApplicationViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.userID}", ""},
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.taskStatus}", "Pend"},
		{"#{LearnerApplicationViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.unacceptTask}", null},
		{"#{LearnerApplicationViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.userID}", ""},
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.taskData.taskStatus}", "Available"},
		{"#{LearnerApplicationViewDefaultviewView.submitTask}", null},
		{"#{LearnerApplicationViewDefaultviewView.learnerApplication.unacceptTask}", null},
		{"#{LearnerApplicationViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] LEARNERAPPLICATIONVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{learnerApplicationView.learner_Application_ID}", "#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.meta.appID}"},
		{"#{learnerApplicationView.learner_ID}", "#{LearnerApplicationViewDefaultviewView.learnerApplication.taskData.application.application.sectionA.ilarefnum}"},
	};
	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock.authCredentials.requiresAuth}", "true"},
		{"#{requestLock.autoRefresh}", "false"},
		{"#{requestLock.endpointAddress}", "#{LearnerApplicationViewDefaultviewView.learnerApplicationView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLock.parameters.requestLockInput.reference_id_in}", "#{LearnerApplicationViewDefaultviewView.learnerApplicationView.learner_ID}"},
		{"#{requestLock.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLock.parameters.requestLockInput.reference_id_type_in}", "#{LearnerApplicationViewDefaultviewView.learnerApplicationView.referenceIDType}"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplicationView.editMode}", "false"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerApplicationViewDefaultviewView.learnerApplicationView.editMode}", "true"},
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
	
	public com.webmethods.caf.learnerapplicationview.LearnerApplicationView getLearnerApplicationView()  {
		if (learnerApplicationView == null) {
		    learnerApplicationView = (com.webmethods.caf.learnerapplicationview.LearnerApplicationView)resolveExpression("#{LearnerApplicationView}");
		}
		return learnerApplicationView;
	}

	public com.webmethods.caf.taskclient.LearnerApplication getLearnerApplication()  {
		if (learnerApplication == null) {
		    learnerApplication = (com.webmethods.caf.taskclient.LearnerApplication)resolveExpression("#{LearnerApplication}");
		}
	
	    resolveDataBinding(LEARNERAPPLICATION_PROPERTY_BINDINGS, learnerApplication, "learnerApplication", false, false);
		return learnerApplication;
	}

	public String pend() {
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, this, "pend.this", true, false);
		return OUTCOME_OK;
	}

	public String releaseToOthers() {
	    resolveDataBinding(RELEASETOOTHERS_PROPERTY_BINDINGS, this, "releaseToOthers.this", true, false);
		return OUTCOME_OK;
	}

	public String completeWorkItem() {
	    resolveDataBinding(COMPLETEWORKITEM_PROPERTY_BINDINGS, this, "completeWorkItem.this", true, false);
		return OUTCOME_OK;
	}
	
	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getLearnerApplication().refresh();
		//call private method to map task data to preferences
		this.setPreferencesToTaskValues();
	}
	
	/*
	 * Map task data to preference values where necessary
	 */
	private void setPreferencesToTaskValues(){
		try {
		    String learner_ID = getLearnerApplication().getTaskData().getApplication().getApplication().getSectionA().getIlarefnum();
		    String learner_Application_ID = getLearnerApplication().getTaskData().getMeta().getAppID();
		    this.getLearnerApplicationView().setLearner_Application_ID(learner_Application_ID);
		    this.getLearnerApplicationView().setLearner_ID(learner_ID);
		    } catch (Exception e) {
				log(e);
			}		
	}	
	
	public String disableTaskButtons() {
	    resolveDataBinding(DISABLETASKBUTTONS_PROPERTY_BINDINGS, this, "disableTaskButtons.this", true, false);
		return OUTCOME_OK;
	}

	public String enableTaskButtons() {
	    resolveDataBinding(ENABLETASKBUTTONS_PROPERTY_BINDINGS, this, "enableTaskButtons.this", true, false);
		return OUTCOME_OK;
	}
	
	
}