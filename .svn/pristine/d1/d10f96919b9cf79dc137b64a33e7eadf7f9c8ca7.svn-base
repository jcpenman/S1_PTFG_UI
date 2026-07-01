/**
 * 
 */
package com.webmethods.caf.configurationportlet;

/**
 * @author Administrator
 *
 */

public class ConfigurationPortletDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.configurationportlet.ConfigurationPortlet configurationPortlet = null;
	private static final String[][] CONFIGURATIONPORTLET_PROPERTY_BINDINGS = new String[][] {
		{"#{configurationPortlet.integrationServerURL}", "http://192.168.186.3:5555"},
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

	public com.webmethods.caf.configurationportlet.ConfigurationPortlet getConfigurationPortlet()  {
		if (configurationPortlet == null) {
		    configurationPortlet = (com.webmethods.caf.configurationportlet.ConfigurationPortlet)resolveExpression("#{ConfigurationPortlet}");
		}
		return configurationPortlet;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			if(this.getConfigurationPortlet().getShowDebug() == null) {
				this.getConfigurationPortlet().setShowDebug("false");
			}
		} catch (Exception e) {
			log(e);
		}
	}

}