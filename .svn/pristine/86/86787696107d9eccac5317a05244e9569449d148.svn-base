/**
 * 
 */
package com.webmethods.caf.learnerapplication;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class LearnerApplication extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_paddy steps_pt_ui_paddy = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"learner_application_id", "editMode", "context", "learner_id"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public LearnerApplication() {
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
	public String getLearner_application_id() throws Exception {
		return (String) getPreferenceValue("learner_application_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearner_application_id(String learner_application_id) throws Exception {
		setPreferenceValue("learner_application_id", learner_application_id);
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

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearner_id() throws Exception {
		return (String) getPreferenceValue("learner_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearner_id(String learner_id) throws Exception {
		setPreferenceValue("learner_id", learner_id);
	}
}