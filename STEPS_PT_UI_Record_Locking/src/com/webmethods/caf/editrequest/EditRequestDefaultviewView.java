/**
 * 
 */
package com.webmethods.caf.editrequest;

/**
 * @author Neil
 *
 */

public class EditRequestDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.editrequest.EditRequest editRequest = null;
	private static final String[][] EDITMODEREQUESTED_PROPERTY_BINDINGS = new String[][] {
		{"#{EditRequestDefaultviewView.editRequest.editModeRequested}", "true"},
		{"#{EditRequestDefaultviewView.editRequest.storePreferences}", null},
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

	public com.webmethods.caf.editrequest.EditRequest getEditRequest()  {
		if (editRequest == null) {
		    editRequest = (com.webmethods.caf.editrequest.EditRequest)resolveExpression("#{EditRequest}");
		}
		return editRequest;
	}

	public String editModeRequested() {
	    resolveDataBinding(EDITMODEREQUESTED_PROPERTY_BINDINGS, this, "editModeRequested.this", true, false);
		return OUTCOME_OK;
	}
	
}