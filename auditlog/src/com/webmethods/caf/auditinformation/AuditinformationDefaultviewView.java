/**
 * 
 */
package com.webmethods.caf.auditinformation;

/**
 * @author Mike
 *
 */

public class AuditinformationDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.auditinformation.Auditinformation auditinformation = null;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.GetAuditList_WSC getAuditList = null;
	private transient com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider auditDataListProvider = null;

	private static final String[][] GETAUDITLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getAuditList.authCredentials.requiresAuth}", "true"},
		{"#{getAuditList.parameters.getAuditData.reference_id}", "#{AuditinformationDefaultviewView.auditinformation.ref_id}"},
		{"#{getAuditList.autoRefresh}", "true"},
		{"#{getAuditList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.audit.WSD:getAuditInformation_WSD"},
		{"#{getAuditList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAuditList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] AUDITDATALISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{auditDataListProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.treeListDoc"},
		{"#{auditDataListProvider.rowVariable}", "auditDataList"},
		{"#{auditDataListProvider.rowIdBinding}", "#{auditDataList.rowId}"},
		{"#{auditDataListProvider.array}", "#{AuditinformationDefaultviewView.getAuditList.result.auditDataList}"},
		{"#{auditDataListProvider.parentIdBinding}", "#{auditDataList.parentRowId}"},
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
	
	public com.webmethods.caf.auditinformation.Auditinformation getAuditinformation()  {
		if (auditinformation == null) {
		    auditinformation = (com.webmethods.caf.auditinformation.Auditinformation)resolveExpression("#{Auditinformation}");
		}
		return auditinformation;
	}

	/**
	 * Getter method for the control with id='auditForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("auditForm:errorscript");
	}

	public String refreshTreeAction() {
	    getGetAuditList().refresh();
		return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		//reset the value of the error script
		resetJavascriptMessage();
		//reset the values of the modal dialog global variables
		confirmationMessage = "";
		informationMessage = "";
		warningMessage = "";
		errorMessage = "";
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		String error_status = "false";
		StringBuffer sb = new StringBuffer();

		// GetAuditList Service
		com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.GetAuditList_WSC a = getGetAuditList();
		if (a != null && a.getResult().getError_boolean() != null && a.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Audit','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetAuditList Error: "
					+ cleanIsReturnString(a.getResult().getError_text())
					+ "','error');");
			error_status = "true";
			a.getResult().setError_boolean("false");
		}

		// Add error messages built up in string buffer to global variable
		errorMessage = errorMessage + sb.toString();

		// Collect all the modal dialog global strings : confirmation,
		// information, success & error and pass into method to set client side
		// script
		this.setJavascriptMessage(confirmationMessage + informationMessage
				+ warningMessage + errorMessage);
		
	}

	private String cleanIsReturnString(String inString)
	{
		     //Firstly find and replace non printing characters : ASCII 0-31
	        int i = inString.length();
	        int j = 0;
	        while (j < i)
	        {
	        int asciiVal = (int)inString.charAt(j);
	        if(asciiVal >=0 && asciiVal <=31)
	        {
	         if(j == 0)
	         {
	         //If its the first character : do not simply drop as this will change the length of the string
	         inString = " " + inString.substring(1);
	         }
	         else if (j == i-1)
	         {
	         //If its the last character : do not simply drop as this will change the length of the string
	         inString = inString.substring(0, i-1) + " ";
	         }
	         else
	         {
	         //If its any other character
	         inString = inString.substring(0,j) + " " + inString.substring(j+1);
	         }
	        }
	        j++;
	        }
	
	        //Replace problem characters
	        //Do this one first so you dont replace the & in the entity references
	        inString = inString.replace("&", "&amp;");
	        inString = inString.replace("'", "&quot;");
	        inString = inString.replace("<", "&lt;");
	        inString = inString.replace(">", "&gt;");
	        inString = inString.replace("\"", "&quot;");
		
	String outString = inString;	
	return outString;
	
	}

	//Method to reset script block
	private String resetJavascriptMessage()  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("auditForm:errorscript");
		errorscript.setValue("");
		return OUTCOME_OK;
	}

	//Method for standard services
	private String setJavascriptMessage(String errortext)  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("auditForm:errorscript");
																																																																																																																																								errorscript.setValue(errortext);
																																																																																																																																								return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.GetAuditList_WSC getGetAuditList()  {
		if (getAuditList == null) {
		    getAuditList = (com.webmethods.caf.is.wsclient.steps_pt_ui.audit.wsd.getauditinformation_wsd.GetAuditList_WSC)resolveExpression("#{GetAuditList}");
		}
	
	    resolveDataBinding(GETAUDITLIST_PROPERTY_BINDINGS, getAuditList, "getAuditList", false, false);
		return getAuditList;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getAuditDataListProvider()  {
		if (auditDataListProvider == null) {
		    auditDataListProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{AuditDataListProvider}");
		}
	
	    resolveDataBinding(AUDITDATALISTPROVIDER_PROPERTY_BINDINGS, auditDataListProvider, "auditDataListProvider", false, false);
		return auditDataListProvider;
	}
}