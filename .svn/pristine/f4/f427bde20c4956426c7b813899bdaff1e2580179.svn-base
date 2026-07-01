/**
 * 
 */
package com.webmethods.caf.providercorrespondenceqataskstart;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class ProviderCorrespondenceQATaskStart  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.ProcessCorrespondance_54dhTasks processCorrespondance_54dhTasks = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"returnUrl"
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ProviderCorrespondenceQATaskStart() {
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

	public com.webmethods.caf.ProcessCorrespondance_54dhTasks getProcessCorrespondance_54dhTasks()  {
		if (processCorrespondance_54dhTasks == null) {
		    processCorrespondance_54dhTasks = (com.webmethods.caf.ProcessCorrespondance_54dhTasks)resolveExpression("#{ProcessCorrespondance_54dhTasks}");
		}
		return processCorrespondance_54dhTasks;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReturnUrl() throws Exception {
		return (String) getPreferenceValue("returnUrl", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReturnUrl(String returnUrl) throws Exception {
		setPreferenceValue("returnUrl", returnUrl);
	}
}