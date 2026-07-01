/**
 * 
 */
package com.webmethods.caf.learnerdetails;

/**
 * @author Paddy
 *
 */

public class LearnerDetailsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.learnerdetails.LearnerDetails learnerDetails = null;
	private java.lang.String learner_id;
	private java.lang.String learner_application_id;
	private java.lang.Boolean showPremisesDialog;
	private java.lang.String editMode;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private boolean disableEmailAddress;
	private java.util.List<String> duplicatesGRASS = null;
	private java.util.List<String> duplicatesSTEPS = null;
	private java.util.List<String> duplicatesILA200 = null;
	private java.util.List<String> duplicatesILA500 = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC addressLookupWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.CheckLearner_WSC checkLearner = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.GetLDMenuInfo_WSC getLDMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.GetLearnerDetails_WSC getLearnerDetails = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.SetLearnerDetails_WSC setLearnerDetails = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider titleProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider commercialPremisesProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider residentialPremisesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TITLEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{titleProvider.rowVariable}", "title"},
		{"#{titleProvider.valueBinding}", "#{title.value}"},
		{"#{titleProvider.labelBinding}", "#{title.label}"},
		{"#{titleProvider.array}", "#{LearnerDetailsDefaultviewView.getLDMenuInfo.result.title}"},
	};
		
	private static final String[][] DUPLICATESGRASS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DUPLICATESSTEPS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DUPLICATESILA200_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DUPLICATESILA500_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] COMMERCIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CommercialPremisesProvider.rowType}", "java.lang.String"},
		{"#{CommercialPremisesProvider.rowVariable}", "commercialPremise"},
		{"#{CommercialPremisesProvider.rowIdBinding}", "#{commercialPremise}"},
		{"#{CommercialPremisesProvider.array}", "#{LearnerDetailsDefaultviewView.addressLookupWrapper.result.premises.commercial.commercialPremises}"},
	};
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ResidentialPremisesProvider.rowType}", "java.lang.String"},
		{"#{ResidentialPremisesProvider.rowVariable}", "residentialPremise"},
		{"#{ResidentialPremisesProvider.rowIdBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.array}", "#{LearnerDetailsDefaultviewView.addressLookupWrapper.result.premises.residential.residentialPremises}"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqaLD_WSC fs_triggeradhocqaLD = null;
	private static final String[][] GETLEARNERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerDetails.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerDetails.autoRefresh}", "false"},
		{"#{getLearnerDetails.parameters.getLearnerDetails.learner_id_in}", "#{LearnerDetailsDefaultviewView.learner_id}"},
		{"#{getLearnerDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerDetails.WSD:getLearnerDetails_WSD"},
		{"#{getLearnerDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLearnerDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CHECKLEARNER_PROPERTY_BINDINGS = new String[][] {
		{"#{checkLearner.authCredentials.requiresAuth}", "true"},
		{"#{checkLearner.autoRefresh}", "false"},
		{"#{checkLearner.parameters.checkLearner.learner_id_in}", "#{LearnerDetailsDefaultviewView.learner_id}"},
		{"#{checkLearner.parameters.checkLearner.learner_application_id_in}", "#{LearnerDetailsDefaultviewView.learner_application_id}"},
		{"#{checkLearner.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkLearner.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{checkLearner.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerDetails.WSD:checkLearner_WSD"},
	};
	private static final String[][] GETLDMENUINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getLDMenuInfo.authCredentials.requiresAuth}", "true"},
		{"#{getLDMenuInfo.autoRefresh}", "true"},
		{"#{getLDMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerDetails.WSD:getLDMenuInfo_WSD"},
		{"#{getLDMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLDMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] SETLEARNERDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{setLearnerDetails.authCredentials.requiresAuth}", "true"},
		{"#{setLearnerDetails.autoRefresh}", "false"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerWarnings.grass_checked}", "#{LearnerDetailsDefaultviewView.checkLearner.result.learnerwarnings.GRASSchecked}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerWarnings.steps_checked}", "#{LearnerDetailsDefaultviewView.checkLearner.result.learnerwarnings.STEPSchecked}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerWarnings.ila200_checked}", "#{LearnerDetailsDefaultviewView.checkLearner.result.learnerwarnings.ILA200checked}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerWarnings.ila500_checked}", "#{LearnerDetailsDefaultviewView.checkLearner.result.learnerwarnings.ILA500checked}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.learner_id_in}", "#{LearnerDetailsDefaultviewView.learner_id}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.title_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.title_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.other_title_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.other_title_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.forename_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.forename_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.surname_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.surname_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.dob_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.dob_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.gender_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.gender_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.living_scot_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.living_scot_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.living_away_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.living_away_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.housename_no_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.housename_no_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.address_line1_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.address_line1_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.address_line2_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.address_line2_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.address_line3_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.address_line3_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.address_line4_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.address_line4_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.postcode_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.postcode_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.mailsort_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.mailsort_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.tele_no_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.tele_no_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.email_addr_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.email_addr_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.hold_payments_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.hold_payments_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.hold_letters_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.hold_letters_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.mail_returned_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.mail_returned_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.learner_deceased_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.learner_deceased_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.mobile_tel_no_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.mobile_tel_no_out}"},
		{"#{setLearnerDetails.parameters.setLearnerDetails.learnerDetails.ni_no_in}", "#{LearnerDetailsDefaultviewView.getLearnerDetails.result.learnerDetails.ni_no_out}"},
		{"#{setLearnerDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerDetails.WSD:setLearnerDetails_WSD"},
		{"#{setLearnerDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setLearnerDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{addressLookupWrapper.authCredentials.requiresAuth}", "true"},
		{"#{addressLookupWrapper.autoRefresh}", "false"},
		{"#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:addressLookupWrapper_WSD"},
		{"#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	private static final String[][] FS_TRIGGERADHOCQALD_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_triggeradhocqaLD.authCredentials.requiresAuth}", "true"},
		{"#{fs_triggeradhocqaLD.parameters.fs_triggeradhocqainput.referenceID}", "#{LearnerDetailsDefaultviewView.learner_id}"},
		{"#{fs_triggeradhocqaLD.parameters.fs_triggeradhocqainput.qaType}", "LEARNER"},
		{"#{fs_triggeradhocqaLD.parameters.fs_triggeradhocqainput.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{fs_triggeradhocqaLD.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:GenerateAdHocQA"},
		{"#{fs_triggeradhocqaLD.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{fs_triggeradhocqaLD.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.getdeathofstudentdetails_wsd.GetDeathofStudentDetails_WSC getDeathofStudentDetails = null;
	private static final String[][] GETDEATHOFSTUDENTDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getDeathofStudentDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getDeathofStudentDetails.authCredentials.requiresAuth}", "true"},
		{"#{getDeathofStudentDetails.autoRefresh}", "false"},
		{"#{getDeathofStudentDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerDetails.WSD:getDeathofStudentDetails_WSD"},
		{"#{getDeathofStudentDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDeathofStudentDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDeathofStudentDetails.parameters.getDeathofStudentDetails.learner_application_id_in}", "#{LearnerDetailsDefaultviewView.learner_application_id}"},
	};
	private transient com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.SetHandleWithdrawal_WSC setHandleWithdrawal = null;
	private static final String[][] SETHANDLEWITHDRAWAL_PROPERTY_BINDINGS = new String[][] {
		{"#{setHandleWithdrawal.authCredentials.authenticationMethod}", "1"},
		{"#{setHandleWithdrawal.authCredentials.requiresAuth}", "true"},
		{"#{setHandleWithdrawal.autoRefresh}", "false"},
		{"#{setHandleWithdrawal.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerDetails.WSD:setHandleWithdrawal_WSD"},
		{"#{setHandleWithdrawal.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setHandleWithdrawal.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setHandleWithdrawal.parameters.setHandleWithdrawal.learner_application_id_in}", "#{LearnerDetailsDefaultviewView.learner_application_id}"},
		{"#{setHandleWithdrawal.parameters.setHandleWithdrawal.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setHandleWithdrawal.parameters.setHandleWithdrawal.withdrawal_date_in}", "#{LearnerDetailsDefaultviewView.dec_studentDateInput.value}"},
	};


	
	/*********************************************************************************************
	 private static final String[][] ACQUIREADDRESSSTEP1_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ACQUIREADDRESSSTEP2_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ACQUIRECOMMERCIALADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	
	private static final String[][] GRASSDUPLICATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{GrassDuplicatesProvider.rowType}", "java.lang.String"},
		{"#{GrassDuplicatesProvider.rowVariable}", "GRASS"},
		{"#{GrassDuplicatesProvider.array}", "#{LearnerDetailsDefaultviewView.checkLearner.result.learnerduplicates.GRASS}"},
	};
	private static final String[][] CANCELACQUIREADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SAVE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CHECKLEARNERDUPLICATES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] FS_TRIGGERADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_triggeradhocqa.authCredentials.requiresAuth}", "true"},
		{"#{fs_triggeradhocqa.autoRefresh}", "false"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.referenceID}", "#{LearnerDetailsDefaultviewView.learnerDetails.learner_id}"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.qaType}", "LEARNER"},
	};
	
	 private static final String[][] FS_TRIGGERADHOCQA_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{Fs_triggeradhocqa_WSC.authCredentials.authenticationMethod}", "1"},
		{"#{Fs_triggeradhocqa_WSC.authCredentials.requiresAuth}", "true"},
	};***********************************************************************************************/
	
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

	public com.webmethods.caf.learnerdetails.LearnerDetails getLearnerDetails()  {
		if (learnerDetails == null) {
		    learnerDetails = (com.webmethods.caf.learnerdetails.LearnerDetails)resolveExpression("#{LearnerDetails}");
		}
		return learnerDetails;
	}

	public String cleanIsReturnString(String inString) {
		// Firstly find and replace non printing characters : ASCII 0-31
		int i = inString.length();
		int j = 0;
		while (j < i) {
			int asciiVal = (int) inString.charAt(j);
			if (asciiVal >= 0 && asciiVal <= 31) {
				if (j == 0) {
					// If its the first character : do not simply drop as this
					// will change the length of the string
					inString = " " + inString.substring(1);
				} else if (j == i - 1) {
					// If its the last character : do not simply drop as this
					// will change the length of the string
					inString = inString.substring(0, i - 1) + " ";
				} else {
					// If its any other character
					inString = inString.substring(0, j) + " "
							+ inString.substring(j + 1);
				}
			}
			j++;
		}

		// Replace problem characters
		// Do this one first so you don't replace the & in the entity references
		inString = inString.replace("&", "&amp;");
		inString = inString.replace("'", "&quot;");
		inString = inString.replace("<", "&lt;");
		inString = inString.replace(">", "&gt;");
		inString = inString.replace("\"", "&quot;");

		String outString = inString;
		return outString;

	}

	public java.util.List<String> getDuplicatesGRASS()  {
		if (duplicatesGRASS == null) {
			duplicatesGRASS = new java.util.ArrayList<String>();
		}
	
	    resolveDataBinding(DUPLICATESGRASS_PROPERTY_BINDINGS, duplicatesGRASS, "duplicatesGRASS", false, false);
		return duplicatesGRASS;
	}

	public void setDuplicatesGRASS(java.util.List<String> duplicatesGRASS)  {
		this.duplicatesGRASS = duplicatesGRASS;
	}

	public java.util.List<String> getDuplicatesILA200()  {
		if (duplicatesILA200 == null) {
			duplicatesILA200 = new java.util.ArrayList<String>();
		}
	
	    resolveDataBinding(DUPLICATESILA200_PROPERTY_BINDINGS, duplicatesILA200, "duplicatesILA200", false, false);
		return duplicatesILA200;
	}

	public void setDuplicatesILA200(java.util.List<String> duplicatesILA200)  {
		this.duplicatesILA200 = duplicatesILA200;
	}

	public java.util.List<String> getDuplicatesILA500()  {
		if (duplicatesILA500 == null) {
			duplicatesILA500 = new java.util.ArrayList<String>();
		}
	
	    resolveDataBinding(DUPLICATESILA500_PROPERTY_BINDINGS, duplicatesILA500, "duplicatesILA500", false, false);
		return duplicatesILA500;
	}

	public void setDuplicatesILA500(java.util.List<String> duplicatesILA500)  {
		this.duplicatesILA500 = duplicatesILA500;
	}

	public java.util.List<String> getDuplicatesSTEPS()  {
		if (duplicatesSTEPS == null) {
			duplicatesSTEPS = new java.util.ArrayList<String>();
		}
	
	    resolveDataBinding(DUPLICATESSTEPS_PROPERTY_BINDINGS, duplicatesSTEPS, "duplicatesSTEPS", false, false);
		return duplicatesSTEPS;
	}

	public void setDuplicatesSTEPS(java.util.List<String> duplicatesSTEPS)  {
		this.duplicatesSTEPS = duplicatesSTEPS;
	}

	public java.lang.String getEditMode()  {
		
		return editMode;
	}

	public void setEditMode(java.lang.String editMode)  {
		this.editMode = editMode;
	}

	/**
	 * Getter method for the control with id='LearnerDetailsForm:errorDialogScript'
	 */
	public javax.faces.component.UIOutput getErrorDialogScript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("LearnerDetailsForm:errorDialogScript");
	}

	public java.lang.String getLearner_application_id()  {
		
		return learner_application_id;
	}

	public void setLearner_application_id(java.lang.String learner_application_id)  {
		this.learner_application_id = learner_application_id;
	}

	public java.lang.String getLearner_id()  {
		
		return learner_id;
	}

	public void setLearner_id(java.lang.String learner_id)  {
		this.learner_id = learner_id;
	}

	public java.lang.Boolean getShowPremisesDialog()  {
		
		return showPremisesDialog;
	}

	public void setShowPremisesDialog(java.lang.Boolean showPremisesDialog)  {
		this.showPremisesDialog = showPremisesDialog;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC getAddressLookupWrapper()  {
		if (addressLookupWrapper == null) {
		    addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC)resolveExpression("#{AddressLookupWrapper}");
		}
	
	    resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.CheckLearner_WSC getCheckLearner()  {
		if (checkLearner == null) {
		    checkLearner = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.checklearner_wsd.CheckLearner_WSC)resolveExpression("#{CheckLearner}");
		}
	
	    resolveDataBinding(CHECKLEARNER_PROPERTY_BINDINGS, checkLearner, "checkLearner", false, false);
		return checkLearner;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.GetLDMenuInfo_WSC getGetLDMenuInfo()  {
		if (getLDMenuInfo == null) {
		    getLDMenuInfo = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getldmenuinfo_wsd.GetLDMenuInfo_WSC)resolveExpression("#{GetLDMenuInfo}");
		}
	
	    resolveDataBinding(GETLDMENUINFO_PROPERTY_BINDINGS, getLDMenuInfo, "getLDMenuInfo", false, false);
		return getLDMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.GetLearnerDetails_WSC getGetLearnerDetails()  {
		if (getLearnerDetails == null) {
		    getLearnerDetails = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.GetLearnerDetails_WSC)resolveExpression("#{GetLearnerDetails}");
		}
	
	    resolveDataBinding(GETLEARNERDETAILS_PROPERTY_BINDINGS, getLearnerDetails, "getLearnerDetails", false, false);
		return getLearnerDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.SetLearnerDetails_WSC getSetLearnerDetails()  {
		if (setLearnerDetails == null) {
		    setLearnerDetails = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.setlearnerdetails_wsd.SetLearnerDetails_WSC)resolveExpression("#{SetLearnerDetails}");
		}
	
	    resolveDataBinding(SETLEARNERDETAILS_PROPERTY_BINDINGS, setLearnerDetails, "setLearnerDetails", false, false);
		return setLearnerDetails;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCommercialPremisesProvider()  {
		if (commercialPremisesProvider == null) {
		    commercialPremisesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CommercialPremisesProvider}");
		}
	
	    resolveDataBinding(COMMERCIALPREMISESPROVIDER_PROPERTY_BINDINGS, commercialPremisesProvider, "commercialPremisesProvider", false, false);
		return commercialPremisesProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getResidentialPremisesProvider()  {
		if (residentialPremisesProvider == null) {
		    residentialPremisesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ResidentialPremisesProvider}");
		}
	
	    resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTitleProvider()  {
		if (titleProvider == null) {
		    titleProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TitleProvider}");
		}
	
	    resolveDataBinding(TITLEPROVIDER_PROPERTY_BINDINGS, titleProvider, "titleProvider", false, false);
		return titleProvider;
	}
	
	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqaLD_WSC getFs_triggeradhocqaLD()  {
		if (fs_triggeradhocqaLD == null) {
		    fs_triggeradhocqaLD = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqaLD_WSC)resolveExpression("#{Fs_triggeradhocqaLD}");
		}
	
	    resolveDataBinding(FS_TRIGGERADHOCQALD_PROPERTY_BINDINGS, fs_triggeradhocqaLD, "fs_triggeradhocqaLD", false, false);
		return fs_triggeradhocqaLD;
	}
	
	public com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.getdeathofstudentdetails_wsd.GetDeathofStudentDetails_WSC getGetDeathofStudentDetails()  {
		if (getDeathofStudentDetails == null) {
		    getDeathofStudentDetails = (com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.getdeathofstudentdetails_wsd.GetDeathofStudentDetails_WSC)resolveExpression("#{GetDeathofStudentDetails}");
		}
	
	    resolveDataBinding(GETDEATHOFSTUDENTDETAILS_PROPERTY_BINDINGS, getDeathofStudentDetails, "getDeathofStudentDetails", false, false);
		return getDeathofStudentDetails;
	}
	
	public com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.SetHandleWithdrawal_WSC getSetHandleWithdrawal()  {
		if (setHandleWithdrawal == null) {
		    setHandleWithdrawal = (com.webmethods.caf.wsclient.steps_pt_ui.learnerdetails.wsd.sethandlewithdrawal_wsd.SetHandleWithdrawal_WSC)resolveExpression("#{SetHandleWithdrawal}");
		}
	
	    resolveDataBinding(SETHANDLEWITHDRAWAL_PROPERTY_BINDINGS, setHandleWithdrawal, "setHandleWithdrawal", false, false);
		return setHandleWithdrawal;
	}

	public String acquireAddressStep1() {
		String postcode = this.getGetLearnerDetails().getResult().getLearnerDetails().getPostcode_out();
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(postcode);
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(null);
		this.getAddressLookupWrapper().refresh();
		this.setShowPremisesDialog(true);
	    return OUTCOME_OK;
	}

	public String acquireAddressStep2() {
		String premise = "";
		if (this.getResidentialPremisesProvider().getCurrentRow() != null) {
			premise = this.getResidentialPremisesProvider().getCurrentRow().toString();
			setSelectedPremise(premise);
		}
		overwriteCurrentAddress();
		this.setShowPremisesDialog(false);
		
		return OUTCOME_OK;
	}

	public String acquireCommercialAddress() {
		String premise = "";
		if (this.getCommercialPremisesProvider().getCurrentRow() != null) {
			premise = this.getCommercialPremisesProvider().getCurrentRow().toString();
			setSelectedPremise(premise);
		}
		overwriteCurrentAddress();
		this.setShowPremisesDialog(false);
		
		return OUTCOME_OK;
	}

	public String cancelAcquireAddress() {
	    this.setShowPremisesDialog(false);
	    
		return OUTCOME_OK;
	}

	public String checkLearnerDuplicates() {
		clearDuplicates();
		this.getCheckLearner().refresh();
		
		if(this.getCheckLearner().getResult().getError_boolean().equals("false")){
		
		    if (this.getCheckLearner().getResult().getLearnerduplicates().getGRASS()!=null){
		
		    	String[] GRASS = this.getCheckLearner().getResult().getLearnerduplicates().getGRASS();	
		    	for(int i = 0; i < GRASS.length; i++){
		    		if(!GRASS[i].equals("")&&!GRASS[i].equals(" ")){ // why not GRASS[i].isEmpty() or "".equals(GRASS[i])??
		    			this.getDuplicatesGRASS().add(GRASS[i]);
		    		}
		    	}
		    }
		    if (this.getCheckLearner().getResult().getLearnerduplicates().getSTEPS()!=null){
		    	String[] STEPS = this.getCheckLearner().getResult().getLearnerduplicates().getSTEPS();
		    	for(int i = 0; i < STEPS.length; i++){
		    		if(!STEPS[i].equals("")&&!STEPS[i].equals(" ")){
		    			this.getDuplicatesSTEPS().add(STEPS[i]);
		    		}
		    	}
		    }
		    if (this.getCheckLearner().getResult().getLearnerduplicates().getILA200()!=null){
		    	String[] ILA200 = this.getCheckLearner().getResult().getLearnerduplicates().getILA200();
		    	for(int i = 0; i < ILA200.length; i++){
		    		if(!ILA200[i].equals("")&&!ILA200[i].equals(" ")){
		    			this.getDuplicatesILA200().add(ILA200[i]);
		    		}
		    	}
		    }
		    if (this.getCheckLearner().getResult().getLearnerduplicates().getILA500()!=null){
		    	String[] ILA500 = this.getCheckLearner().getResult().getLearnerduplicates().getILA500();
		    	for(int i = 0; i < ILA500.length; i++){
		    		if(!ILA500[i].equals("") && !ILA500[i].equals(this.getLearner_id())&&!ILA500[i].equals(" ")){
		    			this.getDuplicatesILA500().add(ILA500[i]);
		    		}
		    	}
		    }
		}
	    return OUTCOME_OK;
	}

	public String confirmSave() {
		StringBuffer sb = new StringBuffer();
		if(this.getSetLearnerDetails().getResult().getError_boolean_out() != null && this.getSetLearnerDetails().getResult().getError_boolean_out().equalsIgnoreCase("false")) {
			
			if (this.getDec_studentDateInput().getDate() != null) { // Student has been withdrawn before saving
				sb.append("saas_Steps_createnewobject('Learner Details','Deceased learner is confirmed.','success');");
			} else {
				sb.append("saas_Steps_createnewobject('Learner Details','Save successful','success');");
			}
			try {
				if(this.getLearnerDetails().getContext() != null && this.getLearnerDetails().getContext().equalsIgnoreCase("ADHOC")) {
					this.getFs_triggeradhocqaLD().refresh();
				}
			} catch (Exception e) {
				log(e);
			}
		}
		confirmationMessage = confirmationMessage + sb.toString();
		
		return OUTCOME_OK;
	}

	public String save() {
	    this.getSetLearnerDetails().refresh();
	    this.getGetLearnerDetails().refresh();
	    this.confirmSave();
	    
		return OUTCOME_OK;
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		resetErrorDialogScript();
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
	    updatePreferences();
	    this.getGetLearnerDetails().refresh();
	    String webUserId = this.getGetLearnerDetails().getResult().getLearnerDetails().getWeb_user_id_out();
	    if (webUserId == null) {
	    	setDisableEmailAddress(false);
	    }
	    else {
	    	setDisableEmailAddress(true);
	    }
	    this.checkServiceErrors();
	}

	private void checkServiceErrors() {
		StringBuffer sb = new StringBuffer();
		
		if(this.getGetLDMenuInfo().getResult().getError_boolean() != null && this.getGetLDMenuInfo().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Details','There has been an error with a service used by this portlet. Service name: GetLDMenuInfo: " + cleanIsReturnString(this.getGetLDMenuInfo().getResult().getError_text()) + "','error');");
			this.getGetLDMenuInfo().getResult().setError_boolean("false");
			this.getGetLDMenuInfo().getResult().setError_text(null);
		}
		if(this.getGetLearnerDetails().getResult().getError_boolean() != null && this.getGetLearnerDetails().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Details','There has been an error with a service used by this portlet. Service name: GetLearnerDetails: " + cleanIsReturnString(this.getGetLearnerDetails().getResult().getError_text()) + "','error');");
			this.getGetLearnerDetails().getResult().setError_boolean("false");
			this.getGetLearnerDetails().getResult().setError_text(null);
		}
		if(this.getSetLearnerDetails().getResult().getError_boolean_out() != null && this.getSetLearnerDetails().getResult().getError_boolean_out().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Details','There has been an error with a service used by this portlet. Service name: SetLearnerDetails: " + cleanIsReturnString(this.getSetLearnerDetails().getResult().getError_text_out()) + "','error');");
			this.getSetLearnerDetails().getResult().setError_boolean_out("false");
			this.getSetLearnerDetails().getResult().setError_text_out(null);
		} else if(this.getSetLearnerDetails().getResult().getError_boolean_out() != null && this.getSetLearnerDetails().getResult().getError_boolean_out().equalsIgnoreCase("false")&& this.getSetLearnerDetails().getResult().getError_text_out() != null) {
			sb.append("saas_Steps_createnewobject('Learner Details','" + cleanIsReturnString(this.getSetLearnerDetails().getResult().getError_text_out()) + "','warning');");
			this.getSetLearnerDetails().getResult().setError_text_out(null);
		}
		if(this.getCheckLearner().getResult().getError_boolean() != null && this.getCheckLearner().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Details','There has been an error with a service used by this portlet. Service name: CheckLearner: " + cleanIsReturnString(this.getCheckLearner().getResult().getError_text()) + "','error');");
			this.getCheckLearner().getResult().setError_boolean("false");
			this.getCheckLearner().getResult().setError_text(null);
		}
		
		errorMessage = errorMessage + sb.toString();
		this.getErrorDialogScript().setValue(confirmationMessage + informationMessage + warningMessage + errorMessage);
	}

	private void clearDuplicates() {
		duplicatesGRASS = null;
		duplicatesSTEPS = null;
		duplicatesILA200 = null;
		duplicatesILA500 = null;
	}

	private String overwriteCurrentAddress() {
		com.webmethods.caf.is.wsclient.steps_pt_ui.learnerdetails.wsd.getlearnerdetails_wsd.LearnerDetailsOut learnerDetails = null;
		learnerDetails = this.getGetLearnerDetails().getResult().getLearnerDetails();
		learnerDetails.setHousename_no_out(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine1());
		learnerDetails.setAddress_line1_out(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine2());
		learnerDetails.setAddress_line2_out(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine3());
		learnerDetails.setAddress_line3_out(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine4());
		learnerDetails.setPostcode_out(this.getAddressLookupWrapper().getResult().getAddress().getPostCode());
		learnerDetails.setMailsort_out(this.getAddressLookupWrapper().getResult().getAddress().getMailsort());
		this.getGetLearnerDetails().getResult().setLearnerDetails(learnerDetails);
		this.getSetLearnerDetails().refresh();
		
		return OUTCOME_OK;
	}

	private String setSelectedPremise(String premise) {
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(premise);
		this.getAddressLookupWrapper().refresh();	    
		return OUTCOME_OK;
	}	
	
	private void resetErrorDialogScript() {
		this.errorMessage = "";
		this.warningMessage = "";
		this.informationMessage = "";
		this.confirmationMessage = "";
		this.getErrorDialogScript().setValue((String)"");
	}

	private String updatePreferences() {
		try	{
			this.setLearner_id(this.getLearnerDetails().getLearner_id());
			this.setLearner_application_id(this.getLearnerDetails().getLearner_appliciation_id());
			this.setEditMode(this.getLearnerDetails().getEditMode());
		}
		catch(Exception e) {
			log(e);
		}
		
		return OUTCOME_OK;
	}

	
	/**
	 * Getter method for the control with id='LearnerDetailsForm:dec_studentDateInput'
	 * {@link #confirmSave()} - used in confirmSave() method
	 */
	public com.webmethods.caf.faces.component.input.DateInput getDec_studentDateInput()  {
		return (com.webmethods.caf.faces.component.input.DateInput)findComponentInRoot("LearnerDetailsForm:dec_studentDateInput");
	}

	/**
	 * Actions deceased student withdrawal process
	 * @return String 
	 */
	public String actionDeathOfStudent() {
		StringBuffer sb = new StringBuffer();
	    this.getSetHandleWithdrawal().refresh();
	    if (getSetHandleWithdrawal().getResult().getError_boolean() != null && getSetHandleWithdrawal().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    	this.save();
	    } else {
	    	sb.append("saas_Steps_createnewobject('Learner Details','There has been an error with a service used by this portlet. Service name: Withdraw Student: " + cleanIsReturnString(this.getSetHandleWithdrawal().getResult().getError_text()) + "','error');");
	    	errorMessage = errorMessage + sb.toString();
	    }
	    
		return OUTCOME_OK;
	}

	public boolean getDisableEmailAddress()  {
		
		return disableEmailAddress;
	}

	public void setDisableEmailAddress(boolean disableEmailAddress)  {
		this.disableEmailAddress = disableEmailAddress;
	}

	

	

	
	
}