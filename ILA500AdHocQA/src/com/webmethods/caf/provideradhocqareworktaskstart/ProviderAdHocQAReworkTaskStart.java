/**
 * 
 */
package com.webmethods.caf.provideradhocqareworktaskstart;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class ProviderAdHocQAReworkTaskStart  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Ila500adhocqa ila500adhocqa = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"returnUrl"
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ProviderAdHocQAReworkTaskStart() {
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

	public com.webmethods.caf.Ila500adhocqa getIla500adhocqa()  {
		if (ila500adhocqa == null) {
		    ila500adhocqa = (com.webmethods.caf.Ila500adhocqa)resolveExpression("#{Ila500adhocqa}");
		}
		return ila500adhocqa;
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