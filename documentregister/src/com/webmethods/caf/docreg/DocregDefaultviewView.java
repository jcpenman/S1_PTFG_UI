/**
 * 
 */
package com.webmethods.caf.docreg;

/**
 * @author Mike
 *
 */

public class DocregDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.docreg.Docreg docreg = null;
	private java.lang.String customClientScriptText;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.GetDocumentEntries_WSC getDocumentEntries = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.SetDocumentEntry_WSC setDocumentEntry = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.NewDocumentEntry_WSC newDocumentEntry = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getDocumentRegisterProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ADDDOCUMENTREGISTERPROPERTY_BINDINGS = new String[][] {};
	private static final String[][] EDITDOCUMENTREGISTER_PROPERTY_BINDINGS = new String[][] {};
	private java.lang.String learner_id;
	private static final String[][] GETDOCUMENTREGISTERPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getDocumentRegisterProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.getDocumentRegister"},
		{"#{getDocumentRegisterProvider.rowVariable}", "getDocumentRegister"},
		{"#{getDocumentRegisterProvider.rowIdBinding}", "#{getDocumentRegister.doc_reg_id}"},
		{"#{getDocumentRegisterProvider.array}", "#{DocregDefaultviewView.getDocumentEntries.result.getDocumentRegister}"},
	};
	private static final String[][] GETDOCUMENTENTRIES_PROPERTY_BINDINGS = new String[][] {
		{"#{getDocumentEntries.authCredentials.requiresAuth}", "true"},
		{"#{getDocumentEntries.parameters.getDocumentEntries.learner_id_in}", "#{DocregDefaultviewView.learner_id}"},
		{"#{getDocumentEntries.autoRefresh}", "true"},
		{"#{getDocumentEntries.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.DocumentRegister.WSD:getDocumentEntries_WSD"},
		{"#{getDocumentEntries.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDocumentEntries.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETDOCUMENTENTRY_PROPERTY_BINDINGS = new String[][] {
		{"#{setDocumentEntry.authCredentials.requiresAuth}", "true"},
		{"#{setDocumentEntry.parameters.setDocumentEntry.learner_id_in}", "#{DocregDefaultviewView.learner_id}"},
		{"#{setDocumentEntry.parameters.setDocumentEntry.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setDocumentEntry.autoRefresh}", "false"},
		{"#{setDocumentEntry.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setDocumentEntry.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setDocumentEntry.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.DocumentRegister.WSD:setDocumentEntry_WSD"},
	};
	private static final String[][] NEWDOCUMENTENTRY_PROPERTY_BINDINGS = new String[][] {
		{"#{newDocumentEntry.authCredentials.requiresAuth}", "true"},
		{"#{newDocumentEntry.autoRefresh}", "false"},
		{"#{newDocumentEntry.parameters.newDocumentEntry.learner_id_in}", "#{DocregDefaultviewView.learner_id}"},
		{"#{newDocumentEntry.parameters.newDocumentEntry.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{newDocumentEntry.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{newDocumentEntry.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{newDocumentEntry.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.DocumentRegister.WSD:newDocumentEntry_WSD"},
	};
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

	public com.webmethods.caf.docreg.Docreg getDocreg()  {
		if (docreg == null) {
		    docreg = (com.webmethods.caf.docreg.Docreg)resolveExpression("#{Docreg}");
		}
		return docreg;
	}

	public java.lang.String getCustomClientScriptText()  {
		
		return customClientScriptText;
	}

	public void setCustomClientScriptText(java.lang.String customClientScriptText)  {
		this.customClientScriptText = customClientScriptText;
	}

	//Method for standard services
	public String setJavascriptMessage(String errortext)  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("docregForm:errorscript");
		errorscript.setValue(errortext);
		return OUTCOME_OK;
	}

	/**
	 * Getter method for the control with id='docregForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("docregForm:errorscript");
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.GetDocumentEntries_WSC getGetDocumentEntries()  {
		if (getDocumentEntries == null) {
		    getDocumentEntries = (com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.GetDocumentEntries_WSC)resolveExpression("#{GetDocumentEntries}");
		}
	
	    resolveDataBinding(GETDOCUMENTENTRIES_PROPERTY_BINDINGS, getDocumentEntries, "getDocumentEntries", false, false);
		return getDocumentEntries;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.SetDocumentEntry_WSC getSetDocumentEntry()  {
		if (setDocumentEntry == null) {
		    setDocumentEntry = (com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.SetDocumentEntry_WSC)resolveExpression("#{SetDocumentEntry}");
		}
	
	    resolveDataBinding(SETDOCUMENTENTRY_PROPERTY_BINDINGS, setDocumentEntry, "setDocumentEntry", false, false);
		return setDocumentEntry;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.NewDocumentEntry_WSC getNewDocumentEntry()  {
		if (newDocumentEntry == null) {
		    newDocumentEntry = (com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.NewDocumentEntry_WSC)resolveExpression("#{NewDocumentEntry}");
		}
	
	    resolveDataBinding(NEWDOCUMENTENTRY_PROPERTY_BINDINGS, newDocumentEntry, "newDocumentEntry", false, false);
		return newDocumentEntry;
	}

	public String addDocumentRegister() {
	    this.getNewDocumentEntry().refresh();
		this.getGetDocumentEntries().refresh();
		
		return OUTCOME_OK;
	}

	
	public String editDocumentRegister() {
	    this.getSetDocumentEntry().refresh();
		this.getGetDocumentEntries().refresh();
	
		return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		// After the response is rendered ..,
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
	protected void beforeRenderResponse()
	{
		try {
			this.setLearner_id(this.getDocreg().getReference_id());
		} catch (Exception e) {
			log(e);
		}
		String error_status = "false";
		StringBuffer sb = new StringBuffer();
		
		//GetDR service
		com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.getdocumententries_wsd.GetDocumentEntries_WSC a = this.getGetDocumentEntries();
		if(a != null && a.getResult().getError_boolean() != null && a.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Document Register','There has been an error with a service used by this portlet.\\nService Name: GetDR Error: "+cleanIsReturnString(a.getResult().getError_text())+"','error');");
		error_status = "true";
		a.getResult().setError_boolean(null);
		a.getResult().setError_text(null);
		}
		
		//InsertDR service
		com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.newdocumententry_wsd.NewDocumentEntry_WSC b = this.getNewDocumentEntry();
		if(b != null && b.getResult().getError_boolean() != null && b.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Document Register','There has been an error with a service used by this portlet.\\nService Name: InsertDR Error: "+cleanIsReturnString(b.getResult().getError_text())+"','error');");
		error_status = "true";
		b.getResult().setError_boolean(null);
		b.getResult().setError_text(null);
		}
		
		//UpdateDR service
		com.webmethods.caf.is.wsclient.steps_pt_ui.documentregister.wsd.setdocumententry_wsd.SetDocumentEntry_WSC c =  this.getSetDocumentEntry();
		if(c != null && c.getResult().getError_boolean() != null && c.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Document Register','There has been an error with a service used by this portlet.\\nService Name: UpdateDR Error: "+cleanIsReturnString(c.getResult().getError_text())+"','error');");
		error_status = "true";
		c.getResult().setError_boolean(null);
		c.getResult().setError_text(null);
		}
		
		//Add error messages built up in string buffer to global variable
		errorMessage = errorMessage+sb.toString();
		
		//Collect all the modal dialog global strings : confirmation, information, success & error and pass into method to set client side script
		this.setJavascriptMessage(confirmationMessage+informationMessage+warningMessage+errorMessage);

	}
	
	
	
	//Method to reset script block
	private String resetJavascriptMessage()  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("docregForm:errorscript");
		errorscript.setValue("");
		return OUTCOME_OK;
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

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getGetDocumentRegisterProvider()  {
		if (getDocumentRegisterProvider == null) {
		    getDocumentRegisterProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{GetDocumentRegisterProvider}");
		}
	
	    resolveDataBinding(GETDOCUMENTREGISTERPROVIDER_PROPERTY_BINDINGS, getDocumentRegisterProvider, "getDocumentRegisterProvider", false, false);
		return getDocumentRegisterProvider;
	}

	public java.lang.String getLearner_id()  {
		
		return learner_id;
	}

	public void setLearner_id(java.lang.String learner_id)  {
		this.learner_id = learner_id;
	}
	
	
}