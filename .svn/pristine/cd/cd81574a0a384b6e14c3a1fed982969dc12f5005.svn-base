/**
 * 
 */
package com.webmethods.caf.droplock;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class DropLock  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_record_locking steps_pt_ui_record_locking = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"ReferenceID", "ShowDebug", "DropLockOnUnload", "ExecuteDropLock"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public DropLock() {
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
	public String getReferenceID() throws Exception {
		return (String) getPreferenceValue("ReferenceID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceID(String referenceID) throws Exception {
		setPreferenceValue("ReferenceID", referenceID);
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
	public Boolean getDropLockOnUnload() throws Exception {
		return (Boolean) getPreferenceValue("DropLockOnUnload", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setDropLockOnUnload(Boolean dropLockOnUnload) throws Exception {
		setPreferenceValue("DropLockOnUnload", dropLockOnUnload);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getExecuteDropLock() throws Exception {
		return (Boolean) getPreferenceValue("ExecuteDropLock", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setExecuteDropLock(Boolean executeDropLock) throws Exception {
		setPreferenceValue("ExecuteDropLock", executeDropLock);
	}
}