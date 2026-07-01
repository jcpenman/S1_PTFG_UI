/**
 * 
 */
package com.webmethods.caf.summary;

/**
 * @author Paddy
 *
 */

public class SummaryDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.summary.Summary summary = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.GetSummary_WSC getSummary = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getcaseworkernotes_wsd.GetCaseworkerNotes_WSC getCaseworkerNotes = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider caseworkerNotesProvider = null;
	private static final String[][] CASEWORKERNOTESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{caseworkerNotesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getcaseworkernotes_wsd.CaseworkerNotes"},
		{"#{caseworkerNotesProvider.rowVariable}", "caseworkerNote"},
		{"#{caseworkerNotesProvider.array}", "#{SummaryDefaultviewView.getCaseworkerNotes.result.caseworkerNotes}"},
		{"#{caseworkerNotesProvider.rowIdBinding}", "#{caseworkerNote.row_id}"},
	};
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private static final String[][] GETCASEWORKERNOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{getCaseworkerNotes.autoRefresh}", "true"},
		{"#{getCaseworkerNotes.parameters.getCaseworkerNotes.learner_id_in}", "#{SummaryDefaultviewView.summary.learner_id}"},
		{"#{getCaseworkerNotes.authCredentials.requiresAuth}", "false"},
		{"#{getCaseworkerNotes.useCache}", "false"},
		{"#{getCaseworkerNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCaseworkerNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCaseworkerNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Summary.WSD:getCaseworkerNotes_WSD"},
	};
	private static final String[][] GETSUMMARY_PROPERTY_BINDINGS = new String[][] {
		{"#{getSummary.parameters.getSummary.learner_id_in}", "#{SummaryDefaultviewView.summary.learner_id}"},
		{"#{getSummary.autoRefresh}", "true"},
		{"#{getSummary.authCredentials.requiresAuth}", "false"},
		{"#{getSummary.useCache}", "false"},
		{"#{getSummary.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getSummary.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSummary.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Summary.WSD:getSummary_WSD"},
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

	public com.webmethods.caf.summary.Summary getSummary()  {
		if (summary == null) {
		    summary = (com.webmethods.caf.summary.Summary)resolveExpression("#{Summary}");
		}
		return summary;
	}

	public String cleanIsReturnString(String inString)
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

	/**
	 * Getter method for the control with id='SummaryForm:errorDialogScript'
	 */
	public javax.faces.component.UIOutput getErrorDialogScript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("SummaryForm:errorDialogScript");
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getcaseworkernotes_wsd.GetCaseworkerNotes_WSC getGetCaseworkerNotes()  {
		if (getCaseworkerNotes == null) {
		    getCaseworkerNotes = (com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getcaseworkernotes_wsd.GetCaseworkerNotes_WSC)resolveExpression("#{GetCaseworkerNotes}");
		}
	
	    resolveDataBinding(GETCASEWORKERNOTES_PROPERTY_BINDINGS, getCaseworkerNotes, "getCaseworkerNotes", false, false);
		return getCaseworkerNotes;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.GetSummary_WSC getGetSummary()  {
		if (getSummary == null) {
		    getSummary = (com.webmethods.caf.is.wsclient.steps_pt_ui.summary.wsd.getsummary_wsd.GetSummary_WSC)resolveExpression("#{GetSummary}");
		}
	
	    resolveDataBinding(GETSUMMARY_PROPERTY_BINDINGS, getSummary, "getSummary", false, false);
		return getSummary;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCaseworkerNotesProvider()  {
		if (caseworkerNotesProvider == null) {
		    caseworkerNotesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{CaseworkerNotesProvider}");
		}
	
	    resolveDataBinding(CASEWORKERNOTESPROVIDER_PROPERTY_BINDINGS, caseworkerNotesProvider, "caseworkerNotesProvider", false, false);
		return caseworkerNotesProvider;
	}

	private void checkServiceErrors() {
		StringBuffer sb = new StringBuffer();
		
		if(this.getGetSummary().getResult().getError_boolean() != null && this.getGetSummary().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Summary','There has been an error with a service used by this portlet. Service name: GetSummary: " + cleanIsReturnString(this.getGetSummary().getResult().getError_text()) + "','error');");
			this.getGetSummary().getResult().setError_boolean("false");
		}
		if(this.getGetCaseworkerNotes().getResult().getError_boolean() != null && this.getGetCaseworkerNotes().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Summary','There has been an error with a service used by this portlet. Service name: GetCaseworkerNotes: " + cleanIsReturnString(this.getGetCaseworkerNotes().getResult().getError_text()) + "','error');");
			this.getGetCaseworkerNotes().getResult().setError_boolean("false");
		}
		
		errorMessage = errorMessage + sb.toString();
		
		this.getErrorDialogScript().setValue((String) confirmationMessage + informationMessage + warningMessage + errorMessage);
	}

	private void resetErrorDialogScript() {
		this.getErrorDialogScript().setValue((String)"");
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		resetErrorDialogScript();
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
	    this.checkServiceErrors();
	}
}