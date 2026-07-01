/**
 * 
 */
package com.webmethods.caf.auditinformation;

/**
 * @author Mike
 *
 */

import javax.portlet.PortletPreferences;

public class Auditinformation  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Auditlog auditlog = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"ref_id"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Auditinformation() {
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

	public com.webmethods.caf.Auditlog getAuditlog()  {
		if (auditlog == null) {
		    auditlog = (com.webmethods.caf.Auditlog)resolveExpression("#{Auditlog}");
		}
		return auditlog;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getRef_id() throws Exception {
		return (String) getPreferenceValue("ref_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setRef_id(String ref_id) throws Exception {
		setPreferenceValue("ref_id", ref_id);
	}
}