/**
 * 
 */
package com.webmethods.caf.learnerapplication;

import java.util.Date;

/**
 * @author Paddy
 * 
 */

public class LearnerApplicationDefaultviewView extends
		com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.learnerapplication.LearnerApplication learnerApplication = null;
	private java.lang.String learnerApplicationId;
	private java.lang.String editMode;
	private java.lang.Boolean showConfirmNAModalDialog;
	private java.lang.Boolean showConfirmWModalDialog;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private Boolean fromCalculate;
	private java.lang.Boolean validationErrors;
	private boolean nonAttendenceDisable=false;
	private boolean feeRequestedDisabled = true;
	private boolean totalAnnualIncomeDisabled = true;
	private boolean displayCredits = false;
	private boolean displayItem = false;
	private boolean displayItemPre2021 = true;
	private java.lang.String onlineApp = "N";
	

	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.performlearnerchecks_wsd.PerformLearnerChecks_WSC performLearnerChecks = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqaLA_WSC fs_triggeradhocqaLA = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.calculate_wsd.Calculate_WSC calculate = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.generateletter_wsd.GenerateLetter_WSC generateLetter = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.GetLAMenuInfo_WSC getLAMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.GetLearnerApp_WSC getLearnerApplication = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.HandleManRecovery_WSC handleManualRecovery = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlenonattendance_wsd.HandleNonAttendance_WSC handleNonAttendance = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.HandleWithdrawal_WSC handleWithdrawal = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.setlearnerapplication_wsd.SetLearnerApp_WSC setLearnerApplication = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlearnername_wsd.GetLearnerName_WSC getLearnerName = null;

	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider statusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider rejectDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider learningProviderDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseTypeDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider courseLevelDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider debtStatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider incomeEvidDDProvider = null;
	
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] REJECTDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{rejectDDProvider.rowVariable}", "rejectDD" },
		{ "#{rejectDDProvider.valueBinding}", "#{rejectDD.value}" },
		{ "#{rejectDDProvider.labelBinding}", "#{rejectDD.label}" },
		{ "#{rejectDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.rejectDD}" }, };
	private static final String[][] STATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{statusDDProvider.rowVariable}", "statusDD" },
		{ "#{statusDDProvider.valueBinding}", "#{statusDD.value}" },
		{ "#{statusDDProvider.labelBinding}", "#{statusDD.label}" },
		{ "#{statusDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.statusDD}" }, };
	private static final String[][] LEARNINGPROVIDERDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{learningProviderDDProvider.rowVariable}", "learningProviderDD" },
		{ "#{learningProviderDDProvider.valueBinding}",	"#{learningProviderDD.value}" },
		{ "#{learningProviderDDProvider.labelBinding}",	"#{learningProviderDD.label}" },
		{ "#{learningProviderDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.learningProviderDD}" }, };
	private static final String[][] COURSETYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{courseTypeDDProvider.rowVariable}", "courseTypeDD" },
		{ "#{courseTypeDDProvider.valueBinding}", "#{courseTypeDD.value}" },
		{ "#{courseTypeDDProvider.labelBinding}", "#{courseTypeDD.label}" },
		{ "#{courseTypeDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.courseTypeDD}" }, };
	private static final String[][] COURSELEVELDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{courseLevelDDProvider.rowVariable}", "courseLevelDD" },
		{ "#{courseLevelDDProvider.valueBinding}", "#{courseLevelDD.value}" },
		{ "#{courseLevelDDProvider.labelBinding}", "#{courseLevelDD.label}" },
		{ "#{courseLevelDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.courseLevelDD}" }, };
	private static final String[][] DEBTSTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{debtStatusDDProvider.rowVariable}", "debtStatusDD" },
		{ "#{debtStatusDDProvider.valueBinding}", "#{debtStatusDD.value}" },
		{ "#{debtStatusDDProvider.labelBinding}", "#{debtStatusDD.label}" },
		{ "#{debtStatusDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.debtStatusDD}" }, };
	private static final String[][] INCOMEEVIDDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{incomeEvidDDProvider.rowVariable}", "incomeEvidDD" },
		{ "#{incomeEvidDDProvider.valueBinding}", "#{incomeEvidDD.value}" },
		{ "#{incomeEvidDDProvider.labelBinding}", "#{incomeEvidDD.label}" },
		{ "#{incomeEvidDDProvider.array}","#{LearnerApplicationDefaultviewView.getLAMenuInfo.result.incomeEvidDD}" }, };

	private static final String[][] MARKWITHDRAWNSTEP2_PROPERTY_BINDINGS = new String[][] {
		{ "#{LearnerApplicationDefaultviewView.handleWithdrawal.refresh}",	null },
		{ "#{LearnerApplicationDefaultviewView.getLAMenuInfo.refresh}",	null },
		{ "#{LearnerApplicationDefaultviewView.getLearnerApplication.refresh}",	null }, };
	
	private static final String[][] GENERATEAWARDNOTICE_PROPERTY_BINDINGS = new String[][] {
		{ "#{LearnerApplicationDefaultviewView.setLearnerApplication.refresh}",	null },
		{ "#{LearnerApplicationDefaultviewView.generateLetter.refresh}",null }, };
	private static final String[][] MARKNONATTENDANCESTEP2_PROPERTY_BINDINGS = new String[][] {
		{ "#{LearnerApplicationDefaultviewView.handleNonAttendance.refresh}", null },
		{ "#{LearnerApplicationDefaultviewView.getLAMenuInfo.refresh}",	null },
		{ "#{LearnerApplicationDefaultviewView.getLearnerApplication.refresh}",	null }, };
	
	private static final String[][] CALCULATE_PROPERTY_BINDINGS = new String[][] {
		{"#{calculate.authCredentials.requiresAuth}", "true"},
		{"#{calculate.autoRefresh}", "false"},
		{"#{calculate.parameters.calculate.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{calculate.parameters.calculate.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{calculate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:calculate_WSD"},
		{"#{calculate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{calculate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GENERATELETTER_PROPERTY_BINDINGS = new String[][] {
		{"#{generateLetter.authCredentials.requiresAuth}", "true"},
		{"#{generateLetter.autoRefresh}", "false"},
		{"#{generateLetter.parameters.generateLetter.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{generateLetter.parameters.generateLetter.application_status_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.application_status_id_out}"},
		{"#{generateLetter.parameters.generateLetter.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{generateLetter.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{generateLetter.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:generateLetter_WSD"},
		{"#{generateLetter.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] GETLAMENUINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getLAMenuInfo.authCredentials.requiresAuth}", "true"},
		{"#{getLAMenuInfo.autoRefresh}", "true"},
		{"#{getLAMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:getLAMenuInfo_WSD"},
		{"#{getLAMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLAMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLEARNERAPPLICATION_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerApplication.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerApplication.autoRefresh}", "true"},
		{"#{getLearnerApplication.parameters.getLearnerApplication.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{getLearnerApplication.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:getLearnerApplication_WSD"},
		{"#{getLearnerApplication.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLearnerApplication.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] HANDLEMANUALRECOVERY_PROPERTY_BINDINGS = new String[][] {
		{"#{handleManualRecovery.authCredentials.requiresAuth}", "true"},
		{"#{handleManualRecovery.autoRefresh}", "false"},
		{"#{handleManualRecovery.parameters.handleManualRecovery.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{handleManualRecovery.parameters.handleManualRecovery.debt_status_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.debt_status_out}"},
		{"#{handleManualRecovery.parameters.handleManualRecovery.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{handleManualRecovery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:handleManualRecovery_WSD"},
		{"#{handleManualRecovery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{handleManualRecovery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] HANDLENONATTENDANCE_PROPERTY_BINDINGS = new String[][] {
		{"#{handleNonAttendance.authCredentials.requiresAuth}", "true"},
		{"#{handleNonAttendance.autoRefresh}", "false"},
		{"#{handleNonAttendance.parameters.handleNonAttendance.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{handleNonAttendance.parameters.handleNonAttendance.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{handleNonAttendance.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{handleNonAttendance.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{handleNonAttendance.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:handleNonAttendance_WSD"},
	};
	private static final String[][] HANDLEWITHDRAWAL_PROPERTY_BINDINGS = new String[][] {
		{"#{handleWithdrawal.authCredentials.requiresAuth}", "true"},
		{"#{handleWithdrawal.autoRefresh}", "false"},
		{"#{handleWithdrawal.parameters.handleWithdrawal.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{handleWithdrawal.parameters.handleWithdrawal.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{handleWithdrawal.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:handleWithdrawal_WSD"},
		{"#{handleWithdrawal.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{handleWithdrawal.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETLEARNERAPPLICATION_PROPERTY_BINDINGS = new String[][] {
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.total_annual_income_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.total_annual_income_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.course_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.course_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.course_type_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.course_type_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.provider_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.provider_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.application_status_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.application_status_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.rejection_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.rejection_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.tot_ann_inc_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.tot_ann_inc_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.no_income_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.no_income_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.no_income_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.no_income_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.job_seekers_allowance_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.job_seekers_allowance_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.jsa_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.jsa_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.income_support_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.income_support_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.inc_sup_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.inc_sup_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.incapacity_benefit_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.incapacity_benefit_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.inc_ben_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.inc_ben_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.carers_allowance_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.carers_allowance_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.carers_allowance_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.carers_allowance_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.pension_credit_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.pension_credit_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.pension_credit_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.pension_credit_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.max_child_tax_credit_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.max_child_tax_credit_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.max_child_tc_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.max_child_tc_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.session_year_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.session_year_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.course_title_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.course_title_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.current_course_year_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.current_course_year_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.course_start_date_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.course_start_date_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.course_end_date_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.course_end_date_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.length_of_course_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.length_of_course_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.help_with_fees_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.help_with_fees_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.help_amount_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.help_amount_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.fee_requested_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.fee_requested_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.provider_signature_present_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.provider_signature_present_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.date_endorsed_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.date_endorsed_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.stamped_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.stamped_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.learner_signature_present_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.learner_signature_present_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.date_signed_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.date_signed_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.debt_status_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.debt_status_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.comments_for_award_letter_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.comments_for_award_letter_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.endorsed_by_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.endorsed_by_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.benefits_income_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.benefits_income_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.benefits_income_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.benefits_income_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.credits_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.credits_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.emp_income_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.emp_income_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.emp_income_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.emp_income_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.pension_income_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.pension_income_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.pension_income_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.pension_income_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.self_emp_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.self_emp_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.self_emp_evid_id_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.self_emp_evid_id_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.manual_fee_override_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.manual_fee_override_out}"},
		{"#{setLearnerApplication.parameters.setLearnerApplication.learnerApplication.hold_lp_report_in}", "#{LearnerApplicationDefaultviewView.getLearnerApplication.result.learnerApplication.hold_lp_report_out}"},
		{"#{setLearnerApplication.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:setLearnerApplication_WSD"},
		{"#{setLearnerApplication.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setLearnerApplication.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] PERFORMLEARNERCHECKS_PROPERTY_BINDINGS = new String[][] {
		{"#{performLearnerChecks.authCredentials.requiresAuth}", "true"},
		{"#{performLearnerChecks.autoRefresh}", "false"},
		{"#{performLearnerChecks.parameters.performLearnerChecks.learner_id}", "#{LearnerApplicationDefaultviewView.learnerApplication.learner_id}"},
		{"#{performLearnerChecks.parameters.performLearnerChecks.learner_application_id}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
		{"#{performLearnerChecks.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:performLearnerChecks_WSD"},
		{"#{performLearnerChecks.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{performLearnerChecks.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLEARNERNAME_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerName.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerName.parameters.getLearnerName.learner_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplication.learner_id}"},
		{"#{getLearnerName.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerNavigation.WSD:getLearnerName_WSD"},
		{"#{getLearnerName.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLearnerName.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getpaymenthistory_wsd.GetPaymentHistory_WSC getPaymentHistory = null;
	private static final String[][] GETPAYMENTHISTORY_PROPERTY_BINDINGS = new String[][] {
		{"#{getPaymentHistory.authCredentials.authenticationMethod}", "1"},
		{"#{getPaymentHistory.authCredentials.requiresAuth}", "true"},
		{"#{getPaymentHistory.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:getPaymentHistory_WSD"},
		{"#{getPaymentHistory.autoRefresh}", "false"},
		{"#{getPaymentHistory.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPaymentHistory.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPaymentHistory.parameters.getPaymentHistoryInput.learner_application_id}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider paymentResultProvider = null;
	private static final String[][] PAYMENTRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{PaymentResultProvider.rowType}", "com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getpaymenthistory_wsd.results"},
		{"#{PaymentResultProvider.rowVariable}", "result"},
		{"#{PaymentResultProvider.rowIdBinding}", "#{result.transaction_type}"},
		{"#{PaymentResultProvider.array}", "#{LearnerApplicationDefaultviewView.getPaymentHistory.result}"},
	};
	private transient com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC getDeceasedFlag = null;
	private static final String[][] GETDECEASEDFLAG_PROPERTY_BINDINGS = new String[][] {
		{"#{getDeceasedFlag.authCredentials.authenticationMethod}", "1"},
		{"#{getDeceasedFlag.authCredentials.requiresAuth}", "true"},
		{"#{getDeceasedFlag.autoRefresh}", "false"},
		{"#{getDeceasedFlag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:getDeceasedFlag_WSD"},
		{"#{getDeceasedFlag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDeceasedFlag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDeceasedFlag.parameters.getDeceasedFlag.learner_id}", "#{LearnerApplicationDefaultviewView.learnerApplication.learner_id}"},
	};
	private transient com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.SetDuplicateAwardLetterFlags_WSC setDuplicateAwardLetterFlags = null;
	private static final String[][] SETDUPLICATEAWARDLETTERFLAGS_PROPERTY_BINDINGS = new String[][] {
		{"#{setDuplicateAwardLetterFlags.authCredentials.authenticationMethod}", "1"},
		{"#{setDuplicateAwardLetterFlags.authCredentials.requiresAuth}", "true"},
		{"#{setDuplicateAwardLetterFlags.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerApplication.WSD:setDuplicateAwardLetterFlags_WSD"},
		{"#{setDuplicateAwardLetterFlags.autoRefresh}", "false"},
		{"#{setDuplicateAwardLetterFlags.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setDuplicateAwardLetterFlags.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setDuplicateAwardLetterFlags.parameters.setDuplicateAwardLetterFlags.learner_application_id_in}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
	};
	private static final String[][] FS_TRIGGERADHOCQALA_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_triggeradhocqaLA.authCredentials.requiresAuth}", "true"},
		{"#{fs_triggeradhocqaLA.parameters.fs_triggeradhocqainput.referenceID}", "#{LearnerApplicationDefaultviewView.learnerApplication.learner_id}"},
		{"#{fs_triggeradhocqaLA.parameters.fs_triggeradhocqainput.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{fs_triggeradhocqaLA.parameters.fs_triggeradhocqainput.qaType}", "LEARNER"},
		{"#{fs_triggeradhocqaLA.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:GenerateAdHocQA"},
		{"#{fs_triggeradhocqaLA.parameters.fs_triggeradhocqainput.applicationID}", "#{LearnerApplicationDefaultviewView.learnerApplicationId}"},
	};
	/**
	 * Initialize page
	 */
	
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null,
					"initialize", true, false);
			

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR;
		}
	}
	
	public boolean isNonAttendenceDisable() {
		return nonAttendenceDisable;
	}

	public java.lang.String getEditMode() {
		return editMode;
	}

	public void setEditMode(java.lang.String editMode) {
		this.editMode = editMode;
	}

	public com.webmethods.caf.learnerapplication.LearnerApplication getLearnerApplication() {
		if (learnerApplication == null) {
			learnerApplication = (com.webmethods.caf.learnerapplication.LearnerApplication) resolveExpression("#{LearnerApplication}");
		}
		return learnerApplication;
	}

	public java.lang.String getLearnerApplicationId() {
		return learnerApplicationId;
	}

	public void setLearnerApplicationId(java.lang.String learnerApplicationId) {
		this.learnerApplicationId = learnerApplicationId;
	}

	public java.lang.Boolean getShowConfirmNAModalDialog() {
		return showConfirmNAModalDialog;
	}

	public void setShowConfirmNAModalDialog(java.lang.Boolean showConfirmNAModalDialog) {
		this.showConfirmNAModalDialog = showConfirmNAModalDialog;
	}

	public java.lang.Boolean getShowConfirmWModalDialog() {
		return showConfirmWModalDialog;
	}

	public void setShowConfirmWModalDialog(java.lang.Boolean showConfirmWModalDialog) {
		this.showConfirmWModalDialog = showConfirmWModalDialog;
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

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.calculate_wsd.Calculate_WSC getCalculate()  {
		if (calculate == null) {
		    calculate = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.calculate_wsd.Calculate_WSC)resolveExpression("#{Calculate}");
		}
	    resolveDataBinding(CALCULATE_PROPERTY_BINDINGS, calculate, "calculate", false, false);
		return calculate;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.generateletter_wsd.GenerateLetter_WSC getGenerateLetter()  {
		if (generateLetter == null) {
		    generateLetter = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.generateletter_wsd.GenerateLetter_WSC)resolveExpression("#{GenerateLetter}");
		}
	    resolveDataBinding(GENERATELETTER_PROPERTY_BINDINGS, generateLetter, "generateLetter", false, false);
		return generateLetter;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.GetLAMenuInfo_WSC getGetLAMenuInfo()  {
		if (getLAMenuInfo == null) {
		    getLAMenuInfo = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlamenuinfo_wsd.GetLAMenuInfo_WSC)resolveExpression("#{GetLAMenuInfo}");
		}
	    resolveDataBinding(GETLAMENUINFO_PROPERTY_BINDINGS, getLAMenuInfo, "getLAMenuInfo", false, false);
		return getLAMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.GetLearnerApp_WSC getGetLearnerApplication()  {
		if (getLearnerApplication == null) {
		    getLearnerApplication = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.getlearnerapplication_wsd.GetLearnerApp_WSC)resolveExpression("#{GetLearnerApplication}");
		}
	    resolveDataBinding(GETLEARNERAPPLICATION_PROPERTY_BINDINGS, getLearnerApplication, "getLearnerApplication", false, false);
		return getLearnerApplication;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.HandleManRecovery_WSC getHandleManualRecovery()  {
		if (handleManualRecovery == null) {
		    handleManualRecovery = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlemanualrecovery_wsd.HandleManRecovery_WSC)resolveExpression("#{HandleManualRecovery}");
		}
	    resolveDataBinding(HANDLEMANUALRECOVERY_PROPERTY_BINDINGS, handleManualRecovery, "handleManualRecovery", false, false);
		return handleManualRecovery;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlenonattendance_wsd.HandleNonAttendance_WSC getHandleNonAttendance()  {
		if (handleNonAttendance == null) {
		    handleNonAttendance = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlenonattendance_wsd.HandleNonAttendance_WSC)resolveExpression("#{HandleNonAttendance}");
		}
	    resolveDataBinding(HANDLENONATTENDANCE_PROPERTY_BINDINGS, handleNonAttendance, "handleNonAttendance", false, false);
		return handleNonAttendance;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.HandleWithdrawal_WSC getHandleWithdrawal()  {
		if (handleWithdrawal == null) {
		    handleWithdrawal = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.handlewithdrawal_wsd.HandleWithdrawal_WSC)resolveExpression("#{HandleWithdrawal}");
		}
	    resolveDataBinding(HANDLEWITHDRAWAL_PROPERTY_BINDINGS, handleWithdrawal, "handleWithdrawal", false, false);
		return handleWithdrawal;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.setlearnerapplication_wsd.SetLearnerApp_WSC getSetLearnerApplication()  {
		if (setLearnerApplication == null) {
		    setLearnerApplication = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnerapplication.wsd.setlearnerapplication_wsd.SetLearnerApp_WSC)resolveExpression("#{SetLearnerApplication}");
		}
	    resolveDataBinding(SETLEARNERAPPLICATION_PROPERTY_BINDINGS, setLearnerApplication, "setLearnerApplication", false, false);
		return setLearnerApplication;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseLevelDDProvider() {
		if (courseLevelDDProvider == null) {
			courseLevelDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CourseLevelDDProvider}");
		}
		resolveDataBinding(COURSELEVELDDPROVIDER_PROPERTY_BINDINGS,	courseLevelDDProvider, "courseLevelDDProvider", false, false);
		return courseLevelDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCourseTypeDDProvider() {
		if (courseTypeDDProvider == null) {
			courseTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CourseTypeDDProvider}");
		}
		resolveDataBinding(COURSETYPEDDPROVIDER_PROPERTY_BINDINGS, courseTypeDDProvider, "courseTypeDDProvider", false, false);
		return courseTypeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDebtStatusDDProvider() {
		if (debtStatusDDProvider == null) {
			debtStatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DebtStatusDDProvider}");
		}
		resolveDataBinding(DEBTSTATUSDDPROVIDER_PROPERTY_BINDINGS, debtStatusDDProvider, "debtStatusDDProvider", false, false);
		return debtStatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getIncomeEvidDDProvider() {
		if (incomeEvidDDProvider == null) {
			incomeEvidDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{IncomeEvidDDProvider}");
		}
		resolveDataBinding(INCOMEEVIDDDPROVIDER_PROPERTY_BINDINGS, incomeEvidDDProvider, "incomeEvidDDProvider", false, false);
		return incomeEvidDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getLearningProviderDDProvider() {
		if (learningProviderDDProvider == null) {
			learningProviderDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{LearningProviderDDProvider}");
		}
		resolveDataBinding(LEARNINGPROVIDERDDPROVIDER_PROPERTY_BINDINGS,learningProviderDDProvider, "learningProviderDDProvider",false, false);
		return learningProviderDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getRejectDDProvider() {
		if (rejectDDProvider == null) {
			rejectDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{RejectDDProvider}");
		}
		resolveDataBinding(REJECTDDPROVIDER_PROPERTY_BINDINGS, rejectDDProvider, "rejectDDProvider", false, false);
		return rejectDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStatusDDProvider() {
		if (statusDDProvider == null) {
			statusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{StatusDDProvider}");
		}
		resolveDataBinding(STATUSDDPROVIDER_PROPERTY_BINDINGS, statusDDProvider, "statusDDProvider", false, false);
		return statusDDProvider;
	}
	
	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.performlearnerchecks_wsd.PerformLearnerChecks_WSC getPerformLearnerChecks()  {
		if (performLearnerChecks == null) {
		    performLearnerChecks = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.performlearnerchecks_wsd.PerformLearnerChecks_WSC)resolveExpression("#{PerformLearnerChecks}");
		}
	    resolveDataBinding(PERFORMLEARNERCHECKS_PROPERTY_BINDINGS, performLearnerChecks, "performLearnerChecks", false, false);
		return performLearnerChecks;
	}
	
	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqaLA_WSC getFs_triggeradhocqaLA()  {
		if (fs_triggeradhocqaLA == null) {
		    fs_triggeradhocqaLA = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqaLA_WSC)resolveExpression("#{Fs_triggeradhocqaLA}");
		}
	    resolveDataBinding(FS_TRIGGERADHOCQALA_PROPERTY_BINDINGS, fs_triggeradhocqaLA, "fs_triggeradhocqaLA", false, false);
		return fs_triggeradhocqaLA;
	}
	
	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlearnername_wsd.GetLearnerName_WSC getGetLearnerName()  {
		if (getLearnerName == null) {
		    getLearnerName = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnernavigation.wsd.getlearnername_wsd.GetLearnerName_WSC)resolveExpression("#{GetLearnerName}");
		}
	
	    resolveDataBinding(GETLEARNERNAME_PROPERTY_BINDINGS, getLearnerName, "getLearnerName", false, false);
		return getLearnerName;
	}

	//@SuppressWarnings("deprecation")
	public String calculateLearner() {
		fromCalculate = true;
		String saveSuccess = null;
		//("Learner App Id---in Calculate L---"+this.learnerApplicationId);
		//Defect 173: Save but don't spawn AdHocQA BPM
		saveSuccess = this.saveWithoutAdHocQA();
		
		if (saveSuccess!=null && saveSuccess.equals(OUTCOME_OK)) {
			//Defect 173: Calculate	and then start	AdHocQA BPM	avoiding race condition between calculation and award letter generation
			this.getCalculate().refresh();
			//log("******************Inside Calculate function*******************************"+ saveSuccess);
			
			if (this.getCalculate().getResult().getError_boolean()!= null && this.getCalculate().getResult().getError_boolean().equalsIgnoreCase("false")) {
				confirmationMessage = "saas_Steps_createnewobject('Learner Application','Calculate successful','success');";
			} 
			this.startAdHocQA();			
			this.getGetLearnerApplication().refresh();
		} else {
			log("The SAVE action in Learner Application by user "
					+ this.getFacesContext().getExternalContext().getUserPrincipal().getName()
					+ " failed. Case will not be calculated");
			errorMessage = "saas_Steps_createnewobject('Learner Application','Calculate unsuccessful: There has been an error saving the record','error');";
		}
	
		
		return OUTCOME_OK;
	}

	public String confirmSave() {
		if (this.getSetLearnerApplication().getResult().getError_boolean() != null
				&& this.getSetLearnerApplication().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (!fromCalculate){
	
				confirmationMessage = "saas_Steps_createnewobject('Learner Application','Save successful','success');";
			}
			return OUTCOME_OK;
		}
		else return OUTCOME_ERROR;
	}

	public String markNonAttendanceStep1() {
		
		this.setShowConfirmNAModalDialog(true);
		this.save();
		

		return OUTCOME_OK;
	}

	public String markNonAttendanceStep2() {
		resolveDataBinding(MARKNONATTENDANCESTEP2_PROPERTY_BINDINGS, this,"markNonAttendanceStep2.this", true, false);
		return OUTCOME_OK;
	}

	public String markWithdrawnStep1() {
		this.setShowConfirmWModalDialog(true);
		this.save();
		return OUTCOME_OK;
	}

	public String markWithdrawnStep2() {
		resolveDataBinding(MARKWITHDRAWNSTEP2_PROPERTY_BINDINGS, this,"markWithdrawnStep2.this", true, false);
		return OUTCOME_OK;
	}

	public String generateAwardNotice() {
		resolveDataBinding(GENERATEAWARDNOTICE_PROPERTY_BINDINGS, this,	"generateAwardNotice.this", true, false);
		return OUTCOME_OK;
	}

	public String save() {
		String outcome = this.saveWithoutAdHocQA();
		if(outcome != null && outcome.equals(OUTCOME_OK))
		{
			//Defect 173: Only start the AdHocQA BPM if the save was successful
			
			this.startAdHocQA();	
		}
		
		return OUTCOME_OK;
	}

	/**
	 * Validator for the control with id='dateEndorsedInput'
	 */
	public void dateEndorsedInput_validator(javax.faces.context.FacesContext context,javax.faces.component.UIComponent component, java.lang.Object value) {
		Date today = new Date();
		Date dateEndorsed = (Date) value;
		if (dateEndorsed.after(today)) {
			errorMessage = "saas_Steps_createnewobject('Learner Application','The date endorsed must not be later that todays date.','error');";
			this.getFacesContext().renderResponse();
		}
	}

	/**
	 * Validator for the control with id='dateSignedInput'
	 */
	public void dateSignedInput_validator(javax.faces.context.FacesContext context,javax.faces.component.UIComponent component, java.lang.Object value) {
		Date today = new Date();
		Date dateSigned = (Date) value;
		if (dateSigned.after(today)) {
			errorMessage = "saas_Steps_createnewobject('Learner Application','The date signed must not be later that todays date.','error');";
			this.getFacesContext().renderResponse();
		}
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.setShowConfirmNAModalDialog(false);
		this.setShowConfirmWModalDialog(false);
		this.resetErrorDialogScript();
		this.fromCalculate = false;
		
		
	}

	@Override
	protected void beforeRenderResponse() {
		  super.beforeRenderResponse();

		  try {

		    this.setLearnerApplicationId(this.getLearnerApplication().getLearner_application_id());
		    this.setEditMode(this.getLearnerApplication().getEditMode());

		  } catch (Exception e) {
		    log(e);
		  }
		  this.checkServiceErrors();
		  this.checkValidationErrors();
		  this.getGetLearnerApplication().refresh(); // PTFG Defect 7 update status
		  //Online PTFG Clark Bolan 03/08/2021
		  java.lang.String sessionCode = this.getGetLearnerApplication().getResult().getLearnerApplication().getSession_year_out();
		  int sessionCodeInt = Integer.parseInt(sessionCode);
		  onlineApp = this.getGetLearnerApplication().getResult().getLearnerApplication().getOnline_app_out();
		  if (onlineApp == null) {
		    onlineApp = "N";
		  }
		  try {
		    java.lang.Boolean manualFeeOverride = this.getLearnerApplication.getResult().getLearnerApplication().getManual_fee_override_out();
		    if (sessionCodeInt >= 2021 && manualFeeOverride == false) {
		      setFeeRequestedDisabled(true);
		    } else {
		      setFeeRequestedDisabled(false);
		    }
		  } catch (NumberFormatException ex) {
		    ex.printStackTrace();
		  }
		  if (sessionCodeInt >= 2021) {
		    setTotalAnnualIncomeDisabled(true);
		    setDisplayCredits(false);
		    setDisplayItem(true);
		    if (onlineApp.equalsIgnoreCase("Y")) {

		      setDisplayItemPre2021(false);
		    } else {
		      setDisplayItemPre2021(true);
		    }
		  } else {
		    setTotalAnnualIncomeDisabled(false);
		    setDisplayCredits(true);
		    setDisplayItem(false);
		    setDisplayItemPre2021(true);
		  }
		  this.nonAttendenceDisable = this.getLearnerApplication.getResult().getLearnerApplication().getDate_withdrawn_out() != null ||
		    //this.getLearnerApplication.getResult().getLearnerApplication().isNon_attendance_out()==true;
		    this.getLearnerApplication.getResult().getLearnerApplication().getNon_attendance_out() == true;
		  this.getGetLearnerName().refresh(); // CR 133 get deceased flag to disable/enable duplicate award letter
		  this.getGetPaymentHistory().refresh();
		  this.getPaymentResultProvider().refresh();
		  this.getGetDeceasedFlag().refresh();
		}

	/**
	 * 
	 */
	private void checkValidationErrors() {
		this.getPerformLearnerChecks().refresh();
		com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.performlearnerchecks_wsd.performLearnerChecksResponse result = this.getPerformLearnerChecks().getResult();
		if(!result.isIsAgeValid() || !result.isIsCourseStartValid() || !result.isIsIncomeEvidenceValid() || !result.isIsIncomeValid() || !result.isIsResidencyValid()) {
			this.setValidationErrors(true);
		} else {
			this.setValidationErrors(false);
		}
	}

	private void checkServiceErrors() {
		StringBuffer sb = new StringBuffer();
	
		if (this.getGetLAMenuInfo().getResult().getError_boolean() != null && this.getGetLAMenuInfo().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: GetLAMInfo: " + cleanIsReturnString(this.getGetLAMenuInfo().getResult().getError_text()) + "','error');");
			this.getGetLAMenuInfo().getResult().setError_boolean("false");
			this.getGetLAMenuInfo().getResult().setError_text("");
		}
		if (this.getGetLearnerApplication().getResult().getError_boolean() != null && this.getGetLearnerApplication().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: GetLearnerApplication: " + cleanIsReturnString(this.getGetLearnerApplication().getResult().getError_text()) + "','error');");
			this.getGetLearnerApplication().getResult().setError_boolean("false");
			this.getGetLearnerApplication().getResult().setError_text("");
		}
		if (this.getSetLearnerApplication().getResult().getError_boolean() != null && this.getSetLearnerApplication().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: SetLearnerApplication: " + cleanIsReturnString(this.getSetLearnerApplication().getResult().getError_text()) + "','error');");
			this.getSetLearnerApplication().getResult().setError_boolean("false");
			this.getSetLearnerApplication().getResult().setError_text("");
		} else if (this.getSetLearnerApplication().getResult().getError_boolean() != null && this.getSetLearnerApplication().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getSetLearnerApplication().getResult().getError_text() != null && this.getSetLearnerApplication().getResult().getError_text().length() > 0) {
				sb.append("saas_Steps_createnewobject('Learner Application','" + cleanIsReturnString(this.getSetLearnerApplication().getResult().getError_text()) + "','warning');");
			}
			//this.getCalculate().getResult().setError_text("");
		}
		if (this.getCalculate().getResult().getError_boolean() != null && this.getCalculate().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: Calculate: " + cleanIsReturnString(this.getCalculate().getResult().getError_text()) + "','error');"); //+ ", " + this.getCalculate().getResult().getMessage_out()
			this.getCalculate().getResult().setError_boolean("false");
			this.getCalculate().getResult().setError_text("");
		}
		if (this.getHandleNonAttendance().getResult().getError_boolean() != null && this.getHandleNonAttendance().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: HandleNonAttendance: " + cleanIsReturnString(this.getHandleNonAttendance().getResult().getError_text()) + "','error');");
			this.getHandleNonAttendance().getResult().setError_boolean("false");
			this.getHandleNonAttendance().getResult().setError_text("");
		}
		if (this.getHandleWithdrawal().getResult().getError_boolean() != null && this.getHandleWithdrawal().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: HandleWithdrawal: " + cleanIsReturnString(this.getHandleWithdrawal().getResult().getError_text()) + "','error');");
			this.getHandleWithdrawal().getResult().setError_boolean("false");
			this.getHandleWithdrawal().getResult().setError_text("");
		}
		if (this.getHandleManualRecovery().getResult().getError_boolean() != null && this.getHandleManualRecovery().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: HandleManualRecovery: " + cleanIsReturnString(this.getHandleManualRecovery().getResult().getError_text()) + "','error');");
			this.getHandleManualRecovery().getResult().setError_boolean("false");
			this.getHandleManualRecovery().getResult().setError_text("");
		}
		if (this.getPerformLearnerChecks().getResult().getError_boolean() != null && this.getPerformLearnerChecks().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Learner Application','There has been an error with a service used by this portlet. <br>Service name: GetPerformLearnerChecks: " + cleanIsReturnString(this.getPerformLearnerChecks().getResult().getError_text()) + "','error');");
			this.getPerformLearnerChecks().getResult().setError_boolean("false");
			this.getPerformLearnerChecks().getResult().setError_text("");
		}
	
		errorMessage = errorMessage + sb.toString();
	
		this.getErrorDialogScript().setValue(
				(String) confirmationMessage + informationMessage + warningMessage + errorMessage);
		errorMessage = "";
		warningMessage = "";
		informationMessage = "";
		confirmationMessage = "";
	}

	private void resetErrorDialogScript() {
		this.getErrorDialogScript().setValue((String) "");
	}

	private String saveWithoutAdHocQA()
	{
		//Defect 173: Save but don't start an AdHocQA BPM
		this.getSetLearnerApplication().refresh();
		this.getGetLAMenuInfo().refresh();
		this.getGetLearnerApplication().refresh();
		return this.confirmSave();		
	}

	private void startAdHocQA() {
		
		try {
			if (this.getLearnerApplication().getContext() != null 
					&& this.getLearnerApplication().getContext().equalsIgnoreCase("ADHOC")) {
				this.getFs_triggeradhocqaLA().refresh();
			}
		} catch (Exception e) {
			log(e);
		}
	}

	

	public java.lang.Boolean getValidationErrors()  {
		return validationErrors;
	}

	public void setValidationErrors(java.lang.Boolean validationErrors)  {
		this.validationErrors = validationErrors;
	}


	/**
	 * Getter method for the control with id='LearnerApplicationForm:errorDialogScript'
	 */
	public javax.faces.component.UIOutput getErrorDialogScript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("LearnerApplicationForm:errorDialogScript");
	}

	/**
	 * Getter method for the control with id='LearnerApplicationForm:status_htmlInputHidden'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputHidden getStatus_htmlInputHidden()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputHidden)findComponentInRoot("LearnerApplicationForm:status_htmlInputHidden");
	}

	public com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getpaymenthistory_wsd.GetPaymentHistory_WSC getGetPaymentHistory()  {
		if (getPaymentHistory == null) {
		    getPaymentHistory = (com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getpaymenthistory_wsd.GetPaymentHistory_WSC)resolveExpression("#{GetPaymentHistory}");
		}
	
	    resolveDataBinding(GETPAYMENTHISTORY_PROPERTY_BINDINGS, getPaymentHistory, "getPaymentHistory", false, false);
		return getPaymentHistory;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPaymentResultProvider()  {
		if (paymentResultProvider == null) {
		    paymentResultProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{PaymentResultProvider}");
		}
	
	    resolveDataBinding(PAYMENTRESULTPROVIDER_PROPERTY_BINDINGS, paymentResultProvider, "paymentResultProvider", false, false);
		return paymentResultProvider;
	}

	public com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC getGetDeceasedFlag()  {
		if (getDeceasedFlag == null) {
		    getDeceasedFlag = (com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC)resolveExpression("#{GetDeceasedFlag}");
		}
	
	    resolveDataBinding(GETDECEASEDFLAG_PROPERTY_BINDINGS, getDeceasedFlag, "getDeceasedFlag", false, false);
		return getDeceasedFlag;
	}

	public com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.SetDuplicateAwardLetterFlags_WSC getSetDuplicateAwardLetterFlags()  {
		if (setDuplicateAwardLetterFlags == null) {
		    setDuplicateAwardLetterFlags = (com.webmethods.caf.wsclient.steps_pt_ui.learnerapplication.wsd.setduplicateawardletterflags_wsd.SetDuplicateAwardLetterFlags_WSC)resolveExpression("#{SetDuplicateAwardLetterFlags}");
		}
	
	    resolveDataBinding(SETDUPLICATEAWARDLETTERFLAGS_PROPERTY_BINDINGS, setDuplicateAwardLetterFlags, "setDuplicateAwardLetterFlags", false, false);
		return setDuplicateAwardLetterFlags;
	}

	/**
	 * Action Event Handler for the control with id='button1'
	 */
	public String button1_action() {
		
		this.getSetDuplicateAwardLetterFlags().refresh();
	    
		if (this.getSetDuplicateAwardLetterFlags().getResult().getError_boolean().equals("false")){
	    	confirmationMessage = "saas_Steps_createnewobject('Learner Application','Duplicate requested successfully','success');";
		} 
	    return OUTCOME_OK;
	}

	public boolean getFeeRequestedDisabled()  {
		
		return feeRequestedDisabled;
	}

	public void setFeeRequestedDisabled(boolean feeRequestedDisabled)  {
		this.feeRequestedDisabled = feeRequestedDisabled;
	}
	

	public boolean getTotalAnnualIncomeDisabled()  {
		
		return totalAnnualIncomeDisabled;
	}

	public void setTotalAnnualIncomeDisabled(boolean totalAnnualIncomeDisabled)  {
		this.totalAnnualIncomeDisabled = totalAnnualIncomeDisabled;
	}

	public boolean getDisplayCredits()  {
		
		return displayCredits;
	}

	public void setDisplayCredits(boolean displayCredits)  {
		this.displayCredits = displayCredits;
	}

	public boolean getDisplayItem()  {
		
		return displayItem;
	}

	public void setDisplayItem(boolean displayItem)  {
		this.displayItem = displayItem;
	}

	public boolean getDisplayItemPre2021()  {
		
		return displayItemPre2021;
	}

	public void setDisplayItemPre2021(boolean displayItemPre2021)  {
		this.displayItemPre2021 = displayItemPre2021;
	}
	
	
	
	
	

	
	
	
	
	
}