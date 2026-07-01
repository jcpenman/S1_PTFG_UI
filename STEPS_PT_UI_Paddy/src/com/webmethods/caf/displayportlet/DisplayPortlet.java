/**
 * 
 */
package com.webmethods.caf.displayportlet;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class DisplayPortlet extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_paddy steps_pt_ui_paddy = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"portletReceive"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public DisplayPortlet() {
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
	public String getPortletReceive() throws Exception {
		return (String) getPreferenceValue("portletReceive", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setPortletReceive(String portletReceive) throws Exception {
		setPreferenceValue("portletReceive", portletReceive);
	}
}