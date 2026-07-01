/**
 * 
 */
package com.webmethods.caf.configurationportlet;

/**
 * @author Administrator
 *
 */

import javax.portlet.PortletPreferences;

public class ConfigurationPortlet extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_neil steps_pt_neil = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"LearnerSearchDisplayPortletAlias", "LearnerApplicationDisplayPortletAlias", "LearnerApplicationQADisplayPortletAlias", "LearnerCorresDisplayPortletAlias", "LearnerCorresQADisplayPortletAlias", "LearnerAHQADisplayPortletAlias", "LearnerAHQAReworkDisplayPortletAlias", "ProviderSearchDisplayPortletAlias", "ProviderCorresDisplayPortletAlias", "ProviderCorresQADisplayPortletAlias", "ProviderAHQADisplayPortletAlias", "ProviderAHQAReworkDisplayPortletAlias", "ShowDebug"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public ConfigurationPortlet() {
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

	public com.webmethods.caf.Steps_pt_neil getSteps_pt_neil()  {
		if (steps_pt_neil == null) {
		    steps_pt_neil = (com.webmethods.caf.Steps_pt_neil)resolveExpression("#{Steps_pt_neil}");
		}
		return steps_pt_neil;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProviderSearchDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("ProviderSearchDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProviderSearchDisplayPortletAlias(String providerSearchDisplayPortletAlias) throws Exception {
		setPreferenceValue("ProviderSearchDisplayPortletAlias", providerSearchDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerSearchDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerSearchDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerSearchDisplayPortletAlias(String learnerSearchDisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerSearchDisplayPortletAlias", learnerSearchDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerApplicationDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerApplicationDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerApplicationDisplayPortletAlias(String learnerApplicationDisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerApplicationDisplayPortletAlias", learnerApplicationDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerApplicationQADisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerApplicationQADisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerApplicationQADisplayPortletAlias(String learnerApplicationQADisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerApplicationQADisplayPortletAlias", learnerApplicationQADisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerCorresDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerCorresDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerCorresDisplayPortletAlias(String learnerCorresDisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerCorresDisplayPortletAlias", learnerCorresDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerCorresQADisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerCorresQADisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerCorresQADisplayPortletAlias(String learnerCorresQADisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerCorresQADisplayPortletAlias", learnerCorresQADisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerAHQADisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerAHQADisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerAHQADisplayPortletAlias(String learnerAHQADisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerAHQADisplayPortletAlias", learnerAHQADisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getLearnerAHQAReworkDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("LearnerAHQAReworkDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setLearnerAHQAReworkDisplayPortletAlias(String learnerAHQAReworkDisplayPortletAlias) throws Exception {
		setPreferenceValue("LearnerAHQAReworkDisplayPortletAlias", learnerAHQAReworkDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProviderCorresDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("ProviderCorresDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProviderCorresDisplayPortletAlias(String providerCorresDisplayPortletAlias) throws Exception {
		setPreferenceValue("ProviderCorresDisplayPortletAlias", providerCorresDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProviderAHQADisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("ProviderAHQADisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProviderAHQADisplayPortletAlias(String providerAHQADisplayPortletAlias) throws Exception {
		setPreferenceValue("ProviderAHQADisplayPortletAlias", providerAHQADisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProviderAHQAReworkDisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("ProviderAHQAReworkDisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProviderAHQAReworkDisplayPortletAlias(String providerAHQAReworkDisplayPortletAlias) throws Exception {
		setPreferenceValue("ProviderAHQAReworkDisplayPortletAlias", providerAHQAReworkDisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getProviderCorresQADisplayPortletAlias() throws Exception {
		return (String) getPreferenceValue("ProviderCorresQADisplayPortletAlias", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setProviderCorresQADisplayPortletAlias(String providerCorresQADisplayPortletAlias) throws Exception {
		setPreferenceValue("ProviderCorresQADisplayPortletAlias", providerCorresQADisplayPortletAlias);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getShowDebug() throws Exception {
		return (String) getPreferenceValue("ShowDebug", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(String showDebug) throws Exception {
		setPreferenceValue("ShowDebug", showDebug);
	}
}