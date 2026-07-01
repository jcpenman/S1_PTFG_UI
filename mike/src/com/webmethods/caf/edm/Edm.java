/**
 * 
 */
package com.webmethods.caf.edm;

/**
 * @author Mike
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Edm")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "edm", beanType = BeanType.PORTLET)
public class Edm extends com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Mike mike = null;
	private boolean sptilausersr;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"reference_id", "EditMode"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Edm() {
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

	public com.webmethods.caf.Mike getMike()  {
		if (mike == null) {
		    mike = (com.webmethods.caf.Mike)resolveExpression("#{Mike}");
		}
		return mike;
	}

	public boolean getSptilausersr()  {
		
		return sptilausersr;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getReference_id() throws Exception {
		return (String) getPreferenceValue("reference_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setReference_id(String reference_id) throws Exception {
		setPreferenceValue("reference_id", reference_id);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getEditMode() throws Exception {
		return (String) getPreferenceValue("EditMode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(String editMode) throws Exception {
		setPreferenceValue("EditMode", editMode);
	}
}