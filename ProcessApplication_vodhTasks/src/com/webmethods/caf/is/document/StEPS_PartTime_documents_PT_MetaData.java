package com.webmethods.caf.is.document;

import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_PartTime_documents_PT_MetaData extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_PartTime.documents:PT_MetaData";
	private java.lang.String appID;
	private java.lang.String courseID;
	private java.lang.String providerID;
	private java.lang.String titleID;
	private java.lang.String appStatusID;
	private java.lang.String userID;
	private java.lang.String rejectionID;
	private java.lang.String courseTypeID;
	private java.lang.String session;
	private java.lang.String appRejected;
	private java.lang.String appReturned;
	private java.lang.String checkQA;
	private java.lang.String deceasedFlag;
	private java.lang.String mailReturnedDate;
	private java.lang.String dateAppReceived;
	private java.lang.String holdPayments;
	private java.lang.String holdLetters;
	private java.lang.String[] rejectionReasons = null;
	private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Warning warning = null;
	private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Duplicates duplicates = null;
	private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PaymentDetails payment = null;
	private com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Income income = null;

	public StEPS_PartTime_documents_PT_MetaData() {
	}

	public java.lang.String getAppID()  {
		
		return appID;
	}

	public void setAppID(java.lang.String appID)  {
		this.appID = appID;
	}

	public java.lang.String getCourseID()  {
		
		return courseID;
	}

	public void setCourseID(java.lang.String courseID)  {
		this.courseID = courseID;
	}

	public java.lang.String getProviderID()  {
		
		return providerID;
	}

	public void setProviderID(java.lang.String providerID)  {
		this.providerID = providerID;
	}

	public java.lang.String getTitleID()  {
		
		return titleID;
	}

	public void setTitleID(java.lang.String titleID)  {
		this.titleID = titleID;
	}

	public java.lang.String getAppStatusID()  {
		
		return appStatusID;
	}

	public void setAppStatusID(java.lang.String appStatusID)  {
		this.appStatusID = appStatusID;
	}

	public java.lang.String getUserID()  {
		
		return userID;
	}

	public void setUserID(java.lang.String userID)  {
		this.userID = userID;
	}

	public java.lang.String getRejectionID()  {
		
		return rejectionID;
	}

	public void setRejectionID(java.lang.String rejectionID)  {
		this.rejectionID = rejectionID;
	}

	public java.lang.String getCourseTypeID()  {
		
		return courseTypeID;
	}

	public void setCourseTypeID(java.lang.String courseTypeID)  {
		this.courseTypeID = courseTypeID;
	}

	public java.lang.String getSession()  {
		
		return session;
	}

	public void setSession(java.lang.String session)  {
		this.session = session;
	}

	public java.lang.String getAppRejected()  {
		
		return appRejected;
	}

	public void setAppRejected(java.lang.String appRejected)  {
		this.appRejected = appRejected;
	}

	public java.lang.String getAppReturned()  {
		
		return appReturned;
	}

	public void setAppReturned(java.lang.String appReturned)  {
		this.appReturned = appReturned;
	}

	public java.lang.String getCheckQA()  {
		
		return checkQA;
	}

	public void setCheckQA(java.lang.String checkQA)  {
		this.checkQA = checkQA;
	}

	public java.lang.String getDeceasedFlag()  {
		
		return deceasedFlag;
	}

	public void setDeceasedFlag(java.lang.String deceasedFlag)  {
		this.deceasedFlag = deceasedFlag;
	}

	public java.lang.String getMailReturnedDate()  {
		
		return mailReturnedDate;
	}

	public void setMailReturnedDate(java.lang.String mailReturnedDate)  {
		this.mailReturnedDate = mailReturnedDate;
	}

	public java.lang.String getDateAppReceived()  {
		
		return dateAppReceived;
	}

	public void setDateAppReceived(java.lang.String dateAppReceived)  {
		this.dateAppReceived = dateAppReceived;
	}

	public java.lang.String getHoldPayments()  {
		
		return holdPayments;
	}

	public void setHoldPayments(java.lang.String holdPayments)  {
		this.holdPayments = holdPayments;
	}

	public java.lang.String getHoldLetters()  {
		
		return holdLetters;
	}

	public void setHoldLetters(java.lang.String holdLetters)  {
		this.holdLetters = holdLetters;
	}

	public java.lang.String[] getRejectionReasons()  {
		if (rejectionReasons == null) {
			//TODO: create/set default value here
		}
		return rejectionReasons;
	}

	public void setRejectionReasons(java.lang.String[] rejectionReasons)  {
		this.rejectionReasons = rejectionReasons;
	}

	/**
	 * IS document wrapper
	 */
	public static class Warning extends java.lang.Object implements Serializable {
	
		
		private static final long serialVersionUID = 1L;
		// IS Document type used to generate this class
		private java.lang.String checkGRASS;
		private java.lang.String grassChecked;
		private java.lang.String numGrassChecked;
		private java.lang.String checkSTEPS;
		private java.lang.String stepsChecked;
		private java.lang.String numStepsChecked;
		private java.lang.String checkILA200;
		private java.lang.String ila200Checked;
		private java.lang.String numILA200Checked;
		private java.lang.String checkILA500;
		private java.lang.String ila500Checked;
		private java.lang.String numILA500Checked;
		
	
		public Warning() {
		}


		public java.lang.String getCheckGRASS()  {
			
			return checkGRASS;
		}


		public void setCheckGRASS(java.lang.String checkGRASS)  {
			this.checkGRASS = checkGRASS;
		}


		public java.lang.String getGrassChecked()  {
			
			return grassChecked;
		}


		public void setGrassChecked(java.lang.String grassChecked)  {
			this.grassChecked = grassChecked;
		}


		public java.lang.String getNumGrassChecked()  {
			
			return numGrassChecked;
		}


		public void setNumGrassChecked(java.lang.String numGrassChecked)  {
			this.numGrassChecked = numGrassChecked;
		}


		public java.lang.String getCheckSTEPS()  {
			
			return checkSTEPS;
		}


		public void setCheckSTEPS(java.lang.String checkSTEPS)  {
			this.checkSTEPS = checkSTEPS;
		}


		public java.lang.String getStepsChecked()  {
			
			return stepsChecked;
		}


		public void setStepsChecked(java.lang.String stepsChecked)  {
			this.stepsChecked = stepsChecked;
		}


		public java.lang.String getNumStepsChecked()  {
			
			return numStepsChecked;
		}


		public void setNumStepsChecked(java.lang.String numStepsChecked)  {
			this.numStepsChecked = numStepsChecked;
		}


		public java.lang.String getCheckILA200()  {
			
			return checkILA200;
		}


		public void setCheckILA200(java.lang.String checkILA200)  {
			this.checkILA200 = checkILA200;
		}


		public java.lang.String getIla200Checked()  {
			
			return ila200Checked;
		}


		public void setIla200Checked(java.lang.String ila200Checked)  {
			this.ila200Checked = ila200Checked;
		}


		public java.lang.String getNumILA200Checked()  {
			
			return numILA200Checked;
		}


		public void setNumILA200Checked(java.lang.String numILA200Checked)  {
			this.numILA200Checked = numILA200Checked;
		}


		public java.lang.String getCheckILA500()  {
			
			return checkILA500;
		}


		public void setCheckILA500(java.lang.String checkILA500)  {
			this.checkILA500 = checkILA500;
		}


		public java.lang.String getIla500Checked()  {
			
			return ila500Checked;
		}


		public void setIla500Checked(java.lang.String ila500Checked)  {
			this.ila500Checked = ila500Checked;
		}


		public java.lang.String getNumILA500Checked()  {
			
			return numILA500Checked;
		}


		public void setNumILA500Checked(java.lang.String numILA500Checked)  {
			this.numILA500Checked = numILA500Checked;
		}
	
	}

	public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Warning getWarning()  {
		if (warning == null) {
			warning = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Warning();
		}
		return warning;
	}

	public void setWarning(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Warning warning)  {
		this.warning = warning;
	}

	/**
	 * IS document wrapper
	 */
	public static class Duplicates extends java.lang.Object implements Serializable {
	
		
		private static final long serialVersionUID = 1L;
		private java.lang.String[] grass = null;
		private java.lang.String[] steps = null;
		private java.lang.String[] ila200 = null;
		public static String[][] FIELD_NAMES = new String[][] {{"grass", "GRASS"},{"steps", "STEPS"},{"ila200", "ILA200"},{"ila500", "ILA500"},
		};
		private java.lang.String[] ila500 = null;
		
	
		public Duplicates() {
		}


		public java.lang.String[] getGrass()  {
			if (grass == null) {
				//TODO: create/set default value here
			}
			return grass;
		}


		public void setGrass(java.lang.String[] grass)  {
			this.grass = grass;
		}


		public java.lang.String[] getSteps()  {
			if (steps == null) {
				//TODO: create/set default value here
			}
			return steps;
		}


		public void setSteps(java.lang.String[] steps)  {
			this.steps = steps;
		}


		public java.lang.String[] getIla200()  {
			if (ila200 == null) {
				//TODO: create/set default value here
			}
			return ila200;
		}


		public void setIla200(java.lang.String[] ila200)  {
			this.ila200 = ila200;
		}


		public java.lang.String[] getIla500()  {
			if (ila500 == null) {
				//TODO: create/set default value here
			}
			return ila500;
		}


		public void setIla500(java.lang.String[] ila500)  {
			this.ila500 = ila500;
		}
	
	}

	public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Duplicates getDuplicates()  {
		if (duplicates == null) {
			duplicates = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Duplicates();
		}
		return duplicates;
	}

	public void setDuplicates(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Duplicates duplicates)  {
		this.duplicates = duplicates;
	}

	public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PaymentDetails getPayment()  {
		if (payment == null) {
			payment = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PaymentDetails();
		}
		return payment;
	}

	public void setPayment(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_PaymentDetails payment)  {
		this.payment = payment;
	}

	/**
	 * IS document wrapper
	 */
	public static class Income extends java.lang.Object implements Serializable {
	
		
		private static final long serialVersionUID = 1L;
		private java.lang.String gaievidenceid;
		private java.lang.String nievidenceid;
		private java.lang.String jsaevidenceid;
		private java.lang.String caevidenceid;
		private java.lang.String isevidenceid;
		private java.lang.String pcevidenceid;
		private java.lang.String ibevidenceid;
		public static String[][] FIELD_NAMES = new String[][] {{"gaievidenceid", "GAIEvidenceID"},{"nievidenceid", "NIEvidenceID"},{"jsaevidenceid", "JSAEvidenceID"},{"caevidenceid", "CAEvidenceID"},{"isevidenceid", "ISEvidenceID"},{"pcevidenceid", "PCEvidenceID"},{"ibevidenceid", "IBEvidenceID"},{"ctcevidenceid", "CTCEvidenceID"},
		};
		private java.lang.String ctcevidenceid;
		
	
		public Income() {
		}


		public java.lang.String getGaievidenceid()  {
			
			return gaievidenceid;
		}


		public void setGaievidenceid(java.lang.String gaievidenceid)  {
			this.gaievidenceid = gaievidenceid;
		}


		public java.lang.String getNievidenceid()  {
			
			return nievidenceid;
		}


		public void setNievidenceid(java.lang.String nievidenceid)  {
			this.nievidenceid = nievidenceid;
		}


		public java.lang.String getJsaevidenceid()  {
			
			return jsaevidenceid;
		}


		public void setJsaevidenceid(java.lang.String jsaevidenceid)  {
			this.jsaevidenceid = jsaevidenceid;
		}


		public java.lang.String getCaevidenceid()  {
			
			return caevidenceid;
		}


		public void setCaevidenceid(java.lang.String caevidenceid)  {
			this.caevidenceid = caevidenceid;
		}


		public java.lang.String getIsevidenceid()  {
			
			return isevidenceid;
		}


		public void setIsevidenceid(java.lang.String isevidenceid)  {
			this.isevidenceid = isevidenceid;
		}


		public java.lang.String getPcevidenceid()  {
			
			return pcevidenceid;
		}


		public void setPcevidenceid(java.lang.String pcevidenceid)  {
			this.pcevidenceid = pcevidenceid;
		}


		public java.lang.String getIbevidenceid()  {
			
			return ibevidenceid;
		}


		public void setIbevidenceid(java.lang.String ibevidenceid)  {
			this.ibevidenceid = ibevidenceid;
		}


		public java.lang.String getCtcevidenceid()  {
			
			return ctcevidenceid;
		}


		public void setCtcevidenceid(java.lang.String ctcevidenceid)  {
			this.ctcevidenceid = ctcevidenceid;
		}
	
	}

	public com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Income getIncome()  {
		if (income == null) {
			income = new com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Income();
		}
		return income;
	}

	public void setIncome(com.webmethods.caf.is.document.StEPS_PartTime_documents_PT_MetaData.Income income)  {
		this.income = income;
	}

}