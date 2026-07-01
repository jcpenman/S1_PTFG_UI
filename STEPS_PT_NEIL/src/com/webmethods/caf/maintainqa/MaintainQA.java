/**
 * 
 */
package com.webmethods.caf.maintainqa;

/**
 * @author Neil
 *
 */

import javax.portlet.PortletPreferences;

public class MaintainQA extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_pt_neil steps_pt_neil = null;
	private static final String[][] QAUSERSETANDGET_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public MaintainQA() {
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
}