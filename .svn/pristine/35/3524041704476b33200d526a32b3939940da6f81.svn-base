/**
 * 
 */
package com.webmethods.caf.displayportlet;

/**
 * @author Paddy
 *
 */

public class DisplayPortletDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.displayportlet.DisplayPortlet displayPortlet = null;
	private static final String[][] DISPLAYPORTLET_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    log("PORLET PROVIDE----DISPLAY "+this.getDisplayPortlet().getPortletReceive());

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
		
	}

	public com.webmethods.caf.displayportlet.DisplayPortlet getDisplayPortlet()  {
		if (displayPortlet == null) {
		    displayPortlet = (com.webmethods.caf.displayportlet.DisplayPortlet)resolveExpression("#{DisplayPortlet}");
		}
		return displayPortlet;
	}
	
}