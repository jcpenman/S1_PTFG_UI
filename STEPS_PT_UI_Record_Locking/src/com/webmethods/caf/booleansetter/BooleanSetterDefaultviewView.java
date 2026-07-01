/**
 * 
 */
package com.webmethods.caf.booleansetter;

/**
 * @author Neil
 *
 */

public class BooleanSetterDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.booleansetter.BooleanSetter booleanSetter = null;

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    log("Boolean Setter _false------"+this.getBooleanSetter().get_false());

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.booleansetter.BooleanSetter getBooleanSetter()  {
		if (booleanSetter == null) {
		    booleanSetter = (com.webmethods.caf.booleansetter.BooleanSetter)resolveExpression("#{BooleanSetter}");
		}
		return booleanSetter;
	}
	
}