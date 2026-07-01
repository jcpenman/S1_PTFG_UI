/**
 * 
 */
package com.webmethods.caf.providerrecorddata;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Mike
 *
 */

public class ProviderrecorddataDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.providerrecorddata.Providerrecorddata providerrecorddata = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider statusResultProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider typeResultProvider = null;
	/**
	 * Initialize page
	 */
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private java.lang.String referenceId;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.GrangeChecker_WSC grangeChecker = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqa_WSC fs_triggeradhocqa = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getlastreportdates_wsd.GetLastReportDates_WSC getLastReportDates = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.GetNextPaymentDate_WSC getNextPaymentDate = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getprovider_wsd.GetProviderRecordData_WSC getProviderRecordData = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.GetStatusArray_WSC getStatusArray = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.GetTypeArray_WSC getTypeArray = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.UpdateProviderRecord_WSC updateProviderRecord = null;
	private transient com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.getprovidercontemails_wsd.GetProviderContEmails_WSC getProviderContEmails = null;

		
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] STATUSRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{statusResultProvider.rowVariable}", "result"},
		{"#{statusResultProvider.valueBinding}", "#{result.id}"},
		{"#{statusResultProvider.labelBinding}", "#{result.description}"},
		{"#{statusResultProvider.array}", "#{ProviderrecorddataDefaultviewView.getStatusArray.result.getStatusArrayDoc}"},
	};
	private static final String[][] TYPERESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{typeResultProvider.rowVariable}", "result"},
		{"#{typeResultProvider.valueBinding}", "#{result.id}"},
		{"#{typeResultProvider.labelBinding}", "#{result.description}"},
		{"#{typeResultProvider.array}", "#{ProviderrecorddataDefaultviewView.getTypeArray.result.getTypeArrayDoc}"},
	};
	private static final String[][] FS_TRIGGERADHOCQA_PROPERTY_BINDINGS = new String[][] {
		{"#{fs_triggeradhocqa.authCredentials.requiresAuth}", "true"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.qaType}", "#{ProviderrecorddataDefaultviewView.providerrecorddata.context}"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.referenceID}", "#{ProviderrecorddataDefaultviewView.referenceId}"},
		{"#{fs_triggeradhocqa.parameters.fs_triggeradhocqainput.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{fs_triggeradhocqa.autoRefresh}", "false"},
		{"#{fs_triggeradhocqa.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{fs_triggeradhocqa.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{fs_triggeradhocqa.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:GenerateAdHocQA"},
	};
	private static final String[][] GETLASTREPORTDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{getLastReportDates.authCredentials.requiresAuth}", "true"},
		{"#{getLastReportDates.parameters.getLastReportDates.provider_id_in}", "#{ProviderrecorddataDefaultviewView.referenceId}"},
		{"#{getLastReportDates.autoRefresh}", "true"},
		{"#{getLastReportDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLastReportDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLastReportDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getLastReportDates_WSD"},
	};
	private static final String[][] GETNEXTPAYMENTDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{getNextPaymentDate.authCredentials.requiresAuth}", "true"},
		{"#{getNextPaymentDate.autoRefresh}", "true"},
		{"#{getNextPaymentDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getNextPaymentDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getNextPaymentDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getNextPaymentDate_WSD"},
	};
	private static final String[][] GETPROVIDERRECORDDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getProviderRecordData.authCredentials.requiresAuth}", "true"},
		{"#{getProviderRecordData.parameters.getProviderRecordData.provider_id_in}", "#{ProviderrecorddataDefaultviewView.referenceId}"},
		{"#{getProviderRecordData.autoRefresh}", "true"},
		{"#{getProviderRecordData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProviderRecordData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProviderRecordData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getProvider_WSD"},
	};
	private static final String[][] GETSTATUSARRAY_PROPERTY_BINDINGS = new String[][] {
		{"#{getStatusArray.authCredentials.requiresAuth}", "true"},
		{"#{getStatusArray.autoRefresh}", "true"},
		{"#{getStatusArray.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStatusArray.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStatusArray.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getStatusList_WSD"},
	};
	private static final String[][] GETTYPEARRAY_PROPERTY_BINDINGS = new String[][] {
		{"#{getTypeArray.authCredentials.requiresAuth}", "true"},
		{"#{getTypeArray.autoRefresh}", "true"},
		{"#{getTypeArray.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTypeArray.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getTypeArray.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getTypeList_WSD"},
	};
	private static final String[][] UPDATEPROVIDERRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{updateProviderRecord.authCredentials.requiresAuth}", "true"},
		{"#{updateProviderRecord.autoRefresh}", "false"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_id_in}", "#{ProviderrecorddataDefaultviewView.referenceId}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_name_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_name}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_house_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_house}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_addr_l1_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_addr_l1}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_addr_l2_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_addr_l2}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_addr_l3_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_addr_l3}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_addr_l4_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_addr_l4}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_post_code_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_post_code}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_tel_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_tel_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.provider_fax_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.provider_fax_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.bank_sort_code_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.bank_sort_code}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.bank_account_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.bank_account_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_name_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_name}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_position_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_position}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_house_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_house}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_addr_l1_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_addr_l1}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_addr_l2_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_addr_l2}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_addr_l3_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_addr_l3}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_addr_l4_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_addr_l4}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_post_code_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_post_code}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_tel_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_tel_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_fax_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_fax_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.main_contact_email_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.main_contact_email}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_name_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_name}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_position_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_position}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_house_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_house}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_addr_l1_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_addr_l1}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_addr_l2_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_addr_l2}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_addr_l3_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_addr_l3}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_addr_l4_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_addr_l4}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_post_code_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_post_code}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_tel_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_tel_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_fax_no_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_fax_no}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.fin_contact_email_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.fin_contact_email}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.suspend_payments_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.suspend_payments}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.suspend_letters_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.suspend_letters}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.prov_type_id_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.prov_type_id}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.prov_status_id_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.prov_status_id}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.outstanding_amount_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.outstanding_amount}"},
		{"#{updateProviderRecord.parameters.updateProviderRecord.securezip_password_in}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.securezip_password}"},
		{"#{updateProviderRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateProviderRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateProviderRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:updateProviderRecord_WSD"},
	};
	private static final String[][] GRANGECHECKER_PROPERTY_BINDINGS = new String[][] {
		{"#{grangeChecker.authCredentials.requiresAuth}", "true"},
		{"#{grangeChecker.parameters.grangeChecker.args.sort}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.bank_sort_code}"},
		{"#{grangeChecker.parameters.grangeChecker.args.account}", "#{ProviderrecorddataDefaultviewView.getProviderRecordData.result.getProviderRecordDataDoc.bank_account_no}"},
		{"#{grangeChecker.autoRefresh}", "false"},
		{"#{grangeChecker.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{grangeChecker.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{grangeChecker.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:bankValidation_WSD"},
	};
	
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider providerContEmailsProvider = null;
	private transient com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.UpdateProviderContEmails_WSC updateProviderContEmails = null;
	private transient com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.insertprovidercontemail_wsd.InsertProviderContEmail_WSC insertProviderContEmail = null;
	private transient com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.DeleteProviderContEmail_WSC deleteProviderContEmail = null;
	private static final String[][] PROVIDERCONTEMAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{providerContEmailsProvider.rowType}", "com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.getprovidercontemails_wsd.providerContEmail"},
		{"#{providerContEmailsProvider.rowVariable}", "providerContEmail"},
		{"#{providerContEmailsProvider.rowIdBinding}", "#{providerContEmail.provID}"},
		{"#{providerContEmailsProvider.array}", "#{ProviderrecorddataDefaultviewView.getProviderContEmails.result.providerContEmails}"},
		{"#{providerContEmailsProvider.rowId}", "#{ProviderrecorddataDefaultviewView.providerContEmailsProvider.provID}"},
	};
	private static final String[][] UPDATEPROVIDERCONTEMAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateProviderContEmails.authCredentials.authenticationMethod}", "0"},
		{"#{updateProviderContEmails.authCredentials.requiresAuth}", "true"},
		{"#{updateProviderContEmails.autoRefresh}", "false"},
		{"#{updateProviderContEmails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:updateProviderContEmails_WSD"},
		{"#{updateProviderContEmails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateProviderContEmails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INSERTPROVIDERCONTEMAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{insertProviderContEmail.authCredentials.authenticationMethod}", "0"},
		{"#{insertProviderContEmail.authCredentials.requiresAuth}", "true"},
		{"#{insertProviderContEmail.autoRefresh}", "false"},
		{"#{insertProviderContEmail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:insertProviderContEmail_WSD"},
		{"#{insertProviderContEmail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertProviderContEmail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] DELETEPROVIDERCONTEMAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteProviderContEmail.authCredentials.authenticationMethod}", "0"},
		{"#{deleteProviderContEmail.authCredentials.requiresAuth}", "true"},
		{"#{deleteProviderContEmail.autoRefresh}", "false"},
		{"#{deleteProviderContEmail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:deleteProviderContEmail_WSD"},
		{"#{deleteProviderContEmail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteProviderContEmail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETPROVIDERCONTEMAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getProviderContEmails.authCredentials.authenticationMethod}", "0"},
		{"#{getProviderContEmails.authCredentials.requiresAuth}", "true"},
		{"#{getProviderContEmails.parameters.getProviderContEmails.provIdCode}", "#{ProviderrecorddataDefaultviewView.referenceId}"},
		{"#{getProviderContEmails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getProviderContEmails_WSD"},
		{"#{getProviderContEmails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProviderContEmails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProviderContEmails.autoRefresh}", "true"},
	};
	private transient com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.SendPaymentReports_WSC sendPaymentReports = null;
	private static final String[][] SENDPAYMENTREPORTS_PROPERTY_BINDINGS = new String[][] {
		{"#{sendPaymentReports.authCredentials.authenticationMethod}", "1"},
		{"#{sendPaymentReports.authCredentials.requiresAuth}", "true"},
		{"#{sendPaymentReports.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_PartTime_Interfaces.reports.utilities:sendPaymentReports_WSD"},
		{"#{sendPaymentReports.autoRefresh}", "false"},
		{"#{sendPaymentReports.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{sendPaymentReports.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{sendPaymentReports.socketTimeout}", "360000"},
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
		// Do this one first so you dont replace the & in the entity references
		inString = inString.replace("&", "&amp;");
		inString = inString.replace("'", "&quot;");
		inString = inString.replace("<", "&lt;");
		inString = inString.replace(">", "&gt;");
		inString = inString.replace("\"", "&quot;");

		String outString = inString;
		return outString;

	}

	//Method for standard services
	public String setJavascriptMessage(String errortext)  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("providerdetailsForm:errorscript");
		errorscript.setValue(errortext);
		return OUTCOME_OK;
	}

	public java.lang.String getReferenceId()  {
		
		return referenceId;
	}

	public void setReferenceId(java.lang.String referenceId)  {
		this.referenceId = referenceId;
	}

	

	protected void afterRenderResponse() {
		super.afterRenderResponse();
		// After the response is rendered ..,
		// reset the value of the error script
		resetJavascriptMessage();
		//reset the values of the modal dialog global variables
		confirmationMessage = "";
		informationMessage = "";
		warningMessage = "";
		errorMessage = "";
	
	}

	public String bankValidationAction() {
	    this.getGrangeChecker().refresh();
		return OUTCOME_OK;
	}

	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			this.setReferenceId(this.getProviderrecorddata().getReference_id());
						
		} catch (Exception e) {
			log(e);
		}
		
		@SuppressWarnings("unused")
		String error_status = "false";
		StringBuffer sb = new StringBuffer();

		// GetStatusArray service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.GetStatusArray_WSC b = this.getGetStatusArray();
		if (b != null && b.getResult().getError_boolean() != null && b.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetStatusArrayWSC Error: "
					+ cleanIsReturnString(b.getResult().getError_text()) + "','error');");
			error_status = "true";
			b.getResult().setError_boolean("false");
		}

		// GetTypeArray service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.GetTypeArray_WSC c = this.getGetTypeArray();
		if (c != null && c.getResult().getError_boolean() != null && c.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetTypeArrayWSC Error: "
					+ cleanIsReturnString(c.getResult().getError_text()) + "','error');");
			error_status = "true";
			c.getResult().setError_boolean("false");
		}

		// GetProviderRecordData service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getprovider_wsd.GetProviderRecordData_WSC d = this.getGetProviderRecordData();
		if (d != null && d.getResult().getError_boolean() != null && d.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetProviderRecordDataWSC Error: "
					+ cleanIsReturnString(d.getResult().getError_text()) + "','error');");
			error_status = "true";
			d.getResult().setError_boolean("");
		}

		// GetNextPaymentDate service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.GetNextPaymentDate_WSC e = this.getGetNextPaymentDate();
		if (e != null && e.getResult().getError_boolean() != null && e.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetNextPaymentDateWSC Error: "
					+ cleanIsReturnString(e.getResult().getError_text()) + "','error');");
			error_status = "true";
			e.getResult().setError_boolean("");
		}

		// GetLastReportDates service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getlastreportdates_wsd.GetLastReportDates_WSC f = this.getGetLastReportDates();
		if (f != null && f.getResult().getError_boolean() != null && f.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetLastReportDatesWSC Error: "
					+ cleanIsReturnString(f.getResult().getError_text()) + "','error');");
			error_status = "true";
			f.getResult().setError_boolean("");
		}

		// UpdateProviderRecordData service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.UpdateProviderRecord_WSC g = this.getUpdateProviderRecord();
		if (g != null && g.getResult().getError_boolean() != null && g.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: UpdateProviderRecordDataWSC Error: "
					+ cleanIsReturnString(g.getResult().getError_text()) + "','error');");
			error_status = "true";
			g.getResult().setError_boolean("false");
		}
		
		// Get provider financial reports contact email
		com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.getprovidercontemails_wsd.GetProviderContEmails_WSC h = this.getGetProviderContEmails();
		if (h != null && h.getResult().getError_boolean() != null && h.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetProviderContEmails_WSC Error: "
					+ cleanIsReturnString(h.getResult().getError_text()) + "','error');");
			error_status = "true";
			h.getResult().setError_boolean("false");
		}
		
		// Delete provider financial reports contact email
		com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.DeleteProviderContEmail_WSC i = this.getDeleteProviderContEmail();
		if (i != null && i.getResult().getError_boolean() != null && i.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: DeleteProviderContEmails_WSC Error: "
					+ cleanIsReturnString(i.getResult().getError_text()) + "','error');");
			error_status = "true";
			i.getResult().setError_boolean("false");
		}
		
		// Insert provider financial reports contact email
		com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.insertprovidercontemail_wsd.InsertProviderContEmail_WSC j = this.getInsertProviderContEmail();
		if (j != null && j.getResult().getError_boolean() != null && j.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: InsertProviderContEmails_WSC Error: "
					+ cleanIsReturnString(j.getResult().getError_text()) + "','error');");
			error_status = "true";
			j.getResult().setError_boolean("false");
		}
		
		// Update provider financial reports contact email
		com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.UpdateProviderContEmails_WSC k = this.getUpdateProviderContEmails();
		if (k != null && k.getResult().getError_boolean() != null && k.getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Provider Record','There Has Been An Error With A Service Used By This Portlet. \\nService Name: UpdateProviderContEmails_WSC Error: "
					+ cleanIsReturnString(k.getResult().getError_text()) + "','error');");
			error_status = "true";
			k.getResult().setError_boolean("false");
		}

		// Add error messages built up in string buffer to global variable
		errorMessage = errorMessage + sb.toString();

		// Collect all the modal dialog global strings : confirmation,
		// information, success & error and pass into method to set client side
		// script
		this.setJavascriptMessage(confirmationMessage + informationMessage
				+ warningMessage + errorMessage);

	}

	//Method to reset script block
	public String resetJavascriptMessage()  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("providerdetailsForm:errorscript");
		errorscript.setValue("");
		return OUTCOME_OK;
	}
	
	public String updateProviderAction() {
		
		//In the case of task related views the provider id was not being correctly mapped from
		//the preference so here we are doing this programmatically 
		String provider_id_in = this.getReferenceId();

		this.getUpdateProviderRecord().getParameters().getUpdateProviderRecord().setProvider_id_in(provider_id_in);
		this.getUpdateProviderRecord().refresh();
		this.getGetProviderRecordData().refresh();
		
		//The rest of this method is responsible for starting an instance of the AdHocQA BPM if the portlet
		//is one accessed from a free search rather than a Provider Correspondence task
		String portletContext = null;
		
		try {
			portletContext = this.getProviderrecorddata().getContext();
		} catch (Exception ex) {
			log("Exception thrown in ProviderrecorddataDefaultViewview.updateProviderAction()");
			log(ex.toString());
		}

		if (portletContext != null && portletContext.equals("ADHOC")) {
			String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
			this.getFs_triggeradhocqa().getParameters().getFs_triggeradhocqainput().setQaType("PROVIDER");
			this.getFs_triggeradhocqa().getParameters().getFs_triggeradhocqainput().setUserID(user);
			this.getFs_triggeradhocqa().getParameters().getFs_triggeradhocqainput().setReferenceID(this.getReferenceId());
			this.getFs_triggeradhocqa().refresh();
		}

		return OUTCOME_OK;
	}
	
	public String emailAddressUpdate() {
		// Get user
		String user = com.webmethods.caf.faces.context.ServletFacesContext.getCurrentInstance().getExternalContext().getUserPrincipal().getName();
		// Check if empty OR 9999 (which is inserted in the flow if an empty row is returned)
		if ("".equalsIgnoreCase(getProviderContEmailsProvider().getRowId()) || "9999".equalsIgnoreCase(getProviderContEmailsProvider().getRowId())) {
			log("**********************INSERT " + getProviderContEmailsProvider().getValue("email_address").toString());
			// This is an insert
			getInsertProviderContEmail().getParameters().getInsertProviderContEmail().setProv_code(getReferenceId());
			getInsertProviderContEmail().getParameters().getInsertProviderContEmail().setEmail_address(getProviderContEmailsProvider().getValue("email_address").toString());
			getInsertProviderContEmail().getParameters().getInsertProviderContEmail().setFee_report(getProviderContEmailsProvider().getValue("fee_report").toString());
			getInsertProviderContEmail().getParameters().getInsertProviderContEmail().setStatus_report(getProviderContEmailsProvider().getValue("status_report").toString());
			getInsertProviderContEmail().getParameters().getInsertProviderContEmail().setLast_updated_by(user);
			getInsertProviderContEmail().refresh();
			// If no error continue otherwise error will be set on render response
			if (getInsertProviderContEmail().getResult().getError_boolean().equalsIgnoreCase("false")) {
				// set rowId to new provId primary key from DB
				log("*************************RETURNED " + getInsertProviderContEmail().getResult().getProvId());
				getProviderContEmailsProvider().setValue("provID", getInsertProviderContEmail().getResult().getProvId());
			} 
				
		} else {
			log("*******************UPDATE " + getProviderContEmailsProvider().getValue("email_address").toString());
			// This is an update
			getUpdateProviderContEmails().getParameters().getUpdateProviderContEmails().setProvID(getProviderContEmailsProvider().getValue("provID").toString());
			getUpdateProviderContEmails().getParameters().getUpdateProviderContEmails().setEmailAddress(getProviderContEmailsProvider().getValue("email_address").toString());
			getUpdateProviderContEmails().getParameters().getUpdateProviderContEmails().setFeeReport(getProviderContEmailsProvider().getValue("fee_report").toString());
			getUpdateProviderContEmails().getParameters().getUpdateProviderContEmails().setStatusReport(getProviderContEmailsProvider().getValue("status_report").toString());
			getUpdateProviderContEmails().getParameters().getUpdateProviderContEmails().setLast_updated_by(user);
			getUpdateProviderContEmails().refresh();
		}
		
		getGetProviderContEmails().refresh();
		getProviderContEmailsProvider().refresh();
		
		return OUTCOME_OK;
	}
	
	public String deleteProviderEmail() {
		
		// Get the rowId of the row being deleted from the script block "removeListener" which is set to equal the provId DB key
		String iD = PortalServlet.getCurrentRequest().getParameter("id");
		
		log("**************************DELETE " + iD);
		getDeleteProviderContEmail().getParameters().getDeleteProviderContEmail().setProvID(iD);
		getDeleteProviderContEmail().refresh();
		getGetProviderContEmails().refresh();
		getProviderContEmailsProvider().refresh();
		
		return OUTCOME_OK;
	}
	
	public com.webmethods.caf.providerrecorddata.Providerrecorddata getProviderrecorddata()  {
		if (providerrecorddata == null) {
		    providerrecorddata = (com.webmethods.caf.providerrecorddata.Providerrecorddata)resolveExpression("#{Providerrecorddata}");
		}
		return providerrecorddata;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.GrangeChecker_WSC getGrangeChecker()  {
		if (grangeChecker == null) {
		    grangeChecker = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.bankvalidation_wsd.GrangeChecker_WSC)resolveExpression("#{GrangeChecker}");
		}
	
	    resolveDataBinding(GRANGECHECKER_PROPERTY_BINDINGS, grangeChecker, "grangeChecker", false, false);
		return grangeChecker;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqa_WSC getFs_triggeradhocqa()  {
		if (fs_triggeradhocqa == null) {
		    fs_triggeradhocqa = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.Fs_triggeradhocqa_WSC)resolveExpression("#{Fs_triggeradhocqa}");
		}
	
	    resolveDataBinding(FS_TRIGGERADHOCQA_PROPERTY_BINDINGS, fs_triggeradhocqa, "fs_triggeradhocqa", false, false);
		return fs_triggeradhocqa;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getlastreportdates_wsd.GetLastReportDates_WSC getGetLastReportDates()  {
		if (getLastReportDates == null) {
		    getLastReportDates = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getlastreportdates_wsd.GetLastReportDates_WSC)resolveExpression("#{GetLastReportDates}");
		}
	
	    resolveDataBinding(GETLASTREPORTDATES_PROPERTY_BINDINGS, getLastReportDates, "getLastReportDates", false, false);
		return getLastReportDates;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.GetNextPaymentDate_WSC getGetNextPaymentDate()  {
		if (getNextPaymentDate == null) {
		    getNextPaymentDate = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getnextpaymentdate_wsd.GetNextPaymentDate_WSC)resolveExpression("#{GetNextPaymentDate}");
		}
	
	    resolveDataBinding(GETNEXTPAYMENTDATE_PROPERTY_BINDINGS, getNextPaymentDate, "getNextPaymentDate", false, false);
		return getNextPaymentDate;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getprovider_wsd.GetProviderRecordData_WSC getGetProviderRecordData()  {
		if (getProviderRecordData == null) {
		    getProviderRecordData = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getprovider_wsd.GetProviderRecordData_WSC)resolveExpression("#{GetProviderRecordData}");
		}
	
	    resolveDataBinding(GETPROVIDERRECORDDATA_PROPERTY_BINDINGS, getProviderRecordData, "getProviderRecordData", false, false);
		return getProviderRecordData;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.GetStatusArray_WSC getGetStatusArray()  {
		if (getStatusArray == null) {
		    getStatusArray = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getstatuslist_wsd.GetStatusArray_WSC)resolveExpression("#{GetStatusArray}");
		}
	
	    resolveDataBinding(GETSTATUSARRAY_PROPERTY_BINDINGS, getStatusArray, "getStatusArray", false, false);
		return getStatusArray;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.GetTypeArray_WSC getGetTypeArray()  {
		if (getTypeArray == null) {
		    getTypeArray = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.gettypelist_wsd.GetTypeArray_WSC)resolveExpression("#{GetTypeArray}");
		}
	
	    resolveDataBinding(GETTYPEARRAY_PROPERTY_BINDINGS, getTypeArray, "getTypeArray", false, false);
		return getTypeArray;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.UpdateProviderRecord_WSC getUpdateProviderRecord()  {
		if (updateProviderRecord == null) {
		    updateProviderRecord = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.UpdateProviderRecord_WSC)resolveExpression("#{UpdateProviderRecord}");
		}
	
	    resolveDataBinding(UPDATEPROVIDERRECORD_PROPERTY_BINDINGS, updateProviderRecord, "updateProviderRecord", false, false);
		return updateProviderRecord;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStatusResultProvider()  {
		if (statusResultProvider == null) {
		    statusResultProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{StatusResultProvider}");
		}
	
	    resolveDataBinding(STATUSRESULTPROVIDER_PROPERTY_BINDINGS, statusResultProvider, "statusResultProvider", false, false);
		return statusResultProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTypeResultProvider()  {
		if (typeResultProvider == null) {
		    typeResultProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TypeResultProvider}");
		}
	
	    resolveDataBinding(TYPERESULTPROVIDER_PROPERTY_BINDINGS, typeResultProvider, "typeResultProvider", false, false);
		return typeResultProvider;
	}


	public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.getprovidercontemails_wsd.GetProviderContEmails_WSC getGetProviderContEmails()  {
		if (getProviderContEmails == null) {
		    getProviderContEmails = (com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.getprovidercontemails_wsd.GetProviderContEmails_WSC)resolveExpression("#{GetProviderContEmails}");
		}
	
	    resolveDataBinding(GETPROVIDERCONTEMAILS_PROPERTY_BINDINGS, getProviderContEmails, "getProviderContEmails", false, false);
		return getProviderContEmails;
	}


	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getProviderContEmailsProvider() {
		if (providerContEmailsProvider == null) {
		    providerContEmailsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ProviderContEmailsProvider}");
		    resolveDataBinding(PROVIDERCONTEMAILSPROVIDER_PROPERTY_BINDINGS, providerContEmailsProvider, "providerContEmailsProvider", false, false);
		}
		// Move this line to within the if clause to enable the add row functionality
	    // resolveDataBinding(PROVIDERCONTEMAILSPROVIDER_PROPERTY_BINDINGS, providerContEmailsProvider, "providerContEmailsProvider", false, false);
		return providerContEmailsProvider;
	}


	public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.UpdateProviderContEmails_WSC getUpdateProviderContEmails()  {
		if (updateProviderContEmails == null) {
		    updateProviderContEmails = (com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.updateprovidercontemails_wsd.UpdateProviderContEmails_WSC)resolveExpression("#{UpdateProviderContEmails}");
		}
	
	    resolveDataBinding(UPDATEPROVIDERCONTEMAILS_PROPERTY_BINDINGS, updateProviderContEmails, "updateProviderContEmails", false, false);
		return updateProviderContEmails;
	}


	public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.insertprovidercontemail_wsd.InsertProviderContEmail_WSC getInsertProviderContEmail()  {
		if (insertProviderContEmail == null) {
		    insertProviderContEmail = (com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.insertprovidercontemail_wsd.InsertProviderContEmail_WSC)resolveExpression("#{InsertProviderContEmail}");
		}
	
	    resolveDataBinding(INSERTPROVIDERCONTEMAIL_PROPERTY_BINDINGS, insertProviderContEmail, "insertProviderContEmail", false, false);
		return insertProviderContEmail;
	}


	public com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.DeleteProviderContEmail_WSC getDeleteProviderContEmail()  {
		if (deleteProviderContEmail == null) {
		    deleteProviderContEmail = (com.webmethods.caf.wsclient.steps_pt_ui.provider_record.wsd.deleteprovidercontemail_wsd.DeleteProviderContEmail_WSC)resolveExpression("#{DeleteProviderContEmail}");
		}
	
	    resolveDataBinding(DELETEPROVIDERCONTEMAIL_PROPERTY_BINDINGS, deleteProviderContEmail, "deleteProviderContEmail", false, false);
		return deleteProviderContEmail;
	}


	public com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.SendPaymentReports_WSC getSendPaymentReports()  {
		if (sendPaymentReports == null) {
		    sendPaymentReports = (com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.SendPaymentReports_WSC)resolveExpression("#{SendPaymentReports}");
		}
	
	    resolveDataBinding(SENDPAYMENTREPORTS_PROPERTY_BINDINGS, sendPaymentReports, "sendPaymentReports", false, false);
		return sendPaymentReports;
	}


	public void setSendPaymentReports(com.webmethods.caf.wsclient.steps_parttime_interfaces.reports.utilities.sendpaymentreports_wsd.SendPaymentReports_WSC sendPaymentReports)  {
		this.sendPaymentReports = sendPaymentReports;
	}


}