/**
 * 
 */
package com.webmethods.caf.providercorrespondenceview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class ProviderCorrespondenceViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {
	
	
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
			String url = getProviderCorrespondenceView().getFinishUrl();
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
			if( !getProviderCorrespondence().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getProviderCorrespondence().completeTask(); 
		
			// then redirect to finish url
			String url = getProviderCorrespondenceView().getFinishUrl(); 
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
			if( !getProviderCorrespondence().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getProviderCorrespondence().applyChanges();
			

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
			TaskContentProvider tp = getProviderCorrespondence();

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
	private com.webmethods.caf.providercorrespondenceview.ProviderCorrespondenceView providerCorrespondenceView = null;
	private com.webmethods.caf.taskclient.ProviderCorrespondence providerCorrespondence = null;
	private static final String[][] PROVIDERCORRESPONDENCE_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondence.taskID}", "#{ProviderCorrespondenceView.taskID}"},
		{"#{ProviderCorrespondence.autoAccept}", "false"},
		{"#{ProviderCorrespondence.adhocRouting}", "true"},
	};
	private static final String[][] COMPLETEWORKITEM_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.taskStatus}", "Complete"},
		{"#{ProviderCorrespondenceViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.userID}", ""},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.taskStatus}", "Available"},
		{"#{ProviderCorrespondenceViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.unacceptTask}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.userID}", ""},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.taskStatus}", "Pend"},
		{"#{ProviderCorrespondenceViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.unacceptTask}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] REQUESTLOCKPC_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockPC.authCredentials.requiresAuth}", "true"},
		{"#{requestLockPC.autoRefresh}", "true"},
		{"#{requestLockPC.endpointAddress}", "#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondenceView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLockPC.parameters.requestLockInput.reference_id_in}", "#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondenceView.providerID}"},
		{"#{requestLockPC.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockPC.parameters.requestLockInput.reference_id_type_in}", "#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondenceView.referenceTypeID}"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondenceView.editMode}", "true"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondenceView.editMode}", "false"},
	};
	private static final String[][] ASSIGNTOFINANCEROLEBEAN_PROPERTY_BINDINGS = new String[][] {
		{"#{assignToFinanceRoleBean.autoRefresh}", "false"},
		{"#{assignToFinanceRoleBean.parameters.assignToFinanceRole.taskID}", "#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskID}"},
		{"#{assignToFinanceRoleBean.endpointAddress}", "#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondenceView.integrationServerURL}#{environment[\"wsclient-assigntofinancerole\"]}"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.AssignToFinanceRolePC_WSC assignToFinanceRolePC = null;
	private static final String[][] ROUTETOFINANCE_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.userID}", ""},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskInfo.customTaskID}", ""},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.taskStatus}", "Available"},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.routeToFinance}", "true"},
		{"#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskData.taskData.qaID}", ""},
		{"#{ProviderCorrespondenceViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.assignToFinanceRolePC.refresh}", null},
		{"#{ProviderCorrespondenceViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] ASSIGNTOFINANCEROLEPC_PROPERTY_BINDINGS = new String[][] {
		{"#{assignToFinanceRolePC.authCredentials.requiresAuth}", "true"},
		{"#{assignToFinanceRolePC.autoRefresh}", "false"},
		{"#{assignToFinanceRolePC.parameters.assignToFinanceRole.taskID}", "#{ProviderCorrespondenceViewDefaultviewView.providerCorrespondence.taskID}"},
		{"#{assignToFinanceRolePC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}ws/STEPS_PT_UI.Tasks.WSD:assignToFinanceRole_WSD"},
		{"#{assignToFinanceRolePC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{assignToFinanceRolePC.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    
		    
		    this.getProviderCorrespondenceView().setShowDebug(false);
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.providercorrespondenceview.ProviderCorrespondenceView getProviderCorrespondenceView()  {
		if (providerCorrespondenceView == null) {
		    providerCorrespondenceView = (com.webmethods.caf.providercorrespondenceview.ProviderCorrespondenceView)resolveExpression("#{ProviderCorrespondenceView}");
		}
		return providerCorrespondenceView;
	}

	public com.webmethods.caf.taskclient.ProviderCorrespondence getProviderCorrespondence()  {
		if (providerCorrespondence == null) {
		    providerCorrespondence = (com.webmethods.caf.taskclient.ProviderCorrespondence)resolveExpression("#{ProviderCorrespondence}");
		}
	
	    resolveDataBinding(PROVIDERCORRESPONDENCE_PROPERTY_BINDINGS, providerCorrespondence, "providerCorrespondence", false, false);
		return providerCorrespondence;
	}

	public String pend() {
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, this, "pend.this", true, false);
		return OUTCOME_OK;
	}

	public String completeWorkItem() {
	    resolveDataBinding(COMPLETEWORKITEM_PROPERTY_BINDINGS, this, "completeWorkItem.this", true, false);
		return OUTCOME_OK;
	}

	public String releaseToOthers() {
	    resolveDataBinding(RELEASETOOTHERS_PROPERTY_BINDINGS, this, "releaseToOthers.this", true, false);
		return OUTCOME_OK;
	}

	public String routeToFinance() {
	    resolveDataBinding(ROUTETOFINANCE_PROPERTY_BINDINGS, this, "routeToFinance.this", true, false);
		return OUTCOME_OK;
	}

	private void setPreferencesToTaskValues(){
		try{	    
		    String providerID = getProviderCorrespondence().getTaskData().getCorrespondence().getLpID();
		    getProviderCorrespondenceView().setProviderID(providerID);
		}catch(Exception e){
			log(e);
		}
	}


	
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getProviderCorrespondence().refresh();	
		//call private method to map task data to preferences
		this.setPreferencesToTaskValues();
	}

	public String disableTaskButtons() {
	    resolveDataBinding(DISABLETASKBUTTONS_PROPERTY_BINDINGS, this, "disableTaskButtons.this", true, false);
		return OUTCOME_OK;
	}

	public String enableTaskButtons() {
	    resolveDataBinding(ENABLETASKBUTTONS_PROPERTY_BINDINGS, this, "enableTaskButtons.this", true, false);
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.AssignToFinanceRolePC_WSC getAssignToFinanceRolePC()  {
		if (assignToFinanceRolePC == null) {
		    assignToFinanceRolePC = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.AssignToFinanceRolePC_WSC)resolveExpression("#{AssignToFinanceRolePC}");
		}
	
	    resolveDataBinding(ASSIGNTOFINANCEROLEPC_PROPERTY_BINDINGS, assignToFinanceRolePC, "assignToFinanceRolePC", false, false);
		return assignToFinanceRolePC;
	}
	
}