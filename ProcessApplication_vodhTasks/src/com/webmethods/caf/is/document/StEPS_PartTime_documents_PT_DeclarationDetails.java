package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_PartTime_documents_PT_DeclarationDetails extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_PartTime.documents:PT_DeclarationDetails";
	private java.lang.String learnerSignedFlag;
	public static String[][] FIELD_NAMES = new String[][] {{"learnerSignedFlag", "LearnerSignedFlag"},{"dateSigned", "DateSigned"},
	};
	private java.lang.String dateSigned;

	public StEPS_PartTime_documents_PT_DeclarationDetails() {
	}

	public java.lang.String getLearnerSignedFlag()  {
		
		return learnerSignedFlag;
	}

	public void setLearnerSignedFlag(java.lang.String learnerSignedFlag)  {
		this.learnerSignedFlag = learnerSignedFlag;
	}

	public java.lang.String getDateSigned()  {
		
		return dateSigned;
	}

	public void setDateSigned(java.lang.String dateSigned)  {
		this.dateSigned = dateSigned;
	}

}