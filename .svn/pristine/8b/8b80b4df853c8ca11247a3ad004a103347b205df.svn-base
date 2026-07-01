/**
 * 
 */
package com.webmethods.caf.requestlock;

/**
 * @author Neil
 *
 */

public class RequestLockDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class. 
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.String referenceID;
	private java.lang.String referenceTypeID;
	private java.lang.String disableButtonsScript;
	private java.lang.String enableButtonsScript;
	
	private com.webmethods.caf.requestlock.RequestLock requestLock = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.requestlock_wsd.ReqLock_WSC reqLock = null;
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] REQLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{reqLock.authCredentials.requiresAuth}", "true"},
		{"#{reqLock.autoRefresh}", "false"},
		{"#{reqLock.parameters.requestLockInput.reference_id_in}", "#{RequestLockDefaultviewView.referenceID}"},
		{"#{reqLock.parameters.requestLockInput.reference_id_type_in}", "#{RequestLockDefaultviewView.referenceTypeID}"},
		{"#{reqLock.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{reqLock.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{reqLock.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reqLock.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:requestLock_WSD"},
	};
	
	/******************************************UNUSED*******************************************************************************
	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock.integrationServerURL}", "#{RequestLockDefaultviewView.requestLock.integrationServerURL}"},
	};

	private static final String[][] CREATEDISABLEBUTTONSSCRIPT_PROPERTY_BINDINGS = new String[][] {};
	
	private static final String[][] ONLOADREQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{RequestLockDefaultviewView.requestLock_WSC.parameters.requestLockInput.reference_id_in}", "#{RequestLockDefaultviewView.requestLock.referenceID}"},
		{"#{RequestLockDefaultviewView.requestLock_WSC.parameters.requestLockInput.reference_id_type_in}", "#{RequestLockDefaultviewView.requestLock.referenceIDType}"},
		{"#{RequestLockDefaultviewView.requestLock_WSC.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{RequestLockDefaultviewView.requestLock_WSC.refresh}", null},
	};

	private static final String[][] REQUESTLOCK_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock_WSC.authCredentials.requiresAuth}", "true"},
		{"#{requestLock_WSC.endpointAddress}", "#{RequestLockDefaultviewView.requestLock.integrationServerURL}#{environment[\"wsclient-requestlock\"]}"},
		{"#{requestLock_WSC.parameters.requestLockInput.reference_id_in}", "#{RequestLockDefaultviewView.referenceID}"},
		{"#{requestLock_WSC.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLock_WSC.parameters.requestLockInput.reference_id_type_in}", "#{RequestLockDefaultviewView.referenceTypeID}"},
		{"#{requestLock_WSC.autoRefresh}", "false"},
	};
	private static final String[][] UPDATEREQUESTED_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] FORCEDROPLOCKONBEFOREUNLOAD_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DROPLOCKMB_PROPERTY_BINDINGS = new String[][] {
		{"#{dropLockMB.authCredentials.requiresAuth}", "true"},
		{"#{dropLockMB.autoRefresh}", "false"},
		{"#{dropLockMB.endpointAddress}", "#{RequestLockDefaultviewView.requestLock.integrationServerURL}#{environment[\"wsclient-droplock\"]}"},
	};
	private static final String[][] REQUEST_LOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{request_Lock.authCredentials.requiresAuth}", "true"},
		{"#{request_Lock.autoRefresh}", "false"},
		{"#{request_Lock.parameters.requestLockInput.reference_id_in}", "#{RequestLockDefaultviewView.referenceID}"},
		{"#{request_Lock.parameters.requestLockInput.reference_id_type_in}", "#{RequestLockDefaultviewView.referenceTypeID}"},
		{"#{request_Lock.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	 **********************************************************************************************************************************************/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			log("SHow Debug Request lock-----"+this.getRequestLock().getShowDebug());
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		    
		    this.getRequestLock().setShowDebug(false);
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.requestlock.RequestLock getRequestLock()  {
		if (requestLock == null) {
		    requestLock = (com.webmethods.caf.requestlock.RequestLock)resolveExpression("#{RequestLock}");
		}
		return requestLock;
	}

	//The lock for a learner or provider is requested during the beforeRenderResponse() JSF lifecycle process
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
				
		try
		{
			//Set the request lock service inputs
			this.setReferenceID(this.getRequestLock().getReferenceID());
			this.setReferenceTypeID(this.getRequestLock().getReferenceIDType());
			this.getReqLock().getParameters().getRequestLockInput().setReference_id_in(this.getRequestLock().getReferenceID());
			this.getReqLock().getParameters().getRequestLockInput().setEmployee_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getReqLock().getParameters().getRequestLockInput().setReference_id_type_in(this.getRequestLock().getReferenceIDType());
			
			//If the lock is to be executed
			if(this.getRequestLock().getExecuteLock().booleanValue())
			{								
				//Fire the request lock service
				this.getReqLock().refresh();
				//Update the edit mode preference appropriately
				updateEditModeFromRequestLockOutput();
				//Create the script to refresh the task view buttons so they are enabled or disabled appropriately
				if(this.getRequestLock().getTaskViewAlias()!=null && this.getRequestLock().getTaskViewAlias()!="")
				{
					this.createDisableButtonsScript();
					this.createEnableButtonsScript();
				}
			}
		}
		catch(Exception e)
		{
			log(e);
		}
	
	}
	
	//A helper method to update the edit mode preference from the request lock service output
	private void updateEditModeFromRequestLockOutput() throws Exception {
		
		//Get the request lock service output
		String editMode = this.getReqLock().getResult().getLockInfo().getLocked_by_requester();
		
		//Set the edit mode preference from the output
		if(editMode!=null && (editMode.equalsIgnoreCase("true")||editMode.equalsIgnoreCase("false")))
		{
			Boolean editModeBoolean = new Boolean(editMode);
			this.getRequestLock().setEditMode(editModeBoolean);
		}
		else
		//Or set to false if none can be found
		{
			this.getRequestLock().setEditMode(new Boolean(false));
		}
	}
	
	//Create the script which disables the task view buttons
	public String createDisableButtonsScript() {
		try{
			
		String script = "Event.observe( window, 'load', function() {" +
						" var disablebuttonscommand = CAF.model('"+this.getClientIds().getValue(this.getRequestLock().getTaskViewAlias() + "#taskViewForm:DisableButtonsControl").toString() +
						"'); if(disablebuttonscommand!=null){disablebuttonscommand.go();}})";
		this.setDisableButtonsScript(script);
		}
		catch(Exception e)
		{
			log(e);
			return OUTCOME_ERROR;
		}
		return OUTCOME_OK;
	}

	//Create the script which disables the task view buttons	
	public String createEnableButtonsScript() {
		try{
			
		String script = "Event.observe( window, 'load', function() {" +
						" var enablebuttonscommand = CAF.model('"+this.getClientIds().getValue(this.getRequestLock().getTaskViewAlias() + "#taskViewForm:EnableButtonsControl").toString() +
						"'); if(enablebuttonscommand!=null){enablebuttonscommand.go();}})";
		this.setEnableButtonsScript(script);
		}
		catch(Exception e)
		{
			log(e);
			return OUTCOME_ERROR;
		}
		return OUTCOME_OK;
	}		

	//Automatically generated getters and setters too follow
	
	public java.lang.String getReferenceID()  {
		
		return referenceID;
	}

	public void setReferenceID(java.lang.String referenceID)  {
		this.referenceID = referenceID;
	}

	public java.lang.String getReferenceTypeID()  {
		
		return referenceTypeID;
	}

	public void setReferenceTypeID(java.lang.String referenceTypeID)  {
		this.referenceTypeID = referenceTypeID;
	}

	/**
	 * Getter method for the control with id='recordLockForm:EnableTaskButtonsScriptBlock'
	 */
	public javax.faces.component.UIOutput getEnableTaskButtonsScriptBlock()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("recordLockForm:EnableTaskButtonsScriptBlock");
	}

	/**
	 * Getter method for the control with id='recordLockForm:DisableTaskButtonsScriptBlock'
	 */
	public javax.faces.component.UIOutput getDisableTaskButtonsScriptBlock()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("recordLockForm:DisableTaskButtonsScriptBlock");
	}

	public java.lang.String getEnableButtonsScript()  {
		
		return enableButtonsScript;
	}

	public void setEnableButtonsScript(java.lang.String enableButtonsScript)  {
		this.enableButtonsScript = enableButtonsScript;
	}
	
	public java.lang.String getDisableButtonsScript()  {
		
		return disableButtonsScript;
	}

	public void setDisableButtonsScript(java.lang.String disableButtonsScript)  {
		this.disableButtonsScript = disableButtonsScript;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.requestlock_wsd.ReqLock_WSC getReqLock()  {
		if (reqLock == null) {
		    reqLock = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.requestlock_wsd.ReqLock_WSC)resolveExpression("#{ReqLock}");
		}
	
	    resolveDataBinding(REQLOCK_PROPERTY_BINDINGS, reqLock, "reqLock", false, false);
		return reqLock;
	}
	
}