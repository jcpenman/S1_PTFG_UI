package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class STEPS_PT_UI_Provider_Record_Documents_providerContEmail extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "STEPS_PT_UI.Provider_Record.Documents:providerContEmail";
	private static final String DOCUMENT_SRC = "http://192.168.186.208:5555";
	private java.lang.String email_address;
	private java.lang.String fee_report;
	private java.lang.String status_report;
	public static String[][] FIELD_NAMES = new String[][] {{"email_address", "email_address"},{"fee_report", "fee_report"},{"status_report", "status_report"},{"provID", "provID"},
	};
	private java.lang.String provID;
	

	public STEPS_PT_UI_Provider_Record_Documents_providerContEmail() {
	}


	public java.lang.String getEmail_address()  {
		
		return email_address;
	}


	public void setEmail_address(java.lang.String email_address)  {
		this.email_address = email_address;
	}


	public java.lang.String getFee_report()  {
		
		return fee_report;
	}


	public void setFee_report(java.lang.String fee_report)  {
		this.fee_report = fee_report;
	}


	public java.lang.String getStatus_report()  {
		
		return status_report;
	}


	public void setStatus_report(java.lang.String status_report)  {
		this.status_report = status_report;
	}


	public java.lang.String getProvID()  {
		
		return provID;
	}


	public void setProvID(java.lang.String provID)  {
		this.provID = provID;
	}

}