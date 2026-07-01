/**
 * 
 */
package com.webmethods.caf.learnerregistration;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import java.util.Date;
import java.util.Iterator;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * @author Paddy
 *
 */

public class LearnerRegistrationDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.learnerregistration.LearnerRegistration learnerRegistration = null;
	private java.lang.Boolean isNewLearner;
	private java.lang.Boolean showPremisesDialog;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.addresslookupwrapper_wsd.AddressLookupLR_WSC addressLookupWrapperLR = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getcurrentsession_wsd.GetCurrentSession_WSC getCurrentSession = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlamenuinforeg_wsd.GetLAMenuInfoReg_WSC getLAMenuInfoReg = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getldmenuinforeg_wsd.GetLDMenuInfoReg_WSC getLDMenuInfoReg = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.GetLnrDetsReg_WSC getLearnerDetailsReg = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner_WSC registerLearner = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider residentialPremisesProviderReg = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider titleProvider_Reg = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider learningProviderDDProviderReg = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseLevelDDProviderReg = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseTypeDDProviderReg = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider statusDDProviderReg = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider rejectDDProviderReg = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TITLEPROVIDER_REG_PROPERTY_BINDINGS = new String[][] {
		{"#{titleProvider_Reg.rowVariable}", "title"},
		{"#{titleProvider_Reg.valueBinding}", "#{title.value}"},
		{"#{titleProvider_Reg.labelBinding}", "#{title.label}"},
		{"#{titleProvider_Reg.array}", "#{LearnerRegistrationDefaultviewView.getLDMenuInfoReg.result.title}"},
	};
	private static final String[][] RESIDENTIALPREMISESPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
		{"#{residentialPremisesProviderReg.rowType}", "java.lang.String"},
		{"#{residentialPremisesProviderReg.rowVariable}", "residentialPremise"},
		{"#{residentialPremisesProviderReg.rowIdBinding}", "#{residentialPremise}"},
		{"#{residentialPremisesProviderReg.array}", "#{LearnerRegistrationDefaultviewView.addressLookupWrapperLR.result.premises.residential.residentialPremises}"},
	};
	private static final String[][] COURSELEVELDDPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
		{"#{courseLevelDDProviderReg.rowVariable}", "courseLevelDD"},
		{"#{courseLevelDDProviderReg.valueBinding}", "#{courseLevelDD.value}"},
		{"#{courseLevelDDProviderReg.labelBinding}", "#{courseLevelDD.label}"},
		{"#{courseLevelDDProviderReg.array}", "#{LearnerRegistrationDefaultviewView.getLAMenuInfoReg.result.courseLevelDD}"},
	};
	private static final String[][] COURSETYPEDDPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
		{"#{courseTypeDDProviderReg.rowVariable}", "courseTypeDD"},
		{"#{courseTypeDDProviderReg.valueBinding}", "#{courseTypeDD.value}"},
		{"#{courseTypeDDProviderReg.labelBinding}", "#{courseTypeDD.label}"},
		{"#{courseTypeDDProviderReg.array}", "#{LearnerRegistrationDefaultviewView.getLAMenuInfoReg.result.courseTypeDD}"},
	};
	private static final String[][] LEARNINGPROVIDERDDPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
		{"#{learningProviderDDProviderReg.rowVariable}", "learningProviderDD"},
		{"#{learningProviderDDProviderReg.valueBinding}", "#{learningProviderDD.value}"},
		{"#{learningProviderDDProviderReg.labelBinding}", "#{learningProviderDD.label}"},
		{"#{learningProviderDDProviderReg.array}", "#{LearnerRegistrationDefaultviewView.getLAMenuInfoReg.result.learningProviderDD}"},
	};
	private static final String[][] REJECTDDPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
		{"#{rejectDDProviderReg.rowVariable}", "rejectDD"},
		{"#{rejectDDProviderReg.valueBinding}", "#{rejectDD.value}"},
		{"#{rejectDDProviderReg.labelBinding}", "#{rejectDD.label}"},
		{"#{rejectDDProviderReg.array}", "#{LearnerRegistrationDefaultviewView.getLAMenuInfoReg.result.rejectDD}"},
	};
	private static final String[][] STATUSDDPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
		{"#{statusDDProviderReg.rowVariable}", "statusDD"},
		{"#{statusDDProviderReg.valueBinding}", "#{statusDD.value}"},
		{"#{statusDDProviderReg.labelBinding}", "#{statusDD.label}"},
		{"#{statusDDProviderReg.array}", "#{LearnerRegistrationDefaultviewView.getLAMenuInfoReg.result.statusDD}"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.GetSess_WSC getAvailableLearnerSessions = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availableSessionsProvider = null;
	private static final String[][] AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AvailableSessionsProvider.rowVariable}", "availableSession"},
		{"#{AvailableSessionsProvider.valueBinding}", "#{availableSession}"},
		{"#{AvailableSessionsProvider.labelBinding}", "#{availableSession}"},
		{"#{AvailableSessionsProvider.array}", "#{LearnerRegistrationDefaultviewView.getAvailableLearnerSessions.result.availableSessions}"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.GetGeneratedRef_WSC getGeneratedReference = null;
	private static final String[][] ADDRESSLOOKUPWRAPPERLR_PROPERTY_BINDINGS = new String[][] {
		{"#{addressLookupWrapperLR.authCredentials.requiresAuth}", "true"},
		{"#{addressLookupWrapperLR.autoRefresh}", "false"},
		{"#{addressLookupWrapperLR.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:addressLookupWrapper_WSD"},
		{"#{addressLookupWrapperLR.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addressLookupWrapperLR.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETCURRENTSESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{getCurrentSession.authCredentials.requiresAuth}", "true"},
		{"#{getCurrentSession.autoRefresh}", "true"},
		{"#{getCurrentSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:getCurrentSession_WSD"},
		{"#{getCurrentSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCurrentSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLAMENUINFOREG_PROPERTY_BINDINGS = new String[][] {
		{"#{getLAMenuInfoReg.authCredentials.requiresAuth}", "true"},
		{"#{getLAMenuInfoReg.autoRefresh}", "true"},
		{"#{getLAMenuInfoReg.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:getLAMenuInfoReg_WSD"},
		{"#{getLAMenuInfoReg.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLAMenuInfoReg.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLDMENUINFOREG_PROPERTY_BINDINGS = new String[][] {
		{"#{getLDMenuInfoReg.authCredentials.requiresAuth}", "true"},
		{"#{getLDMenuInfoReg.autoRefresh}", "true"},
		{"#{getLDMenuInfoReg.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:getLDMenuInfoReg_WSD"},
		{"#{getLDMenuInfoReg.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLDMenuInfoReg.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLEARNERDETAILSREG_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerDetailsReg.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerDetailsReg.autoRefresh}", "false"},
		{"#{getLearnerDetailsReg.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:getLearnerDetailsReg_WSD"},
		{"#{getLearnerDetailsReg.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLearnerDetailsReg.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] REGISTERLEARNER_PROPERTY_BINDINGS = new String[][] {
		{"#{registerLearner.parameters.registerLearner.learnerDetails.learner_id_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.parameters.getLearnerDetails.learner_id_in}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.title_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.title_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.other_title_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.other_title_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.forename_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.forename_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.surname_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.surname_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.dob_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.dob_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.gender_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.gender_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.living_scot_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.living_scot_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.living_away_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.living_away_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.housename_no_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.housename_no_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.address_line1_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.address_line1_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.address_line2_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.address_line2_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.address_line3_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.address_line3_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.address_line4_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.address_line4_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.postcode_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.postcode_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.tele_no_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.tele_no_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.email_addr_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.email_addr_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.hold_payments_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.hold_payments_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.hold_letters_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.hold_letters_out}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.mail_returned_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.mail_returned_out}"},
		{"#{registerLearner.parameters.registerLearner.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{registerLearner.parameters.registerLearner.learnerCourse.session_year_in}", "#{LearnerRegistrationDefaultviewView.getCurrentSession.result.currentSession}"},
		{"#{registerLearner.parameters.registerLearner.learnerDetails.mailsort_in}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.result.learnerDetails.mailsort_out}"},
		{"#{registerLearner.autoRefresh}", "false"},
		{"#{registerLearner.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:RegisterLearner_WSD"},
		{"#{registerLearner.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{registerLearner.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETAVAILABLELEARNERSESSIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAvailableLearnerSessions.authCredentials.requiresAuth}", "true"},
		{"#{getAvailableLearnerSessions.autoRefresh}", "true"},
		{"#{getAvailableLearnerSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAvailableLearnerSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAvailableLearnerSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:getAvailableLearnerSessions_WSD"},
	};
	private static final String[][] GETGENERATEDREFERENCE_PROPERTY_BINDINGS = new String[][] {
		{"#{getGeneratedReference.authCredentials.requiresAuth}", "true"},
		{"#{getGeneratedReference.autoRefresh}", "false"},
		{"#{getGeneratedReference.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:getGeneratedReference_WSD"},
		{"#{getGeneratedReference.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getGeneratedReference.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.fs_insertfullrecordwrapper_wsd.Insertfullrecordwrapper insertfullrecordwrapper = null;
	private static final String[][] INSERTFULLRECORDWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{insertfullrecordwrapper.authCredentials.authenticationMethod}", "1"},
		{"#{insertfullrecordwrapper.authCredentials.requiresAuth}", "true"},
		{"#{insertfullrecordwrapper.autoRefresh}", "false"},
		{"#{insertfullrecordwrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertfullrecordwrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertfullrecordwrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerRegistration.WSD:FS_insertFullRecordWrapper_WSD"},
		{"#{insertfullrecordwrapper.parameters.fs_insertfullrecordwrapper.FS_insertFullRecordWrapper.learnerId}", "#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.parameters.getLearnerDetails.learner_id_in}"},
	};
	
	
	
	
	
	
	
	
	
	
	/*********************************************************************************************************************************************	
	 * private static final String[][] CAPTURELEARNER_PROPERTY_BINDINGS = new String[][] {
		};
		private static final String[][] CLEARFORM_PROPERTY_BINDINGS = new String[][] {
		};
		private static final String[][] SEARCHLEARNER_PROPERTY_BINDINGS = new String[][] {
			{"#{LearnerRegistrationDefaultviewView.getLearnerDetailsReg.refresh}", null},
		};
		private static final String[][] COMMERCIALPREMISESPROVIDERREG_PROPERTY_BINDINGS = new String[][] {
			{"#{CommercialPremisesProviderReg.rowType}", "java.lang.String"},
			{"#{CommercialPremisesProviderReg.rowVariable}", "commercialPremise"},
			{"#{CommercialPremisesProviderReg.rowIdBinding}", "#{commercialPremise}"},
			{"#{CommercialPremisesProviderReg.array}", "#{LearnerRegistrationDefaultviewView.addressLookupWrapperReg.result.premises.commercial.commercialPremises}"},
		};
		private static final String[][] ACQUIREADDRESSSTEP1_PROPERTY_BINDINGS = new String[][] {
		};
		private static final String[][] ACQUIREADDRESSSTEP2_PROPERTY_BINDINGS = new String[][] {
		};
		private static final String[][] ADDRESSLOOKUPWRAPPERREG_PROPERTY_BINDINGS = new String[][] {
			{"#{addressLookupWrapperReg.authCredentials.requiresAuth}", "true"},
			{"#{addressLookupWrapperReg.endpointAddress}", "#{LearnerRegistrationDefaultviewView.learnerRegistration.integrationServerURL}#{environment[\"wsclient-addresslookupwrapper\"]}"},
			{"#{addressLookupWrapperReg.useCache}", "false"},
		};
			private static final String[][] GENERATEREFERENCE_PROPERTY_BINDINGS = new String[][] {
		};

	************************************************************************************************************************************************/	

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.learnerregistration.LearnerRegistration getLearnerRegistration()  {
		if (learnerRegistration == null) {
		    learnerRegistration = (com.webmethods.caf.learnerregistration.LearnerRegistration)resolveExpression("#{LearnerRegistration}");
		}
		return learnerRegistration;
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
	 * Getter method for the control with id='LearnerRegistrationForm:dateAppRec'
	 */
	public com.webmethods.caf.faces.component.input.DateInput getDateAppRec()  {
		return (com.webmethods.caf.faces.component.input.DateInput)findComponentInRoot("LearnerRegistrationForm:dateAppRec");
	}

	/**
	 * Getter method for the control with id='LearnerRegistrationForm:errorDialogScript'
	 */
	public javax.faces.component.UIOutput getErrorDialogScript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("LearnerRegistrationForm:errorDialogScript");
	}

	public java.lang.Boolean getIsNewLearner()  {
		
		return isNewLearner;
	}

	public void setIsNewLearner(java.lang.Boolean isNewLearner)  {
		this.isNewLearner = isNewLearner;
	}

	/**
	 * Getter method for the control with id='LearnerRegistrationForm'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlForm getLearnerRegistrationForm()  {
		return (com.webmethods.caf.faces.component.standard.HtmlForm)findComponentInRoot("LearnerRegistrationForm");
	}

	public java.lang.Boolean getShowPremisesDialog()  {
		
		return showPremisesDialog;
	}

	public void setShowPremisesDialog(java.lang.Boolean showPremisesDialog)  {
		this.showPremisesDialog = showPremisesDialog;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.addresslookupwrapper_wsd.AddressLookupLR_WSC getAddressLookupWrapperLR()  {
		if (addressLookupWrapperLR == null) {
		    addressLookupWrapperLR = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.addresslookupwrapper_wsd.AddressLookupLR_WSC)resolveExpression("#{AddressLookupWrapperLR}");
		}
	
	    resolveDataBinding(ADDRESSLOOKUPWRAPPERLR_PROPERTY_BINDINGS, addressLookupWrapperLR, "addressLookupWrapperLR", false, false);
		return addressLookupWrapperLR;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getcurrentsession_wsd.GetCurrentSession_WSC getGetCurrentSession()  {
		if (getCurrentSession == null) {
		    getCurrentSession = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getcurrentsession_wsd.GetCurrentSession_WSC)resolveExpression("#{GetCurrentSession}");
		}
	
	    resolveDataBinding(GETCURRENTSESSION_PROPERTY_BINDINGS, getCurrentSession, "getCurrentSession", false, false);
		return getCurrentSession;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlamenuinforeg_wsd.GetLAMenuInfoReg_WSC getGetLAMenuInfoReg()  {
		if (getLAMenuInfoReg == null) {
		    getLAMenuInfoReg = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlamenuinforeg_wsd.GetLAMenuInfoReg_WSC)resolveExpression("#{GetLAMenuInfoReg}");
		}
	
	    resolveDataBinding(GETLAMENUINFOREG_PROPERTY_BINDINGS, getLAMenuInfoReg, "getLAMenuInfoReg", false, false);
		return getLAMenuInfoReg;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getldmenuinforeg_wsd.GetLDMenuInfoReg_WSC getGetLDMenuInfoReg()  {
		if (getLDMenuInfoReg == null) {
		    getLDMenuInfoReg = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getldmenuinforeg_wsd.GetLDMenuInfoReg_WSC)resolveExpression("#{GetLDMenuInfoReg}");
		}
	
	    resolveDataBinding(GETLDMENUINFOREG_PROPERTY_BINDINGS, getLDMenuInfoReg, "getLDMenuInfoReg", false, false);
		return getLDMenuInfoReg;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.GetLnrDetsReg_WSC getGetLearnerDetailsReg()  {
		if (getLearnerDetailsReg == null) {
		    getLearnerDetailsReg = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.GetLnrDetsReg_WSC)resolveExpression("#{GetLearnerDetailsReg}");
		}
	
	    resolveDataBinding(GETLEARNERDETAILSREG_PROPERTY_BINDINGS, getLearnerDetailsReg, "getLearnerDetailsReg", false, false);
		return getLearnerDetailsReg;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner_WSC getRegisterLearner()  {
		if (registerLearner == null) {
		    registerLearner = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.registerlearner_wsd.RegisterLearner_WSC)resolveExpression("#{RegisterLearner}");
		}
	
	    resolveDataBinding(REGISTERLEARNER_PROPERTY_BINDINGS, registerLearner, "registerLearner", false, false);
		return registerLearner;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseLevelDDProviderReg()  {
		if (courseLevelDDProviderReg == null) {
		    courseLevelDDProviderReg = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CourseLevelDDProviderReg}");
		}
	
	    resolveDataBinding(COURSELEVELDDPROVIDERREG_PROPERTY_BINDINGS, courseLevelDDProviderReg, "courseLevelDDProviderReg", false, false);
		return courseLevelDDProviderReg;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseTypeDDProviderReg()  {
		if (courseTypeDDProviderReg == null) {
		    courseTypeDDProviderReg = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CourseTypeDDProviderReg}");
		}
	
	    resolveDataBinding(COURSETYPEDDPROVIDERREG_PROPERTY_BINDINGS, courseTypeDDProviderReg, "courseTypeDDProviderReg", false, false);
		return courseTypeDDProviderReg;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getRejectDDProviderReg()  {
		if (rejectDDProviderReg == null) {
		    rejectDDProviderReg = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{RejectDDProviderReg}");
		}
	
	    resolveDataBinding(REJECTDDPROVIDERREG_PROPERTY_BINDINGS, rejectDDProviderReg, "rejectDDProviderReg", false, false);
		return rejectDDProviderReg;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStatusDDProviderReg()  {
		if (statusDDProviderReg == null) {
		    statusDDProviderReg = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{StatusDDProviderReg}");
		}
	
	    resolveDataBinding(STATUSDDPROVIDERREG_PROPERTY_BINDINGS, statusDDProviderReg, "statusDDProviderReg", false, false);
		return statusDDProviderReg;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTitleProvider_Reg()  {
		if (titleProvider_Reg == null) {
		    titleProvider_Reg = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TitleProvider_Reg}");
		}
	
	    resolveDataBinding(TITLEPROVIDER_REG_PROPERTY_BINDINGS, titleProvider_Reg, "titleProvider_Reg", false, false);
		return titleProvider_Reg;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getLearningProviderDDProviderReg()  {
		if (learningProviderDDProviderReg == null) {
		    learningProviderDDProviderReg = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{LearningProviderDDProviderReg}");
		}
	
	    resolveDataBinding(LEARNINGPROVIDERDDPROVIDERREG_PROPERTY_BINDINGS, learningProviderDDProviderReg, "learningProviderDDProviderReg", false, false);
		return learningProviderDDProviderReg;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getResidentialPremisesProviderReg()  {
		if (residentialPremisesProviderReg == null) {
		    residentialPremisesProviderReg = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ResidentialPremisesProviderReg}");
		}
	
	    resolveDataBinding(RESIDENTIALPREMISESPROVIDERREG_PROPERTY_BINDINGS, residentialPremisesProviderReg, "residentialPremisesProviderReg", false, false);
		return residentialPremisesProviderReg;
	}

	public String acquireAddressStep1() {
		String postcode = this.getGetLearnerDetailsReg().getResult().getLearnerDetails().getPostcode_out();
		this.getAddressLookupWrapperLR().getParameters().getAddressLookupWrapper().setPostCode(postcode);
		this.getAddressLookupWrapperLR().getParameters().getAddressLookupWrapper().setPremise(null);
		this.getAddressLookupWrapperLR().refresh();
		this.setShowPremisesDialog(true);

		return null;
	}

	public String acquireAddressStep2() {
		//List a =  this.getResidentialPremisesProviderReg().getSelectedRows();
		
		this.getAddressLookupWrapperLR().getParameters().getAddressLookupWrapper().setPremise((String)this.getResidentialPremisesProviderReg().getCurrentRow());
		this.getAddressLookupWrapperLR().refresh();

		//this.processList(a);
		overwriteCurrentAddress();
		this.setShowPremisesDialog(false);
		
		return null;
	}

	public String captureLearner() {
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date dateAppRec = formatter.parse(this.getRegisterLearner().getParameters().getRegisterLearner().getDate_app_rec_in());
			Date todaysDate = formatter.parse(this.getTodaysDate());
			if ( (dateAppRec.before(todaysDate) || dateAppRec.equals(todaysDate))) {
				this.getRegisterLearner().refresh();
				log(this.getRegisterLearner().getParameters().getRegisterLearner().getFull_record_in());
				//if (this.getRegisterLearner().getParameters().getRegisterLearner().getFull_record_in() == "Y") {
				if (this.getRegisterLearner().getParameters().getRegisterLearner().getFull_record_in().equalsIgnoreCase("Y")) {
					log("inside full record wrapper");
					this.getInsertfullrecordwrapper().refresh();
					log(this.getInsertfullrecordwrapper().getParameters().getFs_insertfullrecordwrapper().getFS_insertFullRecordWrapper().getLearnerId());
				}
				if(this.getRegisterLearner().getResult().getError_boolean() != null && this.getRegisterLearner().getResult().getError_boolean().equals("false")){
					this.clearForm();
			    	this.setDateAppRecToday();
			    	this.getGetCurrentSession().refresh();
			    	this.getCurrentSession().setValue(this.getGetCurrentSession().getResult().getCurrentSession());
			    	this.showPremisesDialog = false;
			    	this.isNewLearner = false;
			    	confirmationMessage = "saas_Steps_createnewobject('Learner Registration','Registration successful','success');";
				} else if(this.getRegisterLearner().getResult().getError_boolean() != null && this.getRegisterLearner().getResult().getError_boolean().equals("true")){
					errorMessage = "saas_Steps_createnewobject('Learner Registration','Registration unsuccessful " + this.cleanIsReturnString(this.getRegisterLearner().getResult().getError_text()) + "','error');";
				}
			} else {
				errorMessage = "saas_Steps_createnewobject('Learner Registration','Registration unsuccessful, the Date of Application Receipt cannot be in the future','error');";
			}
		} catch (ParseException e) {
			log(e);
		}
		
	    
		return null;
	}

	public String clearForm() {
		
		recursiveReset(getLearnerRegistrationForm());
		try {
			this.getLearnerRegistration().setLearner_id(null);
		} catch (Exception e) {
			log(e);
		}
		
		return null;
	}

	public String searchLearner() {
		this.getGetLearnerDetailsReg().refresh();
	    try {
	    	this.getLearnerRegistration().setLearner_id((String)this.getLearnerIDInput().getValue());
	    } catch (Exception e) {
	    	log(e);
	    }
		return null;
	}

	/**
	 * Validator for the control with id='dateSignedInput'
	 */
	public void dateSignedInput_validator(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.Object value) {
		Date today = new Date();
	    Date dateSigned = (Date) value;
	    if(dateSigned.after(today)) {
	    	errorMessage = "saas_Steps_createnewobject('Learner Registration','The date signed must not be later that todays date.','error');";
	    	this.getFacesContext().renderResponse();
	    }
	}

	/**
	 * Validator for the control with id='dateEndorsedInput'
	 */
	public void dateEndorsedInput_validator(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.Object value) {
		Date today = new Date();
	    Date dateEndorsed = (Date) value;
	    if(dateEndorsed.after(today)) {
	    	errorMessage = "saas_Steps_createnewobject('Learner Registration','The date endorsed must not be later that todays date.','error');";
	    	this.getFacesContext().renderResponse();
	    }
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetErrorDialogScript();
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.isNewLearner = false;
		this.getGetLDMenuInfoReg().refresh();
	    this.getGetCurrentSession().refresh();
	    this.getGetLAMenuInfoReg().refresh();
	    this.setDateAppRecToday();
	    this.checkServiceErrors();
	}

	private void checkServiceErrors() {
		StringBuffer sb = new StringBuffer();
		
		if(this.getGetLDMenuInfoReg().getResult().getError_boolean() != null && this.getGetLDMenuInfoReg().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Registration','There has been an error with a service used by this portlet. Service name: GetLDMenuInfoReg: " + cleanIsReturnString(this.getGetLDMenuInfoReg().getResult().getError_text()) + "','error');");
			this.getGetLDMenuInfoReg().getResult().setError_boolean("false");
			this.getGetLDMenuInfoReg().getResult().setError_text(null);
		}
		if(this.getGetLAMenuInfoReg().getResult().getError_boolean() != null && this.getGetLAMenuInfoReg().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Registration','There has been an error with a service used by this portlet. Service name: GetLAMenuInfoReg: " + cleanIsReturnString(this.getGetLAMenuInfoReg().getResult().getError_text()) + "','error');");
		}
		if(this.getGetLearnerDetailsReg().getResult().getError_boolean() != null && this.getGetLearnerDetailsReg().getResult().getError_boolean().equalsIgnoreCase("true")) {
			this.isNewLearner = true;
			this.getGetLearnerDetailsReg().getResult().setError_boolean("false");
			this.getGetLearnerDetailsReg().getResult().setError_text(null);
		}
		if(this.getRegisterLearner().getResult().getError_boolean() != null && this.getRegisterLearner().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Registration','There has been an error with a service used by this portlet. Service name: RegisterLearner: " + cleanIsReturnString(this.getRegisterLearner().getResult().getError_text()) + "','error');");
			this.getRegisterLearner().getResult().setError_boolean("false");
			this.getRegisterLearner().getResult().setError_text(null);
			this.getRegisterLearner().getResult().setStatus(null);
		} else if(this.getRegisterLearner().getResult().getError_boolean() != null && this.getRegisterLearner().getResult().getError_boolean().equalsIgnoreCase("false") && this.getRegisterLearner().getResult().getError_text() != null && (!this.getRegisterLearner().getResult().getError_text().equals(""))) {
			sb.append("saas_Steps_createnewobject('Learner Registration','" + cleanIsReturnString(this.getRegisterLearner().getResult().getError_text()) + "','warning');");
			this.getRegisterLearner().getResult().setError_text(null);
			this.getRegisterLearner().getResult().setStatus(null);
		}
		errorMessage = errorMessage + sb.toString();

		this.getErrorDialogScript().setValue((String) errorMessage + warningMessage + informationMessage + confirmationMessage);
		errorMessage = "";
		warningMessage = "";
		informationMessage = "";
		confirmationMessage = "";
	}

	private void resetErrorDialogScript() {
		this.getErrorDialogScript().setValue((String)"");
	}

	private String overwriteCurrentAddress()
	{
		com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getlearnerdetailsreg_wsd.LearnerDetailsOut learnerDetails = null;
		learnerDetails = this.getGetLearnerDetailsReg().getResult().getLearnerDetails();
		learnerDetails.setHousename_no_out(this.getAddressLookupWrapperLR().getResult().getAddress().getAddressLine1());
		//log("getAddressLookupWrapperLR().getResult().getAddress().getAddressLine1()-----"+getAddressLookupWrapperLR().getResult().getAddress().getAddressLine1());
		learnerDetails.setAddress_line1_out(this.getAddressLookupWrapperLR().getResult().getAddress().getAddressLine2());
		learnerDetails.setAddress_line2_out(this.getAddressLookupWrapperLR().getResult().getAddress().getAddressLine3());
		learnerDetails.setAddress_line3_out(this.getAddressLookupWrapperLR().getResult().getAddress().getAddressLine4());
		learnerDetails.setPostcode_out(this.getAddressLookupWrapperLR().getResult().getAddress().getPostCode());
		learnerDetails.setMailsort_out(this.getAddressLookupWrapperLR().getResult().getAddress().getMailsort());
		this.getGetLearnerDetailsReg().getResult().setLearnerDetails(learnerDetails);
		
		return null;
	}

/*	
 * NOT USED 22/02/2018
 * private String processList(List a)
	{
		String premise = null;
		if (a.iterator().hasNext())
		{
			premise = a.iterator().next().toString();
			//log("premizse----"+premise);
		}
		this.getAddressLookupWrapperLR().getParameters().getAddressLookupWrapper().setPremise(premise);
		this.getAddressLookupWrapperLR().refresh();
	    
		return null;
	}*/

	private void setDateAppRecToday() {
	    this.getDateAppRec().setValue(getTodaysDate());
	}

	/*
	 * Iterates through all the controls and resets their values to an empty string
	 */
	private void recursiveReset(javax.faces.component.UIComponent parent) {
		Iterator<UIComponent> children = parent.getChildren().iterator();
		while (children.hasNext()) {
			UIComponent comp = children.next();
			if (comp instanceof UIInput) {
				((UIInput) comp).setValue("");
			} else {
				recursiveReset(comp);
			}
		}
	}
	
	private String getTodaysDate() {
		Date today = new Date();
	    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
	    return formatter.format(today);
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.GetSess_WSC getGetAvailableLearnerSessions()  {
		if (getAvailableLearnerSessions == null) {
		    getAvailableLearnerSessions = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.getavailablelearnersessions_wsd.GetSess_WSC)resolveExpression("#{GetAvailableLearnerSessions}");
		}
	
	    resolveDataBinding(GETAVAILABLELEARNERSESSIONS_PROPERTY_BINDINGS, getAvailableLearnerSessions, "getAvailableLearnerSessions", false, false);
		return getAvailableLearnerSessions;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailableSessionsProvider()  {
		if (availableSessionsProvider == null) {
		    availableSessionsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AvailableSessionsProvider}");
		}
	
	    resolveDataBinding(AVAILABLESESSIONSPROVIDER_PROPERTY_BINDINGS, availableSessionsProvider, "availableSessionsProvider", false, false);
		return availableSessionsProvider;
	}

	/**
	 * Getter method for the control with id='LearnerRegistrationForm:currentSession'
	 */
	public com.webmethods.caf.faces.component.select.html.HtmlSelectOne getCurrentSession()  {
		return (com.webmethods.caf.faces.component.select.html.HtmlSelectOne)findComponentInRoot("LearnerRegistrationForm:currentSession");
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.GetGeneratedRef_WSC getGetGeneratedReference()  {
		if (getGeneratedReference == null) {
		    getGeneratedReference = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.getgeneratedreference_wsd.GetGeneratedRef_WSC)resolveExpression("#{GetGeneratedReference}");
		}
	
	    resolveDataBinding(GETGENERATEDREFERENCE_PROPERTY_BINDINGS, getGeneratedReference, "getGeneratedReference", false, false);
		return getGeneratedReference;
	}

	public String generateReference() {
	    this.getGetGeneratedReference().refresh();
	    if(this.getGetGeneratedReference().getResult().getError_boolean() != null && this.getGetGeneratedReference().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    	this.getLearnerIDInput().setValue(this.getGetGeneratedReference().getResult().getGeneratedReference());
	    }
	    
		return null;
	}

	/**
	 * Getter method for the control with id='LearnerRegistrationForm:learnerIDInput'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputText getLearnerIDInput()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputText)findComponentInRoot("LearnerRegistrationForm:learnerIDInput");
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.fs_insertfullrecordwrapper_wsd.Insertfullrecordwrapper getInsertfullrecordwrapper()  {
		if (insertfullrecordwrapper == null) {
		    insertfullrecordwrapper = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerregistration.wsd.fs_insertfullrecordwrapper_wsd.Insertfullrecordwrapper)resolveExpression("#{insertfullrecordwrapper}");
		}
	
	    resolveDataBinding(INSERTFULLRECORDWRAPPER_PROPERTY_BINDINGS, insertfullrecordwrapper, "insertfullrecordwrapper", false, false);
		return insertfullrecordwrapper;
	}


}