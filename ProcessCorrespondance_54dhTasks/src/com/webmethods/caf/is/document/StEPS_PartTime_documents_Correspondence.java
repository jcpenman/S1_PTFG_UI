package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_PartTime_documents_Correspondence extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_PartTime.documents:Correspondence";
	private java.lang.String ilRefNum;
	private java.lang.String lpID;
	private java.lang.String sessionCode;
	private java.lang.String batchTypeCode;
	private java.lang.String documentType;
	private java.lang.String relType;
	private java.lang.String userID;
	private java.lang.String qaID;
	private java.lang.String routeToFinance;
	private java.lang.String receivedDate;

	public StEPS_PartTime_documents_Correspondence() {
	}

	public java.lang.String getIlRefNum()  {
		
		return ilRefNum;
	}

	public void setIlRefNum(java.lang.String ilRefNum)  {
		this.ilRefNum = ilRefNum;
	}

	public java.lang.String getLpID()  {
		
		return lpID;
	}

	public void setLpID(java.lang.String lpID)  {
		this.lpID = lpID;
	}

	public java.lang.String getSessionCode()  {
		
		return sessionCode;
	}

	public void setSessionCode(java.lang.String sessionCode)  {
		this.sessionCode = sessionCode;
	}

	public java.lang.String getBatchTypeCode()  {
		
		return batchTypeCode;
	}

	public void setBatchTypeCode(java.lang.String batchTypeCode)  {
		this.batchTypeCode = batchTypeCode;
	}

	public java.lang.String getDocumentType()  {
		
		return documentType;
	}

	public void setDocumentType(java.lang.String documentType)  {
		this.documentType = documentType;
	}

	public java.lang.String getRelType()  {
		
		return relType;
	}

	public void setRelType(java.lang.String relType)  {
		this.relType = relType;
	}

	public java.lang.String getUserID()  {
		
		return userID;
	}

	public void setUserID(java.lang.String userID)  {
		this.userID = userID;
	}

	public java.lang.String getQaID()  {
		
		return qaID;
	}

	public void setQaID(java.lang.String qaID)  {
		this.qaID = qaID;
	}

	public java.lang.String getRouteToFinance()  {
		
		return routeToFinance;
	}

	public void setRouteToFinance(java.lang.String routeToFinance)  {
		this.routeToFinance = routeToFinance;
	}

	public java.lang.String getReceivedDate()  {
		
		return receivedDate;
	}

	public void setReceivedDate(java.lang.String receivedDate)  {
		this.receivedDate = receivedDate;
	}

}