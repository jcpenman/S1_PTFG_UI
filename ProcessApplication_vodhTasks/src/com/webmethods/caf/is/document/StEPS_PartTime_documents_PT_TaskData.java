package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_PartTime_documents_PT_TaskData extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_PartTime.documents:PT_TaskData";
	private java.lang.String userID;
	private java.lang.String qaID;
	private java.lang.String taskType;
	private java.lang.String dateReceived;
	private java.lang.String sortableDateReceived;
	private java.lang.String dueDate;
	private java.lang.String sortableDateDue;
	private java.lang.String name;
	private java.lang.String taskStatus;
	private java.lang.String routeFrom;
	private java.lang.String routeTo;
	public static String[][] FIELD_NAMES = new String[][] {{"dob", "DOB"},
	};
	private java.lang.String dob;
	private java.lang.String sortableDOB;
	private java.lang.String postcode;
	private java.lang.String routeToFinance;
	private java.lang.String qaApproved;
	private java.lang.String referenceID;
	private java.lang.String adHocTaskQARoleName;

	public StEPS_PartTime_documents_PT_TaskData() {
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

	public java.lang.String getTaskType()  {
		
		return taskType;
	}

	public void setTaskType(java.lang.String taskType)  {
		this.taskType = taskType;
	}

	public java.lang.String getDateReceived()  {
		
		return dateReceived;
	}

	public void setDateReceived(java.lang.String dateReceived)  {
		this.dateReceived = dateReceived;
	}

	public java.lang.String getSortableDateReceived()  {
		
		return sortableDateReceived;
	}

	public void setSortableDateReceived(java.lang.String sortableDateReceived)  {
		this.sortableDateReceived = sortableDateReceived;
	}

	public java.lang.String getDueDate()  {
		
		return dueDate;
	}

	public void setDueDate(java.lang.String dueDate)  {
		this.dueDate = dueDate;
	}

	public java.lang.String getSortableDateDue()  {
		
		return sortableDateDue;
	}

	public void setSortableDateDue(java.lang.String sortableDateDue)  {
		this.sortableDateDue = sortableDateDue;
	}

	public java.lang.String getName()  {
		
		return name;
	}

	public void setName(java.lang.String name)  {
		this.name = name;
	}

	public java.lang.String getTaskStatus()  {
		
		return taskStatus;
	}

	public void setTaskStatus(java.lang.String taskStatus)  {
		this.taskStatus = taskStatus;
	}

	public java.lang.String getRouteFrom()  {
		
		return routeFrom;
	}

	public void setRouteFrom(java.lang.String routeFrom)  {
		this.routeFrom = routeFrom;
	}

	public java.lang.String getRouteTo()  {
		
		return routeTo;
	}

	public void setRouteTo(java.lang.String routeTo)  {
		this.routeTo = routeTo;
	}

	public java.lang.String getDob()  {
		
		return dob;
	}

	public void setDob(java.lang.String dob)  {
		this.dob = dob;
	}

	public java.lang.String getSortableDOB()  {
		
		return sortableDOB;
	}

	public void setSortableDOB(java.lang.String sortableDOB)  {
		this.sortableDOB = sortableDOB;
	}

	public java.lang.String getPostcode()  {
		
		return postcode;
	}

	public void setPostcode(java.lang.String postcode)  {
		this.postcode = postcode;
	}

	public java.lang.String getRouteToFinance()  {
		
		return routeToFinance;
	}

	public void setRouteToFinance(java.lang.String routeToFinance)  {
		this.routeToFinance = routeToFinance;
	}

	public java.lang.String getQaApproved()  {
		
		return qaApproved;
	}

	public void setQaApproved(java.lang.String qaApproved)  {
		this.qaApproved = qaApproved;
	}

	public java.lang.String getReferenceID()  {
		
		return referenceID;
	}

	public void setReferenceID(java.lang.String referenceID)  {
		this.referenceID = referenceID;
	}

	public java.lang.String getAdHocTaskQARoleName()  {
		
		return adHocTaskQARoleName;
	}

	public void setAdHocTaskQARoleName(java.lang.String adHocTaskQARoleName)  {
		this.adHocTaskQARoleName = adHocTaskQARoleName;
	}

}