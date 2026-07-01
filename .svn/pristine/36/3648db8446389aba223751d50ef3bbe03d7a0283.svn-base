/**
 * 
 */
package com.webmethods.caf.booleansetter;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class BooleanSetter  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_record_locking steps_pt_ui_record_locking = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"True", "False"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public BooleanSetter() {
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
	public String get_false() throws Exception {
		return (String) getPreferenceValue("False", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void set_false(String _false) throws Exception {
		setPreferenceValue("False", _false);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String get_true() throws Exception {
		return (String) getPreferenceValue("True", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void set_true(String _true) throws Exception {
		setPreferenceValue("True", _true);
	}
}