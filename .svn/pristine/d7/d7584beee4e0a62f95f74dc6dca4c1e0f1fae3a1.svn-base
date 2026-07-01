/**
 * 
 */
package com.webmethods.caf.ila500standarddata;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class Ila500standarddata  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_neil steps_pt_neil = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"ReferenceID", "ReferenceIDType", "ShowDebug"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Ila500standarddata() {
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
	public String getReferenceID() throws Exception {
		return (String) getPreferenceValue("ReferenceID", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceID(String referenceID) throws Exception {
		setPreferenceValue("ReferenceID", referenceID);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReferenceIDType() throws Exception {
		return (String) getPreferenceValue("ReferenceIDType", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReferenceIDType(String referenceIDType) throws Exception {
		setPreferenceValue("ReferenceIDType", referenceIDType);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public Boolean getShowDebug() throws Exception {
		return (Boolean) getPreferenceValue("ShowDebug", Boolean.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setShowDebug(Boolean showDebug) throws Exception {
		setPreferenceValue("ShowDebug", showDebug);
	}
}