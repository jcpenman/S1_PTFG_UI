/**
 * 
 */
package com.webmethods.caf.learnernavigation;

import com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getapplications_wsd.Application;

/**
 * @author Paddy
  
 */

public class LearnerNavigationDefaultviewView extends
		com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.learnernavigation.LearnerNavigation learnerNavigation = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getapplications_wsd.GetApplications_WSC getApplications = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.GetLatestApp_WSC getLatestApplication = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlearnername_wsd.GetLearnerName_WSC getLearnerName = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider applicationsProvider = null;
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	
	private static final String[][] NAVIGATELEARNERSUMMARY_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasLearnerSummary}"},
	};
	private static final String[][] NAVIGATELEARNERAPPLICATION_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasLearnerApplication}"},
	};
	private static final String[][] NAVIGATELEARNERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasLearnerDetails}"},
	};
	private static final String[][] NAVIGATEDOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasDocumentRegister}"},
	};
	private static final String[][] NAVIGATEEDM_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasEDM}"},
	};
	
	private static final String[][] NAVIGATESHELLLETTERS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasShellLetters}"},
	};
	private static final String[][] NAVIGATEAUDITLOG_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasAudit}"},
	};
	
	private static final String[][] NAVIGATECASEWORKERNOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasCaseworkerNotes}"},
	};
	private static final String[][] GETLATESTAPPLICATION_PROPERTY_BINDINGS = new String[][] {
		{"#{getLatestApplication.authCredentials.requiresAuth}", "true"},
		{"#{getLatestApplication.parameters.getLatestApplication.learner_id_in}", "#{LearnerNavigationDefaultviewView.learnerNavigation.learnerID}"},
		{"#{getLatestApplication.autoRefresh}", "false"},
		{"#{getLatestApplication.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerNavigation.WSD:getLatestApplication_WSD"},
		{"#{getLatestApplication.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLatestApplication.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLEARNERNAME_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerName.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerName.parameters.getLearnerName.learner_id_in}", "#{LearnerNavigationDefaultviewView.learnerNavigation.learnerID}"},
		{"#{getLearnerName.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerNavigation.WSD:getLearnerName_WSD"},
		{"#{getLearnerName.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLearnerName.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETAPPLICATIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getApplications.authCredentials.requiresAuth}", "true"},
		{"#{getApplications.autoRefresh}", "false"},
		{"#{getApplications.parameters.getApplications.learner_id_in}", "#{LearnerNavigationDefaultviewView.learnerNavigation.learnerID}"},
		{"#{getApplications.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerNavigation.WSD:getApplications_WSD"},
		{"#{getApplications.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getApplications.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] APPLICATIONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{applicationsProvider.rowVariable}", "applications"},
		{"#{applicationsProvider.valueBinding}", "#{applications.learner_application_id}"},
		{"#{applicationsProvider.labelBinding}", "#{applications.session_label}"},
		{"#{applicationsProvider.array}", "#{LearnerNavigationDefaultviewView.getApplications.result.applications}"},
	};
	
	/***************************************************************************************************
	private static final String[][] REFRESHDROPLOCK_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] LEARNERNAVIGATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock.authCredentials.requiresAuth}", "true"},
		{"#{requestLock.endpointAddress}", "#{LearnerNavigationDefaultviewView.learnerNavigation.integrationServerURL}#{environment[\"wsclients-requestlock\"]}"},
		{"#{requestLock.autoRefresh}", "false"},
		{"#{requestLock.parameters.requestLockInput.reference_id_in}", "#{LearnerNavigationDefaultviewView.learnerNavigation.learnerID}"},
		{"#{requestLock.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLock.parameters.requestLockInput.adhoc_qa_type_in}", "LEARNER"},
		{"#{requestLock.useCache}", "false"},
	};
	private static final String[][] DROPLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{dropLock.authCredentials.requiresAuth}", "true"},
		{"#{dropLock.endpointAddress}", "#{LearnerNavigationDefaultviewView.learnerNavigation.integrationServerURL}#{environment[\"wsclients-droplock\"]}"},
		{"#{dropLock.autoRefresh}", "false"},
		{"#{dropLock.parameters.dropLock.reference_id_in}", "#{LearnerNavigationDefaultviewView.learnerNavigation.learnerID}"},
		{"#{dropLock.parameters.dropLock.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{dropLock.useCache}", "false"},
	};
	private static final String[][] APPLICATIONSPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{ApplicationsProvider2.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getapplications_wsd.Application"},
		{"#{ApplicationsProvider2.rowVariable}", "applications"},
		{"#{ApplicationsProvider2.array}", "#{LearnerNavigationDefaultviewView.getApplications.result.applications}"},
	};
	private static final String[][] APLICATIONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AplicationsProvider.rowVariable}", "application"},
		{"#{AplicationsProvider.valueBinding}", "#{application.learner_application_id}"},
		{"#{AplicationsProvider.labelBinding}", "#{application.learner_application_id}"},
		{"#{AplicationsProvider.array}", "#{LearnerNavigationDefaultviewView.getApplications.result.applications}"},
	};
	*****************************************************************************************************************/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null,"initialize", true, false);
			
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR;
		}
	}

	public com.webmethods.caf.learnernavigation.LearnerNavigation getLearnerNavigation() {
		if (learnerNavigation == null) {
			learnerNavigation = (com.webmethods.caf.learnernavigation.LearnerNavigation) resolveExpression("#{LearnerNavigation}");
		}
		return learnerNavigation;
	}

	public String navigateAuditLog() {
	    resolveDataBinding(NAVIGATEAUDITLOG_PROPERTY_BINDINGS, this, "navigateAuditLog.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateCaseworkerNotes() {
	    resolveDataBinding(NAVIGATECASEWORKERNOTES_PROPERTY_BINDINGS, this, "navigateCaseworkerNotes.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateDocumentRegister() {
	    resolveDataBinding(NAVIGATEDOCUMENTREGISTER_PROPERTY_BINDINGS, this, "navigateDocumentRegister.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateEDM() {
	    resolveDataBinding(NAVIGATEEDM_PROPERTY_BINDINGS, this, "navigateEDM.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateLearnerApplication() {
	    resolveDataBinding(NAVIGATELEARNERAPPLICATION_PROPERTY_BINDINGS, this, "navigateLearnerApplication.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateLearnerDetails() {
	    resolveDataBinding(NAVIGATELEARNERDETAILS_PROPERTY_BINDINGS, this, "navigateLearnerDetails.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateLearnerSummary() {
	    resolveDataBinding(NAVIGATELEARNERSUMMARY_PROPERTY_BINDINGS, this, "navigateLearnerSummary.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateShellLetters() {
	    resolveDataBinding(NAVIGATESHELLLETTERS_PROPERTY_BINDINGS, this, "navigateShellLetters.this", true, false);
		return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
//		log("start beforeRenderResponse");
//		try {
//			log("this.getLearnerNavigation().getLearnerApplicationID()"+ this.getLearnerNavigation().getLearnerApplicationID());
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		checkLearnerApplicationPreference();
		refreshServices();
		boolean appExits = false;
		String latestApp = null;
		try {
		for ( Application app : getApplications.getResult().getApplications() ){
//			log ("this.getLearnerNavigation().getLearnerApplicationID().toString()"+this.getLearnerNavigation().getLearnerApplicationID().toString());
//			log("app.getLearner_application_id().toString()"+app.getLearner_application_id().toString());
			if (this.getLearnerNavigation().getLearnerApplicationID().toString().equalsIgnoreCase(app.getLearner_application_id().toString()) ){
				appExits = true;
			
				log("app did  exist");
				
				break;
			}
			latestApp = app.getLearner_application_id();
		}
		
		if (!appExits){
			this.getLearnerNavigation().setLearnerApplicationID(latestApp);
			this.navigateLearnerSummary();			
			log("app did NOT exist");
			
//			this.getGetApplications().refresh();
//			this.getGetLatestApplication().refresh();
//			log("Value of DD provider :" +this.getApplicationsProvider().getValue());
			
		}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		

//		log("getApplications.getResult().getApplications().toString()" + getApplications.getResult().getApplications().toString());		
//		log("end beforeRenderResponse");
	}
	

	private void checkLearnerApplicationPreference() {
		try {
		    String learner_application_id = (String) this.getLearnerNavigation().getLearnerApplicationID();
		    if(learner_application_id == null || learner_application_id.equals("")){
		    	checkTaskLearnerApplicationPreference();
		    }
		} catch (Exception e) {
			log(e);
		}
	}

	private void checkTaskLearnerApplicationPreference() {
		try {
			String task_application_id = (String) this.getLearnerNavigation().getTask_learner_application_id();
			if(task_application_id != null && (!task_application_id.equals(""))) {
		    	this.getLearnerNavigation().setLearnerApplicationID(task_application_id);
		    } else {
		    	this.getGetLatestApplication().getParameters().getGetLatestApplication().setLearner_id_in(this.getLearnerNavigation().getLearnerID());
		    	this.getGetLatestApplication().refresh();
		    	String latest_application = (String) this.getGetLatestApplication().getResult().getLearner_application_id_out();
		    	this.getLearnerNavigation().setLearnerApplicationID(latest_application);
		    }
		} catch (Exception e) {
			log(e);
		}
		
	}

	private void refreshServices() {
		this.getGetLearnerName().refresh();
		this.getGetApplications().refresh();
		this.getGetLatestApplication().refresh();
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getapplications_wsd.GetApplications_WSC getGetApplications()  {
		if (getApplications == null) {
		    getApplications = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getapplications_wsd.GetApplications_WSC)resolveExpression("#{GetApplications}");
		}
	
	    resolveDataBinding(GETAPPLICATIONS_PROPERTY_BINDINGS, getApplications, "getApplications", false, false);
		return getApplications;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.GetLatestApp_WSC getGetLatestApplication()  {
		if (getLatestApplication == null) {
		    getLatestApplication = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlatestapplication_wsd.GetLatestApp_WSC)resolveExpression("#{GetLatestApplication}");
		}
	
	    resolveDataBinding(GETLATESTAPPLICATION_PROPERTY_BINDINGS, getLatestApplication, "getLatestApplication", false, false);
		return getLatestApplication;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlearnername_wsd.GetLearnerName_WSC getGetLearnerName()  {
		if (getLearnerName == null) {
		    getLearnerName = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlearnername_wsd.GetLearnerName_WSC)resolveExpression("#{GetLearnerName}");
		}
	
	    resolveDataBinding(GETLEARNERNAME_PROPERTY_BINDINGS, getLearnerName, "getLearnerName", false, false);
		return getLearnerName;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getApplicationsProvider()  {
		if (applicationsProvider == null) {
		    applicationsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ApplicationsProvider}");
		}
	
	    resolveDataBinding(APPLICATIONSPROVIDER_PROPERTY_BINDINGS, applicationsProvider, "applicationsProvider", false, false);
		return applicationsProvider;
	}

	
	
}