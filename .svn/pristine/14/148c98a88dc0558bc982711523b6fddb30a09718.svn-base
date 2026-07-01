/**
 * 
 */
package com.webmethods.caf.provideradhocqaview;

/**
 * @author Neil
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;

import java.util.ArrayList;
import java.util.List;

public class ProviderAdHocQAViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	
	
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
			String url = getProviderAdHocQAView().getFinishUrl();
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
			if( !getProviderAdHocQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}

			// do the work
			getProviderAdHocQA().completeTask(); 
		
			// then redirect to finish url
			String url = getProviderAdHocQAView().getFinishUrl(); 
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
			if( !getProviderAdHocQA().isUpdateable() ){
				String errMsg = (String)getActivePreferencesBean().getPortletResourcesProvider().getValue("error.not.accepted");
				error(errMsg);
				return OUTCOME_ERROR; 
			}


			
		
			// do the work
			getProviderAdHocQA().applyChanges();
			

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
			TaskContentProvider tp = getProviderAdHocQA();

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
	private com.webmethods.caf.provideradhocqaview.ProviderAdHocQAView providerAdHocQAView = null;
	private com.webmethods.caf.taskclient.ProviderAdHocQA providerAdHocQA = null;
	private static final String[][] PROVIDERADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQA.taskID}", "#{ProviderAdHocQAView.taskID}"},
		{"#{ProviderAdHocQA.autoAccept}", "true"},
		{"#{ProviderAdHocQA.adhocRouting}", "true"},
	};
	private static final String[][] PEND_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.qaID}", ""},
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.taskStatus}", "Pend"},
		{"#{ProviderAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.unacceptTask}", null},
		{"#{ProviderAdHocQAViewDefaultviewView.cancelView}", null},
	};
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.qaApproved}", "true"},
		{"#{ProviderAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderAdHocQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] FAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.taskStatus}", "Complete"},
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.qaApproved}", "false"},
		{"#{ProviderAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderAdHocQAViewDefaultviewView.completeTask}", null},
	};
	private static final String[][] REQUESTLOCKPAHQA_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockPAHQA.authCredentials.requiresAuth}", "true"},
		{"#{requestLockPAHQA.autoRefresh}", "true"},
		{"#{requestLockPAHQA.endpointAddress}", "#{ProviderAdHocQAViewDefaultviewView.providerAdHocQAView.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLockPAHQA.parameters.requestLockInput.reference_id_in}", "#{ProviderAdHocQAViewDefaultviewView.providerAdHocQAView.providerID}"},
		{"#{requestLockPAHQA.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockPAHQA.parameters.requestLockInput.reference_id_type_in}", "#{ProviderAdHocQAViewDefaultviewView.providerAdHocQAView.referenceTypeID}"},
	};
	private static final String[][] ENABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQAView.editMode}", "true"},
	};
	private static final String[][] DISABLETASKBUTTONS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQAView.editMode}", "false"},
	};
	private static final String[][] RELEASETOOTHERS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.qaID}", ""},
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.taskData.taskData.taskStatus}", "In QA"},
		{"#{ProviderAdHocQAViewDefaultviewView.submitTask}", null},
		{"#{ProviderAdHocQAViewDefaultviewView.providerAdHocQA.unacceptTask}", null},
		{"#{ProviderAdHocQAViewDefaultviewView.cancelView}", null},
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
	

	public com.webmethods.caf.provideradhocqaview.ProviderAdHocQAView getProviderAdHocQAView()  {
		if (providerAdHocQAView == null) {
		    providerAdHocQAView = (com.webmethods.caf.provideradhocqaview.ProviderAdHocQAView)resolveExpression("#{ProviderAdHocQAView}");
		}
		return providerAdHocQAView;
	}

	public com.webmethods.caf.taskclient.ProviderAdHocQA getProviderAdHocQA()  {
		if (providerAdHocQA == null) {
		    providerAdHocQA = (com.webmethods.caf.taskclient.ProviderAdHocQA)resolveExpression("#{ProviderAdHocQA}");
		}
	
	    resolveDataBinding(PROVIDERADHOCQA_PROPERTY_BINDINGS, providerAdHocQA, "providerAdHocQA", false, false);
		return providerAdHocQA;
	}
	
	private void setPreferencesToTaskValues(){
		try{	    
		    String provider_ID = this.getProviderAdHocQA().getTaskData().getProviderData().getProviderID();
		    this.getProviderAdHocQAView().setProviderID(provider_ID);
		}catch(Exception e){
			log(e);
		}
	}
	
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		getProviderAdHocQA().refresh();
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