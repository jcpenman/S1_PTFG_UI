/**
 * 
 */
package caf.war.STEPS_PT_UI_Footer.footer;

/**
 * @author BSU-Dev
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Footer")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Footer", beanType = BeanType.PORTLET)
public class Footer  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient caf.war.STEPS_PT_UI_Footer.Steps_pt_ui_footer steps_pt_ui_footer = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Footer() {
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

	public caf.war.STEPS_PT_UI_Footer.Steps_pt_ui_footer getSteps_pt_ui_footer()  {
		if (steps_pt_ui_footer == null) {
		    steps_pt_ui_footer = (caf.war.STEPS_PT_UI_Footer.Steps_pt_ui_footer)resolveExpression("#{Steps_pt_ui_footer}");
		}
		return steps_pt_ui_footer;
	}
}