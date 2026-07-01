/**
 * 
 */
package com.webmethods.caf.providercorrespondenceqaview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class ProviderCorrespondenceQAViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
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
			String url = getProviderCorrespondenceQAView().getFinishUrl();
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
			if( !getProviderCorrespondenceQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getProviderCorrespondenceQA().completeTask(); 
		
			// then redirect to finish url
			String url = getProviderCorrespondenceQAView().getFinishUrl(); 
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
			if( !getProviderCorrespondenceQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getProviderCorrespondenceQA().applyChanges();
			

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
			TaskContentProvider tp = getProviderCorrespondenceQA();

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
	private com.webmethods.caf.providercorrespondenceqaview.ProviderCorrespondenceQAView providerCorrespondenceQAView = null;
	private com.webmethods.caf.taskclient.ProviderCorrespondenceQA providerCorrespondenceQA = null;
	private static final String[][] PROVIDERCORRESPONDENCEQA_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQA.taskID}", "#{ProviderCorrespondenceQAView.taskID}"},
		{"#{ProviderCorrespondenceQA.autoAccept}", "false"},
		{"#{ProviderCorrespondenceQA.adhocRouting}", "true"},
	};
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.qaApproved}", "true"},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] FAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.qaApproved}", "false"},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.taskStatus}", "In QA (rework)"},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.qaID}", ""},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.taskStatus}", "Pend"},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.unacceptTask}", null},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] REQUESTLOCKPCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockPCQA.authCredentials.requiresAuth}", "true"},
		{"#{requestLockPCQA.autoRefresh}", "true"},
		{"#{requestLockPCQA.endpointAddress}", "#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQAView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLockPCQA.parameters.requestLockInput.reference_id_in}", "#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQAView.providerID}"},
		{"#{requestLockPCQA.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockPCQA.parameters.requestLockInput.reference_id_type_in}", "#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQAView.referenceIDType}"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQAView.editMode}", "true"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQAView.editMode}", "false"},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.qaID}", ""},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.taskData.taskData.taskStatus}", "In QA"},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.providerCorrespondenceQA.unacceptTask}", null},
		{"#{ProviderCorrespondenceQAViewDefaultviewView.cancelView}", null},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		    this.getProviderCorrespondenceQAView().setShowDebug(false);
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.providercorrespondenceqaview.ProviderCorrespondenceQAView getProviderCorrespondenceQAView()  {
		if (providerCorrespondenceQAView == null) {
		    providerCorrespondenceQAView = (com.webmethods.caf.providercorrespondenceqaview.ProviderCorrespondenceQAView)resolveExpression("#{ProviderCorrespondenceQAView}");
		}
		return providerCorrespondenceQAView;
	}

	public com.webmethods.caf.taskclient.ProviderCorrespondenceQA getProviderCorrespondenceQA()  {
		if (providerCorrespondenceQA == null) {
		    providerCorrespondenceQA = (com.webmethods.caf.taskclient.ProviderCorrespondenceQA)resolveExpression("#{ProviderCorrespondenceQA}");
		}
	
	    resolveDataBinding(PROVIDERCORRESPONDENCEQA_PROPERTY_BINDINGS, providerCorrespondenceQA, "providerCorrespondenceQA", false, false);
		return providerCorrespondenceQA;
	}

	public String pass() {
	    resolveDataBinding(PASS_PROPERTY_BINDINGS, this, "pass.this", true, false);
		return OUTCOME_OK;
	}

	public String fail() {
	    resolveDataBinding(FAIL_PROPERTY_BINDINGS, this, "fail.this", true, false);
		return OUTCOME_OK;
	}

	public String pend() {
	    resolveDataBinding(PEND_PROPERTY_BINDINGS, this, "pend.this", true, false);
		return OUTCOME_OK;
	}

	public String releaseToOthers() {
	    resolveDataBinding(RELEASETOOTHERS_PROPERTY_BINDINGS, this, "releaseToOthers.this", true, false);
		return OUTCOME_OK;
	}

	private void setPreferencesToTaskValues(){
		try{	    
		    String providerID = getProviderCorrespondenceQA().getTaskData().getCorrespondence().getLpID();
		    getProviderCorrespondenceQAView().setProviderID(providerID);
		}catch(Exception e){
			log(e);
		}
	}

	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getProviderCorrespondenceQA().refresh();	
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