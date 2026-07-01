/**
 * 
 */
package com.webmethods.caf.editrequestwithadhocqa;

/**
 * @author Neil
 *
 */

public class EditRequestWithAdHocQADefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.editrequestwithadhocqa.EditRequestWithAdHocQA editRequestWithAdHocQA = null;
	private static final String[][] EDITREQUESTWITHADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{editRequestWithAdHocQA.adHocQAType}", "#{EditRequestWithAdHocQADefaultviewView.editRequestWithAdHocQA.adHocQAType}"},
	};
	private static final String[][] TRIGGERADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{triggerAdHocQA.endpointAddress}", "http://192.168.186.3:5555/soap/rpc"},
		{"#{triggerAdHocQA.authCredentials.requiresAuth}", "true"},
		{"#{triggerAdHocQA.autoRefresh}", "false"},
		{"#{triggerAdHocQA.parameters.referenceID}", "#{EditRequestWithAdHocQADefaultviewView.editRequestWithAdHocQA.referenceID}"},
		{"#{triggerAdHocQA.parameters.qaType}", "#{EditRequestWithAdHocQADefaultviewView.editRequestWithAdHocQA.adHocQAType}"},
		{"#{triggerAdHocQA.parameters.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.GenerateAdHocQA generateAdHocQA = null;
	private java.lang.String referenceIDProperty = "";
	private static final String[][] EDITMODEREQUESTED_PROPERTY_BINDINGS = new String[][] {
		{"#{EditRequestWithAdHocQADefaultviewView.editRequestWithAdHocQA.editModeRequested}", "true"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqa_WSC fs_triggeradhocqa = null;
	private static final String[][] FS_TRIGGERADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_triggeradhocqa.authCredentials.requiresAuth}", "true"},
		{"#{fs_triggeradhocqa.autoRefresh}", "false"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.referenceID}", "#{EditRequestWithAdHocQADefaultviewView.referenceIDProperty}"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.qaType}", "#{EditRequestWithAdHocQADefaultviewView.editRequestWithAdHocQA.adHocQAType}"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{fs_triggeradhocqa.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:GenerateAdHocQA"},
		{"#{fs_triggeradhocqa.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{fs_triggeradhocqa.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.editrequestwithadhocqa.EditRequestWithAdHocQA getEditRequestWithAdHocQA()  {
		if (editRequestWithAdHocQA == null) {
		    editRequestWithAdHocQA = (com.webmethods.caf.editrequestwithadhocqa.EditRequestWithAdHocQA)resolveExpression("#{EditRequestWithAdHocQA}");
		}
		return editRequestWithAdHocQA;
	}

	public String editModeRequested() {
	    resolveDataBinding(EDITMODEREQUESTED_PROPERTY_BINDINGS, this, "editModeRequested.this", true, false);
		return OUTCOME_OK;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		
		//This code ensures that if the Reference ID preference has changed from its value from a previous request
		//the Edit Mode Requested preference Boolean is set to false and the Can Request Edit preference Boolean is
		//set to true.  This, in turn, enables the Update Record button and stops the Conditional Request Lock portlet
		//from firing the request lock.  Ultimately this sets the Edit Mode preference Boolean of the display portlets
		//to false meaning they can't be updated.  Amen.  There is an assumption here that users will not have more than
		//one browser window open when accessing STEPS.  If, for example, learner and provider views are accessed from a free
		//search simultaneously this code might not work as expected.
		String referenceIDPreference = null;
		
		try
		{
			referenceIDPreference = this.getEditRequestWithAdHocQA().getReferenceID();
				
			String referenceIDProperty = this.getReferenceIDProperty();
			
			//Check to see if the preference value has changed and if so make the changes detailed in the comments above
			if(referenceIDPreference!=null&&referenceIDProperty!=null&&!referenceIDPreference.equals(referenceIDProperty))
			{
				this.getEditRequestWithAdHocQA().setEditModeRequested(new Boolean(false));
				this.getEditRequestWithAdHocQA().setCanRequestEdit(new Boolean(true));
			}
			
			//Finally set the property and preference to the same value so that the preceding code does not fire on the
			//next request if the Reference ID has not changed. 
			if(referenceIDPreference!=null)
			{
				this.setReferenceIDProperty(referenceIDPreference);				
			}

			
		}
		catch(Exception ex)
		{
			log(ex);
		}
		
	}

	public java.lang.String getReferenceIDProperty()  {
		
		return referenceIDProperty;
	}

	public void setReferenceIDProperty(java.lang.String referenceIDProperty)  {
		this.referenceIDProperty = referenceIDProperty;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqa_WSC getFs_triggeradhocqa()  {
		if (fs_triggeradhocqa == null) {
		    fs_triggeradhocqa = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqa_WSC)resolveExpression("#{Fs_triggeradhocqa}");
		}
	
	    resolveDataBinding(FS_TRIGGERADHOCQA_PROPERTY_BINDINGS, fs_triggeradhocqa, "fs_triggeradhocqa", false, false);
		return fs_triggeradhocqa;
	}


	
}