/**
 * 
 */
package com.webmethods.caf.cwnote;

/**
 * @author Mike
 *
 */

public class CwnoteDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.cwnote.Cwnote cwnote = null;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private java.lang.String reference_id;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.GetCWNote_WSC getCWNote = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCWNoteDocProvider = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.InsertCWNote_WSC insertCWNote = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.updatecaseworkernote_wsd.UpdateCWNote_WSC updateCWNote = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType_WSC idDescriptionForNoteType = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider idDescriptionForNoteTypeDocProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETCWNOTEWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getCWNoteWSC.parameters.getCWNote.learner_id_in}", "#{Cwnote.reference_id}"},
		{"#{getCWNoteWSC.endpointAddress}", "#{CwnoteDefaultviewView.cwnote.integrationServerURL}#{environment[\"wsclient-getcwnotewsc\"]}"},
		{"#{getCWNoteWSC.autoRefresh}", "true"},
	};
	private static final String[][] DELETECWNOTEWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteCWNoteWSC.parameters.deleteCWNote.learner_id_in}", "#{Cwnote.reference_id}"},
		{"#{deleteCWNoteWSC.parameters.deleteCWNote.deleted_by_id_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{deleteCWNoteWSC.endpointAddress}", "#{CwnoteDefaultviewView.cwnote.integrationServerURL}#{environment[\"wsclient-deletecwnotewsc\"]}"},
	};
	private static final String[][] IDDESCRIPTIONFORNOTETYPERP_PROPERTY_BINDINGS = new String[][] {
		{"#{idDescriptionForNoteTypeRP.rowVariable}", "result"},
		{"#{idDescriptionForNoteTypeRP.valueBinding}", "#{result.note_type_id}"},
		{"#{idDescriptionForNoteTypeRP.labelBinding}", "#{result.description}"},
		{"#{idDescriptionForNoteTypeRP.array}", "#{CwnoteDefaultviewView.idDescriptionForNoteTypeWSC.output.result}"},
	};
	private static final String[][] IDDESCRIPTIONFORNOTETYPEWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{idDescriptionForNoteTypeWSC.endpointAddress}", "#{CwnoteDefaultviewView.cwnote.integrationServerURL}#{environment[\"wsclient-iddescriptionfornotetypewsc\"]}"},
		{"#{idDescriptionForNoteTypeWSC.autoRefresh}", "true"},
	};
	private static final String[][] UPDATECWNOTEACTION_PROPERTY_BINDINGS = new String[][] {
	};
	
	private static final String[][] INSERTCWNOTEWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{insertCWNoteWSC.parameters.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertCWNoteWSC.endpointAddress}", "#{CwnoteDefaultviewView.cwnote.integrationServerURL}#{environment[\"wsclient-insertcwnotewsc\"]}"},
		{"#{insertCWNoteWSC.autoRefresh}", "false"},
	};
	private static final String[][] UPDATECWNOTEWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{updateCWNoteWSC.parameters.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateCWNoteWSC.endpointAddress}", "#{CwnoteDefaultviewView.cwnote.integrationServerURL}#{environment[\"wsclient-updatecwnotewsc\"]}"},
		{"#{updateCWNoteWSC.autoRefresh}", "false"},
		{"#{updateCWNoteWSC.parameters.updateCWNote.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] GETCWNOTEDOCPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getCWNoteDocProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.getCWNoteDoc"},
		{"#{getCWNoteDocProvider.rowVariable}", "getCWNoteDoc"},
		{"#{getCWNoteDocProvider.rowIdBinding}", "#{getCWNoteDoc.cw_note_id}"},
		{"#{getCWNoteDocProvider.array}", "#{CwnoteDefaultviewView.getCWNote.result.getCWNoteDoc}"},
	};
	private static final String[][] IDDESCRIPTIONFORNOTETYPEDOCPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{idDescriptionForNoteTypeDocProvider.rowVariable}", "idDescriptionForNoteTypeDoc"},
		{"#{idDescriptionForNoteTypeDocProvider.valueBinding}", "#{idDescriptionForNoteTypeDoc.note_type_id}"},
		{"#{idDescriptionForNoteTypeDocProvider.labelBinding}", "#{idDescriptionForNoteTypeDoc.description}"},
		{"#{idDescriptionForNoteTypeDocProvider.array}", "#{CwnoteDefaultviewView.idDescriptionForNoteType.result.idDescriptionForNoteTypeDoc}"},
	};
	private java.lang.Boolean disableEditButton;
	private static final String[][] INSERTCWNOTE_PROPERTY_BINDINGS = new String[][] {
		{"#{insertCWNote.authCredentials.requiresAuth}", "true"},
		{"#{insertCWNote.autoRefresh}", "false"},
		{"#{insertCWNote.parameters.insertCWNote.reference_type_in}", "#{CwnoteDefaultviewView.cwnote.reference_type}"},
		{"#{insertCWNote.parameters.insertCWNote.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertCWNote.parameters.insertCWNote.reference_id_in}", "#{CwnoteDefaultviewView.reference_id}"},
		{"#{insertCWNote.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.CaseworkerNote.WSD:insertCaseWorkerNote_WSD"},
		{"#{insertCWNote.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertCWNote.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] UPDATECWNOTE_PROPERTY_BINDINGS = new String[][] {
		{"#{updateCWNote.authCredentials.requiresAuth}", "true"},
		{"#{updateCWNote.autoRefresh}", "false"},
		{"#{updateCWNote.parameters.updateCWNote.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateCWNote.parameters.updateCWNote.learner_id_in}", "#{CwnoteDefaultviewView.reference_id}"},
		{"#{updateCWNote.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateCWNote.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateCWNote.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.CaseworkerNote.WSD:updateCaseWorkerNote_WSD"},
	};
	private static final String[][] IDDESCRIPTIONFORNOTETYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{idDescriptionForNoteType.authCredentials.requiresAuth}", "true"},
		{"#{idDescriptionForNoteType.autoRefresh}", "true"},
		{"#{idDescriptionForNoteType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{idDescriptionForNoteType.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{idDescriptionForNoteType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.CaseworkerNote.WSD:IdDescriptionForNoteType_WSD"},
	};
	private static final String[][] GETCWNOTE_PROPERTY_BINDINGS = new String[][] {
		{"#{getCWNote.authCredentials.requiresAuth}", "true"},
		{"#{getCWNote.autoRefresh}", "true"},
		{"#{getCWNote.parameters.getCWNote.learner_id_in}", "#{CwnoteDefaultviewView.cwnote.reference_id}"},
		{"#{getCWNote.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.CaseworkerNote.WSD:getCaseWorkerNotes_WSD"},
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

	public com.webmethods.caf.cwnote.Cwnote getCwnote()  {
		if (cwnote == null) {
		    cwnote = (com.webmethods.caf.cwnote.Cwnote)resolveExpression("#{Cwnote}");
		}
		return cwnote;
	}

	public java.lang.String getReference_id()  {
		
		return reference_id;
	}

	public void setReference_id(java.lang.String reference_id)  {
		this.reference_id = reference_id;
	}

	//Method for standard services
	public String setJavascriptMessage(String errortext)  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("cwForm:errorscript");
		errorscript.setValue(errortext);
		return OUTCOME_OK;
	}

	/**
	 * Getter method for the control with id='cwForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("cwForm:errorscript");
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.GetCWNote_WSC getGetCWNote()  {
		if (getCWNote == null) {
		    getCWNote = (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.GetCWNote_WSC)resolveExpression("#{GetCWNote}");
		}
	
	    resolveDataBinding(GETCWNOTE_PROPERTY_BINDINGS, getCWNote, "getCWNote", false, false);
		return getCWNote;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.InsertCWNote_WSC getInsertCWNote()  {
		if (insertCWNote == null) {
		    insertCWNote = (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.InsertCWNote_WSC)resolveExpression("#{InsertCWNote}");
		}
	
	    resolveDataBinding(INSERTCWNOTE_PROPERTY_BINDINGS, insertCWNote, "insertCWNote", false, false);
		return insertCWNote;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.updatecaseworkernote_wsd.UpdateCWNote_WSC getUpdateCWNote()  {
		if (updateCWNote == null) {
		    updateCWNote = (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.updatecaseworkernote_wsd.UpdateCWNote_WSC)resolveExpression("#{UpdateCWNote}");
		}
	
	    resolveDataBinding(UPDATECWNOTE_PROPERTY_BINDINGS, updateCWNote, "updateCWNote", false, false);
		return updateCWNote;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType_WSC getIdDescriptionForNoteType()  {
		if (idDescriptionForNoteType == null) {
		    idDescriptionForNoteType = (com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType_WSC)resolveExpression("#{IdDescriptionForNoteType}");
		}
	
	    resolveDataBinding(IDDESCRIPTIONFORNOTETYPE_PROPERTY_BINDINGS, idDescriptionForNoteType, "idDescriptionForNoteType", false, false);
		return idDescriptionForNoteType;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getGetCWNoteDocProvider()  {
		if (getCWNoteDocProvider == null) {
		    getCWNoteDocProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{getCWNoteDocProvider}");
		}
	
	    resolveDataBinding(GETCWNOTEDOCPROVIDER_PROPERTY_BINDINGS, getCWNoteDocProvider, "getCWNoteDocProvider", false, false);
		return getCWNoteDocProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getIdDescriptionForNoteTypeDocProvider()  {
		if (idDescriptionForNoteTypeDocProvider == null) {
		    idDescriptionForNoteTypeDocProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{IdDescriptionForNoteTypeDocProvider}");
		}
	
	    resolveDataBinding(IDDESCRIPTIONFORNOTETYPEDOCPROVIDER_PROPERTY_BINDINGS, idDescriptionForNoteTypeDocProvider, "idDescriptionForNoteTypeDocProvider", false, false);
		return idDescriptionForNoteTypeDocProvider;
	}

	public String insertCWNoteAction() {
		this.getInsertCWNote().refresh();
	    this.getGetCWNote().refresh();
		return OUTCOME_OK;
	}

	public String updateCWNoteAction() {
		this.getUpdateCWNote().refresh();
		this.getGetCWNote().refresh();
	    return OUTCOME_OK;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.setDisableEditButton(true);
		// removed below as edit button should be disabled until record is selected for edit - EW 26/04/2017
		/*if(this.getGetCWNote().getResult().getGetCWNoteDoc() != null) {
			if (this.getGetCWNote().getResult().getGetCWNoteDoc().length < 1) {
				this.setDisableEditButton(true);
			} else {
				this.setDisableEditButton(false);
			}
		} */
		try {
			this.setReference_id(this.getCwnote().getReference_id());
			
		} catch (Exception e) {
			log(e);
		}
		String error_status = "false";
		StringBuffer sb = new StringBuffer();
		
		//GetCWNote service
		com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.getcaseworkernotes_wsd.GetCWNote_WSC a = this.getGetCWNote();
		if(a != null && a.getResult().getError_boolean() != null && a.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Caseworker Notes','There has been an error with a service used by this portlet.\\nService Name: GetCWNote Error: "+cleanIsReturnString(a.getResult().getError_text())+"','error');");
		error_status = "true";
		a.getResult().setError_boolean("");
		}
		
		//InsertCWNote service
		com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.insertcaseworkernote_wsd.InsertCWNote_WSC b = this.getInsertCWNote();
		if(b != null && b.getResult().getError_boolean() != null && b.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Caseworker Notes','There has been an error with a service used by this portlet.\\nService Name: InsertCWNote Error: "+cleanIsReturnString(b.getResult().getError_text())+"','error');");
		error_status = "true";
		b.getResult().setError_boolean("");
		}
		
		//UpdateCWNote service
		com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.updatecaseworkernote_wsd.UpdateCWNote_WSC c = this.getUpdateCWNote();
		if(c != null && c.getResult().getError_boolean() != null && c.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Caseworker Notes','There has been an error with a service used by this portlet.\\nService Name: UpdateWNote Error: "+cleanIsReturnString(c.getResult().getError_text())+"','error');");
		error_status = "true";
		c.getResult().setError_boolean("");
		}
		
		//getNoteTypeIdAndDescription service
		com.webmethods.caf.is.wsclient.steps_pt_ui.caseworkernote.wsd.iddescriptionfornotetype_wsd.IdDescriptionForNoteType_WSC e = this.getIdDescriptionForNoteType();
		if(e != null && e.getResult().getError_boolean() != null && e.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("saas_Steps_createnewobject('Caseworker Notes','There has been an error with a service used by this portlet.\\nService Name: getNoteTypeIdAndDescription Error: "+cleanIsReturnString(e.getResult().getError_text())+"','error');");
		error_status = "true";
		e.getResult().setError_boolean("");
		}
		
		//Add error messages built up in string buffer to global variable
		errorMessage = errorMessage+sb.toString();
		
		//Collect all the modal dialog global strings : confirmation, information, success & error and pass into method to set client side script
		this.setJavascriptMessage(confirmationMessage+informationMessage+warningMessage+errorMessage);	
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		// After the response is rendered ..,
		//reset the value of the error script
		resetJavascriptMessage();
		//reset the values of the modal dialog global variables
		confirmationMessage = "";
		informationMessage = "";
		warningMessage = "";
		errorMessage = "";
	}

	//Method to reset script block
	private String resetJavascriptMessage()  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("cwForm:errorscript");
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

	public java.lang.Boolean getDisableEditButton()  {
		
		return disableEditButton;
	}

	public void setDisableEditButton(java.lang.Boolean disableEditButton)  {
		this.disableEditButton = disableEditButton;
	}

}