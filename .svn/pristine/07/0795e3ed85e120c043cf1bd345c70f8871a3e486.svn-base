/**
 * 
 */
package com.webmethods.caf.providerrecorddata;

/**
 * @author Mike
 *
 */

import javax.portlet.PortletPreferences;

public class Providerrecorddata extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.ProviderRecord providerRecord = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"reference_id", "EditMode", "context"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Providerrecorddata() {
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

	public com.webmethods.caf.ProviderRecord getProviderRecord()  {
		if (providerRecord == null) {
		    providerRecord = (com.webmethods.caf.ProviderRecord)resolveExpression("#{ProviderRecord}");
		}
		return providerRecord;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReference_id() throws Exception {
		return (String) getPreferenceValue("reference_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReference_id(String reference_id) throws Exception {
		setPreferenceValue("reference_id", reference_id);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getEditMode() throws Exception {
		return (String) getPreferenceValue("EditMode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(String editMode) throws Exception {
		setPreferenceValue("EditMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getContext() throws Exception {
		return (String) getPreferenceValue("context", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setContext(String context) throws Exception {
		setPreferenceValue("context", context);
	}
}