/**
 * 
 */
package com.webmethods.caf.learnernavigation;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class LearnerNavigation extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_ui_paddy steps_pt_ui_paddy = null;
	private static final String[][] NAVIGATESHELLLETTERS_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerNavigationDefaultviewView.learnerNavigation.portletProvide}", "#{LearnerNavigationDefaultviewView.learnerNavigation.aliasShellLetters}"},
	};
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"portletProvide", "LearnerID", "LearnerApplicationID", "task_learner_application_id", "AliasLearnerSummary", "AliasLearnerApplication", "AliasLearnerDetails", "AliasEDM", "AliasCaseworkerNotes", "AliasDocumentRegister", "AliasShellLetters", "editMode", "showDebug", "AliasAudit"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public LearnerNavigation() {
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
	public String getAliasLearnerSummary() throws Exception {
		return (String) getPreferenceValue("AliasLearnerSummary", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasLearnerSummary(String aliasLearnerSummary) throws Exception {
		setPreferenceValue("AliasLearnerSummary", aliasLearnerSummary);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasLearnerApplication() throws Exception {
		return (String) getPreferenceValue("AliasLearnerApplication", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasLearnerApplication(String aliasLearnerApplication) throws Exception {
		setPreferenceValue("AliasLearnerApplication", aliasLearnerApplication);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasLearnerDetails() throws Exception {
		return (String) getPreferenceValue("AliasLearnerDetails", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasLearnerDetails(String aliasLearnerDetails) throws Exception {
		setPreferenceValue("AliasLearnerDetails", aliasLearnerDetails);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasEDM() throws Exception {
		return (String) getPreferenceValue("AliasEDM", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasEDM(String aliasEDM) throws Exception {
		setPreferenceValue("AliasEDM", aliasEDM);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasCaseworkerNotes() throws Exception {
		return (String) getPreferenceValue("AliasCaseworkerNotes", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasCaseworkerNotes(String aliasCaseworkerNotes) throws Exception {
		setPreferenceValue("AliasCaseworkerNotes", aliasCaseworkerNotes);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasDocumentRegister() throws Exception {
		return (String) getPreferenceValue("AliasDocumentRegister", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasDocumentRegister(String aliasDocumentRegister) throws Exception {
		setPreferenceValue("AliasDocumentRegister", aliasDocumentRegister);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasShellLetters() throws Exception {
		return (String) getPreferenceValue("AliasShellLetters", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasShellLetters(String aliasShellLetters) throws Exception {
		setPreferenceValue("AliasShellLetters", aliasShellLetters);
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
	public String getPortletProvide() throws Exception {
		return (String) getPreferenceValue("portletProvide", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setPortletProvide(String portletProvide) throws Exception {
		setPreferenceValue("portletProvide", portletProvide);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerID() throws Exception {
		return (String) getPreferenceValue("LearnerID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerID(String learnerID) throws Exception {
		setPreferenceValue("LearnerID", learnerID);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerApplicationID() throws Exception {
		return (String) getPreferenceValue("LearnerApplicationID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerApplicationID(String learnerApplicationID) throws Exception {
		setPreferenceValue("LearnerApplicationID", learnerApplicationID);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getTask_learner_application_id() throws Exception {
		return (String) getPreferenceValue("task_learner_application_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTask_learner_application_id(String task_learner_application_id) throws Exception {
		setPreferenceValue("task_learner_application_id", task_learner_application_id);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getShowDebug() throws Exception {
		return (String) getPreferenceValue("showDebug", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(String showDebug) throws Exception {
		setPreferenceValue("showDebug", showDebug);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getAliasAudit() throws Exception {
		return (String) getPreferenceValue("AliasAudit", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setAliasAudit(String aliasAudit) throws Exception {
		setPreferenceValue("AliasAudit", aliasAudit);
	}
}