/**
 * 
 */
package com.webmethods.caf.learnercorrespondenceqainboxbar;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class LearnerCorrespondenceQAInboxBar extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.ProcessCorrespondance_54dhTasks processCorrespondance_54dhTasks = null;
	private static final String[][] GETAPPSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatus.autoRefresh}", "true"},
		{"#{getAppStatus.endpointAddress}", "#{LearnerCorrespondenceQAInboxBarDefaultviewView.learnerCorrespondenceQAInboxBar.integrationServerURL}#{environment[\"wsclient-getappstatus\"]}"},
	};
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"initialSearchTab", "initialSelectedSavedSearch", "runSearchOnDisplay", "noMaxResults", "maxResults", "lastSearchState", "savedSearchMap", "HideAcceptedByOthers", "showDebug", "taskType"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public LearnerCorrespondenceQAInboxBar() {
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
	public String getInitialSearchTab() throws Exception {
		return (String) getPreferenceValue("initialSearchTab", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setInitialSearchTab(String initialSearchTab) throws Exception {
		setPreferenceValue("initialSearchTab", initialSearchTab);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getInitialSelectedSavedSearch() throws Exception {
		return (String) getPreferenceValue("initialSelectedSavedSearch", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setInitialSelectedSavedSearch(String initialSelectedSavedSearch) throws Exception {
		setPreferenceValue("initialSelectedSavedSearch", initialSelectedSavedSearch);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getRunSearchOnDisplay() throws Exception {
		return (Boolean) getPreferenceValue("runSearchOnDisplay", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setRunSearchOnDisplay(Boolean runSearchOnDisplay) throws Exception {
		setPreferenceValue("runSearchOnDisplay", runSearchOnDisplay);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getNoMaxResults() throws Exception {
		return (Boolean) getPreferenceValue("noMaxResults", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setNoMaxResults(Boolean noMaxResults) throws Exception {
		setPreferenceValue("noMaxResults", noMaxResults);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Integer getMaxResults() throws Exception {
		return (Integer) getPreferenceValue("maxResults", Integer.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setMaxResults(Integer maxResults) throws Exception {
		setPreferenceValue("maxResults", maxResults);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLastSearchState() throws Exception {
		return (String) getPreferenceValue("lastSearchState", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLastSearchState(String lastSearchState) throws Exception {
		setPreferenceValue("lastSearchState", lastSearchState);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getSavedSearchMap() throws Exception {
		return (String) getPreferenceValue("savedSearchMap", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setSavedSearchMap(String savedSearchMap) throws Exception {
		setPreferenceValue("savedSearchMap", savedSearchMap);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getHideAcceptedByOthers() throws Exception {
		return (String) getPreferenceValue("HideAcceptedByOthers", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setHideAcceptedByOthers(String hideAcceptedByOthers) throws Exception {
		setPreferenceValue("HideAcceptedByOthers", hideAcceptedByOthers);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getShowDebug() throws Exception {
		return (Boolean) getPreferenceValue("showDebug", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(Boolean showDebug) throws Exception {
		setPreferenceValue("showDebug", showDebug);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getTaskType() throws Exception {
		return (String) getPreferenceValue("taskType", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setTaskType(String taskType) throws Exception {
		setPreferenceValue("taskType", taskType);
	}
}