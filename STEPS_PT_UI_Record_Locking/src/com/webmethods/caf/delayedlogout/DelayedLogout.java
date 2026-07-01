/**
 * 
 */
package com.webmethods.caf.delayedlogout;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class DelayedLogout  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_record_locking steps_pt_ui_record_locking = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public DelayedLogout() {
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
}