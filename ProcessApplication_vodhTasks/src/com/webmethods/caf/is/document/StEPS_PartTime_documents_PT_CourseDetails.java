package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_PartTime_documents_PT_CourseDetails extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_PartTime.documents:PT_CourseDetails";
	private java.lang.String fullInstitutionName;
	private java.lang.String fullCourseTitle;
	private java.lang.String fullQualificationLevel;
	private java.lang.String numCourseYears;
	private java.lang.String currentCourseYear;
	private java.lang.String courseEndDate;
	private java.lang.String feesHelpFlag;
	private java.lang.String feesHelpAmount;
	private java.lang.String courseStartDate;
	private java.lang.String courseFee;
	private java.lang.String endorserSignedFlag;
	private java.lang.String endorserPosition;
	private java.lang.String endorserStampedFlag;
	public static String[][] FIELD_NAMES = new String[][] {{"fullInstitutionName", "FullInstitutionName"},{"fullCourseTitle", "FullCourseTitle"},{"fullQualificationLevel", "FullQualificationLevel"},{"numCourseYears", "NumCourseYears"},{"currentCourseYear", "CurrentCourseYear"},{"courseEndDate", "CourseEndDate"},{"feesHelpFlag", "FeesHelpFlag"},{"feesHelpAmount", "FeesHelpAmount"},{"courseStartDate", "CourseStartDate"},{"courseFee", "CourseFee"},{"endorserSignedFlag", "EndorserSignedFlag"},{"endorserPosition", "EndorserPosition"},{"endorserStampedFlag", "EndorserStampedFlag"},{"endorsedDate", "EndorsedDate"},
	};
	private java.lang.String endorsedDate;

	public StEPS_PartTime_documents_PT_CourseDetails() {
	}

	public java.lang.String getFullInstitutionName()  {
		
		return fullInstitutionName;
	}

	public void setFullInstitutionName(java.lang.String fullInstitutionName)  {
		this.fullInstitutionName = fullInstitutionName;
	}

	public java.lang.String getFullCourseTitle()  {
		
		return fullCourseTitle;
	}

	public void setFullCourseTitle(java.lang.String fullCourseTitle)  {
		this.fullCourseTitle = fullCourseTitle;
	}

	public java.lang.String getFullQualificationLevel()  {
		
		return fullQualificationLevel;
	}

	public void setFullQualificationLevel(java.lang.String fullQualificationLevel)  {
		this.fullQualificationLevel = fullQualificationLevel;
	}

	public java.lang.String getNumCourseYears()  {
		
		return numCourseYears;
	}

	public void setNumCourseYears(java.lang.String numCourseYears)  {
		this.numCourseYears = numCourseYears;
	}

	public java.lang.String getCurrentCourseYear()  {
		
		return currentCourseYear;
	}

	public void setCurrentCourseYear(java.lang.String currentCourseYear)  {
		this.currentCourseYear = currentCourseYear;
	}

	public java.lang.String getCourseEndDate()  {
		
		return courseEndDate;
	}

	public void setCourseEndDate(java.lang.String courseEndDate)  {
		this.courseEndDate = courseEndDate;
	}

	public java.lang.String getFeesHelpFlag()  {
		
		return feesHelpFlag;
	}

	public void setFeesHelpFlag(java.lang.String feesHelpFlag)  {
		this.feesHelpFlag = feesHelpFlag;
	}

	public java.lang.String getFeesHelpAmount()  {
		
		return feesHelpAmount;
	}

	public void setFeesHelpAmount(java.lang.String feesHelpAmount)  {
		this.feesHelpAmount = feesHelpAmount;
	}

	public java.lang.String getCourseStartDate()  {
		
		return courseStartDate;
	}

	public void setCourseStartDate(java.lang.String courseStartDate)  {
		this.courseStartDate = courseStartDate;
	}

	public java.lang.String getCourseFee()  {
		
		return courseFee;
	}

	public void setCourseFee(java.lang.String courseFee)  {
		this.courseFee = courseFee;
	}

	public java.lang.String getEndorserSignedFlag()  {
		
		return endorserSignedFlag;
	}

	public void setEndorserSignedFlag(java.lang.String endorserSignedFlag)  {
		this.endorserSignedFlag = endorserSignedFlag;
	}

	public java.lang.String getEndorserPosition()  {
		
		return endorserPosition;
	}

	public void setEndorserPosition(java.lang.String endorserPosition)  {
		this.endorserPosition = endorserPosition;
	}

	public java.lang.String getEndorserStampedFlag()  {
		
		return endorserStampedFlag;
	}

	public void setEndorserStampedFlag(java.lang.String endorserStampedFlag)  {
		this.endorserStampedFlag = endorserStampedFlag;
	}

	public java.lang.String getEndorsedDate()  {
		
		return endorsedDate;
	}

	public void setEndorsedDate(java.lang.String endorsedDate)  {
		this.endorsedDate = endorsedDate;
	}

}