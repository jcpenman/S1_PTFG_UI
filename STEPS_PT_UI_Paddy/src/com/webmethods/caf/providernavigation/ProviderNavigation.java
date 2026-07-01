/**
 * 
 */
package com.webmethods.caf.providernavigation;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class ProviderNavigation  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_paddy steps_pt_ui_paddy = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"provider_id", "portletProvide", "editMode", "AliasProviderDetails", "AliasProviderPayment", "AliasProviderEDM", "AliasProviderNotes", "AliasProviderAuditLog", "AliasProviderDebt", "showDebug"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ProviderNavigation() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.Steps_pt_ui_paddy getSteps_pt_ui_paddy()  {
		if (steps_pt_ui_paddy == null) {
		    steps_pt_ui_paddy = (com.webmethods.caf.Steps_pt_ui_paddy)resolveExpression("#{Steps_pt_ui_paddy}");
		}
		return steps_pt_ui_paddy;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasProviderDetails() throws Exception {
		return (String) getPreferenceValue("AliasProviderDetails", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasProviderDetails(String aliasProviderDetails) throws Exception {
		setPreferenceValue("AliasProviderDetails", aliasProviderDetails);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasProviderPayment() throws Exception {
		return (String) getPreferenceValue("AliasProviderPayment", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasProviderPayment(String aliasProviderPayment) throws Exception {
		setPreferenceValue("AliasProviderPayment", aliasProviderPayment);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasProviderEDM() throws Exception {
		return (String) getPreferenceValue("AliasProviderEDM", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasProviderEDM(String aliasProviderEDM) throws Exception {
		setPreferenceValue("AliasProviderEDM", aliasProviderEDM);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasProviderNotes() throws Exception {
		return (String) getPreferenceValue("AliasProviderNotes", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasProviderNotes(String aliasProviderNotes) throws Exception {
		setPreferenceValue("AliasProviderNotes", aliasProviderNotes);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasProviderAuditLog() throws Exception {
		return (String) getPreferenceValue("AliasProviderAuditLog", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasProviderAuditLog(String aliasProviderAuditLog) throws Exception {
		setPreferenceValue("AliasProviderAuditLog", aliasProviderAuditLog);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProvider_id() throws Exception {
		return (String) getPreferenceValue("provider_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProvider_id(String provider_id) throws Exception {
		setPreferenceValue("provider_id", provider_id);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getPortletProvide() throws Exception {
		return (String) getPreferenceValue("portletProvide", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setPortletProvide(String portletProvide) throws Exception {
		setPreferenceValue("portletProvide", portletProvide);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getEditMode() throws Exception {
		return (String) getPreferenceValue("editMode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(String editMode) throws Exception {
		setPreferenceValue("editMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasProviderDebt() throws Exception {
		return (String) getPreferenceValue("AliasProviderDebt", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasProviderDebt(String aliasProviderDebt) throws Exception {
		setPreferenceValue("AliasProviderDebt", aliasProviderDebt);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getShowDebug() throws Exception {
		return (String) getPreferenceValue("showDebug", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(String showDebug) throws Exception {
		setPreferenceValue("showDebug", showDebug);
	}
}