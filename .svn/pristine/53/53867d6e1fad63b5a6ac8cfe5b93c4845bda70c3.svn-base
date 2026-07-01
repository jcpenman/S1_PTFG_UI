/**
 * 
 */
package com.webmethods.caf.requestlock;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class RequestLock  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_record_locking steps_pt_ui_record_locking = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"EditMode", "ExecuteLock", "SuppressMessages", "ReferenceID", "ReferenceIDType", "ShowDebug", "TaskViewAlias"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public RequestLock() {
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

	public com.webmethods.caf.Steps_pt_ui_record_locking getSteps_pt_ui_record_locking()  {
		if (steps_pt_ui_record_locking == null) {
		    steps_pt_ui_record_locking = (com.webmethods.caf.Steps_pt_ui_record_locking)resolveExpression("#{Steps_pt_ui_record_locking}");
		}
		return steps_pt_ui_record_locking;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getEditMode() throws Exception {
		return (Boolean) getPreferenceValue("EditMode", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(Boolean editMode) throws Exception {
		setPreferenceValue("EditMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getExecuteLock() throws Exception {
		return (Boolean) getPreferenceValue("ExecuteLock", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setExecuteLock(Boolean executeLock) throws Exception {
		setPreferenceValue("ExecuteLock", executeLock);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getSuppressMessages() throws Exception {
		return (Boolean) getPreferenceValue("SuppressMessages", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setSuppressMessages(Boolean suppressMessages) throws Exception {
		setPreferenceValue("SuppressMessages", suppressMessages);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getShowDebug() throws Exception {
		return (Boolean) getPreferenceValue("ShowDebug", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(Boolean showDebug) throws Exception {
		setPreferenceValue("ShowDebug", showDebug);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReferenceIDType() throws Exception {
		return (String) getPreferenceValue("ReferenceIDType", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceIDType(String referenceIDType) throws Exception {
		setPreferenceValue("ReferenceIDType", referenceIDType);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getTaskViewAlias() throws Exception {
		return (String) getPreferenceValue("TaskViewAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTaskViewAlias(String taskViewAlias) throws Exception {
		setPreferenceValue("TaskViewAlias", taskViewAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReferenceID() throws Exception {
		return (String) getPreferenceValue("ReferenceID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceID(String referenceID) throws Exception {
		setPreferenceValue("ReferenceID", referenceID);
	}
}