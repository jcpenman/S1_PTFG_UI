/**
 * 
 */
package com.webmethods.caf.droplock;

/**
 * @author Neil
 *
 */

public class DropLockDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.droplock.DropLock dropLock = null;
	/*private static final String[][] FORCEDROPLOCKONBEFOREUNLOAD_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] DROPLOCK_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{dropLock_WSC.authCredentials.requiresAuth}", "true"},
		{"#{dropLock_WSC.parameters.dropLock.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{dropLock_WSC.endpointAddress}", "#{DropLockDefaultviewView.dropLock.integrationServerURL}#{environment[\"wsclient-droplock\"]}"},
	};*/
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.Drop_Lock_WSC drop_Lock = null;
	private static final String[][] DROP_LOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{drop_Lock.authCredentials.requiresAuth}", "true"},
		{"#{drop_Lock.autoRefresh}", "false"},
		{"#{drop_Lock.parameters.dropLock.reference_id_in}", "#{DropLockDefaultviewView.dropLock.referenceID}"},
		{"#{drop_Lock.parameters.dropLock.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{drop_Lock.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:dropLock_WSD"},
		{"#{drop_Lock.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{drop_Lock.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private boolean dropLockOnBeforeUnloadFlag;
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.getDropLock().setShowDebug(false);
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.droplock.DropLock getDropLock()  {
		if (dropLock == null) {
		    dropLock = (com.webmethods.caf.droplock.DropLock)resolveExpression("#{DropLock}");
		}
		return dropLock;
	}

	//The lock for a learner or provider is dropped during the beforeRenderResponse() JSF lifecycle process
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			log("SHOW Debug Start of before render Drop lock-----"+this.getDropLock().getShowDebug());
		} catch (Exception e) {
			e.printStackTrace();
		}
		//Set Booleans to false so that the lock is not dropped by default
		Boolean dropLockOnBeforeUnload = new Boolean("false");
		Boolean executeDropLock = new Boolean("false");	
		
		String referenceID = null;
		String userID;

		//Find out if the lock is to be dropped from portlet preferences
		try	{
			dropLockOnBeforeUnload = (Boolean)this.getDropLock().getDropLockOnUnload();
			executeDropLock = (Boolean)this.getDropLock().getExecuteDropLock();
			referenceID = this.getDropLock().getReferenceID();			
		} catch (Exception e){
			log(e);
		}
		
		//Set the inputs of the drop lock service
		userID = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		this.getDrop_Lock().getParameters().getDropLock().setReference_id_in(referenceID);
		this.getDrop_Lock().getParameters().getDropLock().setEmployee_in(userID);
		
		//Fire the service if required
		if(executeDropLock.booleanValue()||dropLockOnBeforeUnload.booleanValue()){
			this.getDrop_Lock().refresh();			
		}
		try {
			log("SHOW Debug-----Drop lock"+this.getDropLock().getShowDebug());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String forceDropLockOnBeforeUnload() {
	    //A call to this empty method is enough to force another JSF lifecycle for this
		//portlet on leaving the learner or provider record UI pages (and on all other requests,
		//the difference being that the lock is requested again by request lock when the user
		//stays on the learner or provider record UI pages)
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.Drop_Lock_WSC getDrop_Lock()  {
		if (drop_Lock == null) {
		    drop_Lock = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.droplock_wsd.Drop_Lock_WSC)resolveExpression("#{Drop_Lock}");
		}
	
	    resolveDataBinding(DROP_LOCK_PROPERTY_BINDINGS, drop_Lock, "drop_Lock", false, false);
		return drop_Lock;
	}

	public boolean getDropLockOnBeforeUnloadFlag()  {
		
		return dropLockOnBeforeUnloadFlag;
	}

	public void setDropLockOnBeforeUnloadFlag(boolean dropLockOnBeforeUnloadFlag)  {
		this.dropLockOnBeforeUnloadFlag = dropLockOnBeforeUnloadFlag;
	}
	
}