/**
 * 
 */
package com.webmethods.caf.providernavigation;

/**
 * @author Paddy
 *
 */

public class ProviderNavigationDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.providernavigation.ProviderNavigation providerNavigation = null;
	private static final String[][] NAVIGATEPROVIDERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderNavigationDefaultviewView.providerNavigation.portletProvide}", "#{ProviderNavigationDefaultviewView.providerNavigation.aliasProviderDetails}"},
	};
	private static final String[][] NAVIGATEPROVIDERPAYMENT_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderNavigationDefaultviewView.providerNavigation.portletProvide}", "#{ProviderNavigationDefaultviewView.providerNavigation.aliasProviderPayment}"},
	};
	private static final String[][] NAVIGATEPROVIDEREDM_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderNavigationDefaultviewView.providerNavigation.portletProvide}", "#{ProviderNavigationDefaultviewView.providerNavigation.aliasProviderEDM}"},
	};
	private static final String[][] NAVIGATEPROVIDERNOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderNavigationDefaultviewView.providerNavigation.portletProvide}", "#{ProviderNavigationDefaultviewView.providerNavigation.aliasProviderNotes}"},
	};
	private static final String[][] NAVIGATEPROVIDERAUDITLOG_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderNavigationDefaultviewView.providerNavigation.portletProvide}", "#{ProviderNavigationDefaultviewView.providerNavigation.aliasProviderAuditLog}"},
	};
	private static final String[][] GETPROVDERNAME_PROPERTY_BINDINGS = new String[][] {
		{"#{getProvderName.authCredentials.requiresAuth}", "false"},
		{"#{getProvderName.endpointAddress}", "#{ProviderNavigationDefaultviewView.providerNavigation.integrationServerURL}#{environment[\"wsclients-getprovidername\"]}"},
		{"#{getProvderName.parameters.getProvderName.provider_id_in}", "#{ProviderNavigationDefaultviewView.providerNavigation.provider_id}"},
	};
	private static final String[][] REQUESTLOCKLP_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLockLP.authCredentials.requiresAuth}", "true"},
		{"#{requestLockLP.autoRefresh}", "false"},
		{"#{requestLockLP.endpointAddress}", "#{ProviderNavigationDefaultviewView.providerNavigation.integrationServerURL}#{environment[\"wsclients-requestlock\"]}"},
		{"#{requestLockLP.parameters.requestLockInput.reference_id_in}", "#{ProviderNavigationDefaultviewView.providerNavigation.provider_id}"},
		{"#{requestLockLP.parameters.requestLockInput.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{requestLockLP.parameters.requestLockInput.adhoc_qa_type_in}", "PROVIDER"},
	};
	private static final String[][] DROPLOCKLP_PROPERTY_BINDINGS = new String[][] {
		{"#{dropLockLP.authCredentials.requiresAuth}", "true"},
		{"#{dropLockLP.autoRefresh}", "false"},
		{"#{dropLockLP.endpointAddress}", "#{ProviderNavigationDefaultviewView.providerNavigation.integrationServerURL}#{environment[\"wsclients-droplock\"]}"},
		{"#{dropLockLP.parameters.dropLock.reference_id_in}", "#{ProviderNavigationDefaultviewView.providerNavigation.provider_id}"},
		{"#{dropLockLP.parameters.dropLock.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] NAVIGATEPROVIDERDEBT_PROPERTY_BINDINGS = new String[][] {
		{"#{ProviderNavigationDefaultviewView.providerNavigation.portletProvide}", "#{ProviderNavigationDefaultviewView.providerNavigation.aliasProviderDebt}"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.providernavigation.wsd.getprovidername_wsd.GetProviderName_WSC getProviderName = null;
	private static final String[][] GETPROVIDERNAME_PROPERTY_BINDINGS = new String[][] {
		{"#{getProviderName.authCredentials.requiresAuth}", "true"},
		{"#{getProviderName.autoRefresh}", "true"},
		{"#{getProviderName.parameters.getProviderName.provider_id_in}", "#{ProviderNavigationDefaultviewView.providerNavigation.provider_id}"},
		{"#{getProviderName.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProviderName.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProviderName.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.ProviderNavigation.WSD:getProviderName_WSD"},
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

	public com.webmethods.caf.providernavigation.ProviderNavigation getProviderNavigation()  {
		if (providerNavigation == null) {
		    providerNavigation = (com.webmethods.caf.providernavigation.ProviderNavigation)resolveExpression("#{ProviderNavigation}");
		}
		return providerNavigation;
	}

	public String navigateProviderAuditLog() {
	    resolveDataBinding(NAVIGATEPROVIDERAUDITLOG_PROPERTY_BINDINGS, this, "navigateProviderAuditLog.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateProviderDebt() {
	    resolveDataBinding(NAVIGATEPROVIDERDEBT_PROPERTY_BINDINGS, this, "navigateProviderDebt.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateProviderDetails() {
	    resolveDataBinding(NAVIGATEPROVIDERDETAILS_PROPERTY_BINDINGS, this, "navigateProviderDetails.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateProviderEDM() {
	    resolveDataBinding(NAVIGATEPROVIDEREDM_PROPERTY_BINDINGS, this, "navigateProviderEDM.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateProviderNotes() {
	    resolveDataBinding(NAVIGATEPROVIDERNOTES_PROPERTY_BINDINGS, this, "navigateProviderNotes.this", true, false);
		return OUTCOME_OK;
	}

	public String navigateProviderPayment() {
	    resolveDataBinding(NAVIGATEPROVIDERPAYMENT_PROPERTY_BINDINGS, this, "navigateProviderPayment.this", true, false);
		return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		refreshServices();
	}

	private void refreshServices() {
		this.getGetProviderName().refresh();
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.providernavigation.wsd.getprovidername_wsd.GetProviderName_WSC getGetProviderName()  {
		if (getProviderName == null) {
		    getProviderName = (com.webmethods.caf.is.wsclient.steps_pt_ui.providernavigation.wsd.getprovidername_wsd.GetProviderName_WSC)resolveExpression("#{GetProviderName}");
		}
	
	    resolveDataBinding(GETPROVIDERNAME_PROPERTY_BINDINGS, getProviderName, "getProviderName", false, false);
		return getProviderName;
	}
}