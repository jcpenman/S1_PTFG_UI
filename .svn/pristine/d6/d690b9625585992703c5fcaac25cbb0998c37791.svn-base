/**
 * 
 */
package com.webmethods.caf.delayedlogout;
import javax.servlet.http.*;
/**
 * @author Neil
 *
 */

public class DelayedLogoutDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.delayedlogout.DelayedLogout delayedLogout = null;
	private static final String[][] REFRESHDELAYEDLOGOUT_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.DropAllLocks_WSC dropAllLocks = null;
	private static final String[][] DROPALLLOCKS_PROPERTY_BINDINGS = new String[][] {
		{"#{dropAllLocks.authCredentials.requiresAuth}", "true"},
		{"#{dropAllLocks.autoRefresh}", "false"},
		{"#{dropAllLocks.parameters.dropAllLocks.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{dropAllLocks.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:dropAllLocks_WSD"},
		{"#{dropAllLocks.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{dropAllLocks.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.delayedlogout.DelayedLogout getDelayedLogout()  {
		if (delayedLogout == null) {
		    delayedLogout = (com.webmethods.caf.delayedlogout.DelayedLogout)resolveExpression("#{DelayedLogout}");
		}
		return delayedLogout;
	}

	public String refreshDelayedLogout() {
	    try
	    {
			Thread.sleep(5000);
			this.getDropAllLocks().refresh();
			HttpServletResponse res = (HttpServletResponse)this.getFacesContext().getExternalContext().getResponse();
			res.sendRedirect("/?method=logout&returnUrl=/");
	    }
	    catch(Exception e)
	    {
	    	log(e);
	    }
	    
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.DropAllLocks_WSC getDropAllLocks()  {
		if (dropAllLocks == null) {
		    dropAllLocks = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.dropalllocks_wsd.DropAllLocks_WSC)resolveExpression("#{DropAllLocks}");
		}
	
	    resolveDataBinding(DROPALLLOCKS_PROPERTY_BINDINGS, dropAllLocks, "dropAllLocks", false, false);
		return dropAllLocks;
	}
	
}