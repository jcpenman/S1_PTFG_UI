package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_PartTime_documents_PT_PaymentDetails extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_PartTime.documents:PT_PaymentDetails";
	private java.lang.String feeGrant;
	private java.lang.String feeRequested;
	private java.lang.String letterComments;
	private java.lang.String amountPaid;
	private java.lang.String paymentDate;
	private java.lang.String recoverFees;
	private java.lang.String debtStatus;
	private java.lang.String dateWithdrawn;
	private java.lang.String dateActioned;
	private java.lang.String nonAttendanceFlag;
	private java.lang.String duplicateAwardNotice;

	public StEPS_PartTime_documents_PT_PaymentDetails() {
	}

	public java.lang.String getFeeGrant()  {
		
		return feeGrant;
	}

	public void setFeeGrant(java.lang.String feeGrant)  {
		this.feeGrant = feeGrant;
	}

	public java.lang.String getFeeRequested()  {
		
		return feeRequested;
	}

	public void setFeeRequested(java.lang.String feeRequested)  {
		this.feeRequested = feeRequested;
	}

	public java.lang.String getLetterComments()  {
		
		return letterComments;
	}

	public void setLetterComments(java.lang.String letterComments)  {
		this.letterComments = letterComments;
	}

	public java.lang.String getAmountPaid()  {
		
		return amountPaid;
	}

	public void setAmountPaid(java.lang.String amountPaid)  {
		this.amountPaid = amountPaid;
	}

	public java.lang.String getPaymentDate()  {
		
		return paymentDate;
	}

	public void setPaymentDate(java.lang.String paymentDate)  {
		this.paymentDate = paymentDate;
	}

	public java.lang.String getRecoverFees()  {
		
		return recoverFees;
	}

	public void setRecoverFees(java.lang.String recoverFees)  {
		this.recoverFees = recoverFees;
	}

	public java.lang.String getDebtStatus()  {
		
		return debtStatus;
	}

	public void setDebtStatus(java.lang.String debtStatus)  {
		this.debtStatus = debtStatus;
	}

	public java.lang.String getDateWithdrawn()  {
		
		return dateWithdrawn;
	}

	public void setDateWithdrawn(java.lang.String dateWithdrawn)  {
		this.dateWithdrawn = dateWithdrawn;
	}

	public java.lang.String getDateActioned()  {
		
		return dateActioned;
	}

	public void setDateActioned(java.lang.String dateActioned)  {
		this.dateActioned = dateActioned;
	}

	public java.lang.String getNonAttendanceFlag()  {
		
		return nonAttendanceFlag;
	}

	public void setNonAttendanceFlag(java.lang.String nonAttendanceFlag)  {
		this.nonAttendanceFlag = nonAttendanceFlag;
	}

	public java.lang.String getDuplicateAwardNotice()  {
		
		return duplicateAwardNotice;
	}

	public void setDuplicateAwardNotice(java.lang.String duplicateAwardNotice)  {
		this.duplicateAwardNotice = duplicateAwardNotice;
	}

}