/**
 * 
 */
package com.webmethods.caf.referencetypesetter;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class ReferenceTypeSetter  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_record_locking steps_pt_ui_record_locking = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"Provider", "Learner"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ReferenceTypeSetter() {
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
	public String getProvider() throws Exception {
		return (String) getPreferenceValue("Provider", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProvider(String provider) throws Exception {
		setPreferenceValue("Provider", provider);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearner() throws Exception {
		return (String) getPreferenceValue("Learner", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearner(String learner) throws Exception {
		setPreferenceValue("Learner", learner);
	}
}