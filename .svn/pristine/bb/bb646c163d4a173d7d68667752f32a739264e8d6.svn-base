/**
 * 
 */
package com.webmethods.caf.learneradhocqareworkview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class LearnerAdHocQAReworkViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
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
			String url = getLearnerAdHocQAReworkView().getFinishUrl();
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
			if( !getLearnerAdHocQARework().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getLearnerAdHocQARework().completeTask(); 
		
			// then redirect to finish url
			String url = getLearnerAdHocQAReworkView().getFinishUrl(); 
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
			if( !getLearnerAdHocQARework().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getLearnerAdHocQARework().applyChanges();
			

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
			TaskContentProvider tp = getLearnerAdHocQARework();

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
	private com.webmethods.caf.learneradhocqareworkview.LearnerAdHocQAReworkView learnerAdHocQAReworkView = null;
	private com.webmethods.caf.taskclient.LearnerAdHocQARework learnerAdHocQARework = null;
	private static final String[][] LEARNERADHOCQAREWORK_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQARework.taskID}", "#{LearnerAdHocQAReworkView.taskID}"},
		{"#{LearnerAdHocQARework.autoAccept}", "true"},
		{"#{LearnerAdHocQARework.adhocRouting}", "true"},
	};
	private static final String[][] COMPLETEWORKITEM_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQARework.taskData.taskData.taskStatus}", "Complete"},
		{"#{LearnerAdHocQAReworkViewDefaultviewView.submitTask}", null},
		{"#{LearnerAdHocQAReworkViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQARework.taskData.taskData.taskStatus}", "Pend"},
		{"#{LearnerAdHocQAReworkViewDefaultviewView.submitTask}", null},
		{"#{LearnerAdHocQAReworkViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] REQUESTLOCKLAHQAR_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockLAHQAR.authCredentials.requiresAuth}", "true"},
		{"#{requestLockLAHQAR.autoRefresh}", "true"},
		{"#{requestLockLAHQAR.endpointAddress}", "#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQAReworkView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLockLAHQAR.parameters.requestLockInput.reference_id_in}", "#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQAReworkView.learnerID}"},
		{"#{requestLockLAHQAR.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockLAHQAR.parameters.requestLockInput.reference_id_type_in}", "#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQAReworkView.referenceIDType}"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQAReworkView.editMode}", "false"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerAdHocQAReworkViewDefaultviewView.learnerAdHocQAReworkView.editMode}", "true"},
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
	
	public com.webmethods.caf.learneradhocqareworkview.LearnerAdHocQAReworkView getLearnerAdHocQAReworkView()  {
		if (learnerAdHocQAReworkView == null) {
		    learnerAdHocQAReworkView = (com.webmethods.caf.learneradhocqareworkview.LearnerAdHocQAReworkView)resolveExpression("#{LearnerAdHocQAReworkView}");
		}
		return learnerAdHocQAReworkView;
	}

	public com.webmethods.caf.taskclient.LearnerAdHocQARework getLearnerAdHocQARework()  {
		if (learnerAdHocQARework == null) {
		    learnerAdHocQARework = (com.webmethods.caf.taskclient.LearnerAdHocQARework)resolveExpression("#{LearnerAdHocQARework}");
		}
	
	    resolveDataBinding(LEARNERADHOCQAREWORK_PROPERTY_BINDINGS, learnerAdHocQARework, "learnerAdHocQARework", false, false);
		return learnerAdHocQARework;
	}
	
	private void setPreferencesToTaskValues(){
		try{	    
			String learner_ID = this.getLearnerAdHocQARework().getTaskData().getLearnerData().getIlarefnum();
			getLearnerAdHocQAReworkView().setLearnerID(learner_ID);
		}catch(Exception e){
			error(e);
			log(e);		
		}
	}
	
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getLearnerAdHocQARework().refresh();
		//call private method to map task data to preferences
		this.setPreferencesToTaskValues();
	}
	


	public String completeWorkItem() {
	    resolveDataBinding(COMPLETEWORKITEM_PROPERTY_BINDINGS, this, "completeWorkItem.this", true, false);
		return OUTCOME_OK;
	}

	public String pend() {
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, this, "pend.this", true, false);
		return OUTCOME_OK;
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