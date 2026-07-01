
/**
 * 
 */
package com.webmethods.caf.learnershells;

/**
 * @author Paddy
 *
 */

public class LearnerShellsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.learnershells.LearnerShells learnerShells = null;
	private java.lang.String userID;
	private java.lang.String learner_id;
	private java.lang.String learner_application_id;
	private java.lang.String showMyFilesTable;
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.addshelldocedm_wsd.AddShellDocEDM_WSC addShellDocEDM = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.deletefile_wsd.DeleteFile_WSC deleteFile = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.GetCourseInfo_WSC getCourseInfo = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getlearneraddr_wsd.GetLearnerAddr_WSC getLearnerAddr = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.Initialise_WSC initialise = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.UnattachedFiles_WSC unattachedFiles = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider shellLettersProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider myFilesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ADDDOCEISTREAM_PROPERTY_BINDINGS = new String[][] {
		{"#{addDocEistream.authCredentials.requiresAuth}", "true"},
		{"#{addDocEistream.autoRefresh}", "false"},
		{"#{addDocEistream.endpointAddress}", "#{LearnerShellsDefaultviewView.learnerShells.integrationServerURL}#{environment[\"wsclients-adddoceistream\"]}"},
		{"#{addDocEistream.parameters.addDocEistream.eistreamUser}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{addDocEistream.parameters.addDocEistream.fileExtension}", "DOC"},
		{"#{addDocEistream.parameters.addDocEistream.learnerId}", "#{LearnerShellsDefaultviewView.learner_id}"},
		{"#{addDocEistream.parameters.addDocEistream.session}", "#{LearnerShellsDefaultviewView.getCourseInfo.result.session_out}"},
		{"#{addDocEistream.parameters.addDocEistream.fileName}", "#{myFile.fullName}"},
	};
	private static final String[][] SHELLLETTERSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{
					"#{ShellLettersProvider.rowType}",
					"com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.ShellLetters" },
			{ "#{ShellLettersProvider.rowVariable}", "shellLetter" },
			{ "#{ShellLettersProvider.rowIdBinding}", "#{shellLetter.doc_id}" },
			{ "#{ShellLettersProvider.array}",
					"#{LearnerShellsDefaultviewView.initialise.result.shellLetters}" } };
	private static final String[][] MYFILESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{
					"#{myFilesProvider.rowType}",
					"com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.myFiles" },
			{ "#{myFilesProvider.rowVariable}", "myFile" },
			{ "#{myFilesProvider.rowIdBinding}", "#{myFile.fullName}" },
			{ "#{myFilesProvider.array}",
					"#{LearnerShellsDefaultviewView.unattachedFiles.result.myFiles}" } };
	private static final String[][] INSERTEDM_PROPERTY_BINDINGS = new String[][] {
		{"#{insertEDM.authCredentials.requiresAuth}", "true"},
		{"#{insertEDM.autoRefresh}", "false"},
		{"#{insertEDM.endpointAddress}", "#{LearnerShellsDefaultviewView.learnerShells.integrationServerURL}#{environment[\"wsclients-insertedm\"]}"},
		{"#{insertEDM.parameters.insertEDM.learner_id_in}", "#{LearnerShellsDefaultviewView.learner_id}"},
		{"#{insertEDM.parameters.insertEDM.object_id_in}", "#{LearnerShellsDefaultviewView.addShellDocEDM.result.objectId}"},
		{"#{insertEDM.parameters.insertEDM.session_year_in}", "#{LearnerShellsDefaultviewView.getCourseInfo.result.session_out}"},
		{"#{insertEDM.parameters.insertEDM.filename_in}", "#{LearnerShellsDefaultviewView.addShellDocEDM.result.filename}"},
		{"#{insertEDM.parameters.insertEDM.document_type_code_in}", "DOC"},
	};
	private static final String[][] CREATESHELL_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REMOVEFILE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ATTACH_PROPERTY_BINDINGS = new String[][] {
		{"#{LearnerShellsDefaultviewView.addShellDocEDM.refresh}", null},
	};
	private static final String[][] DELETEFILE_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteFile.authCredentials.requiresAuth}", "true"},
		{"#{deleteFile.autoRefresh}", "false"},
		{"#{deleteFile.parameters.deleteFile.filename}", "#{LearnerShellsDefaultviewView.initialise.result.shell_server_target_dir_out}#{facesContext.externalContext.userPrincipal.name}/#{myFile.fullName}.#{LearnerShellsDefaultviewView.initialise.result.shell_type_out}"},
		{"#{deleteFile.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteFile.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteFile.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerShells.WSD:deleteFile_WSD"},
	};
	private static final String[][] GETCOURSEINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseInfo.authCredentials.requiresAuth}", "true"},
		{"#{getCourseInfo.autoRefresh}", "true"},
		{"#{getCourseInfo.parameters.getCourseInfo.learner_application_id_in}", "#{LearnerShellsDefaultviewView.learner_application_id}"},
		{"#{getCourseInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCourseInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerShells.WSD:getCourseInfo_WSD"},
	};
	private static final String[][] GETLEARNERADDR_PROPERTY_BINDINGS = new String[][] {
		{"#{getLearnerAddr.authCredentials.requiresAuth}", "true"},
		{"#{getLearnerAddr.autoRefresh}", "true"},
		{"#{getLearnerAddr.parameters.getLearnerAddr.learner_id_in}", "#{LearnerShellsDefaultviewView.learner_id}"},
		{"#{getLearnerAddr.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getLearnerAddr.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLearnerAddr.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerShells.WSD:getLearnerAddr_WSD"},
	};
	private static final String[][] INITIALISE_PROPERTY_BINDINGS = new String[][] {
		{"#{initialise.authCredentials.requiresAuth}", "true"},
		{"#{initialise.parameters.initialise.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{initialise.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{initialise.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{initialise.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerShells.WSD:Initialise_WSD"},
	};
	private static final String[][] UNATTACHEDFILES_PROPERTY_BINDINGS = new String[][] {
		{"#{unattachedFiles.authCredentials.requiresAuth}", "true"},
		{"#{unattachedFiles.autoRefresh}", "false"},
		{"#{unattachedFiles.useCache}", "false"},
		{"#{unattachedFiles.parameters.unattachedFiles.studentid}", "#{LearnerShellsDefaultviewView.learner_id}"},
		{"#{unattachedFiles.parameters.unattachedFiles.directory}", "#{LearnerShellsDefaultviewView.initialise.result.shell_server_target_dir_out}#{facesContext.externalContext.userPrincipal.name}"},
		{"#{unattachedFiles.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{unattachedFiles.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{unattachedFiles.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerShells.WSD:unattachedFiles_WSD"},
	};
	private static final String[][] ADDSHELLDOCEDM_PROPERTY_BINDINGS = new String[][] {
		{"#{addShellDocEDM.authCredentials.requiresAuth}", "true"},
		{"#{addShellDocEDM.autoRefresh}", "false"},
		{"#{addShellDocEDM.parameters.addShellDocEDM.eistreamUser}", "#{LearnerShellsDefaultviewView.userID}"},
		{"#{addShellDocEDM.parameters.addShellDocEDM.fileExtension}", "DOCX"},
		{"#{addShellDocEDM.parameters.addShellDocEDM.fileName}", "#{myFile.fullName}"},
		{"#{addShellDocEDM.parameters.addShellDocEDM.learnerId}", "#{LearnerShellsDefaultviewView.learner_id}"},
		{"#{addShellDocEDM.parameters.addShellDocEDM.session}", "#{LearnerShellsDefaultviewView.getCourseInfo.result.session_out}"},
		{"#{addShellDocEDM.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.LearnerShells.WSD:addShellDocEDM_WSD"},
		{"#{addShellDocEDM.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addShellDocEDM.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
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

	public com.webmethods.caf.learnershells.LearnerShells getLearnerShells()  {
		if (learnerShells == null) {
		    learnerShells = (com.webmethods.caf.learnershells.LearnerShells)resolveExpression("#{LearnerShells}");
		}
		return learnerShells;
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
	 * Getter method for the control with id='LearnerShellsForm:errorDialogScript'
	 */
	public javax.faces.component.UIOutput getErrorDialogScript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("LearnerShellsForm:errorDialogScript");
	}

	public java.lang.String getLearner_application_id()  {
		
		return learner_application_id;
	}

	public void setLearner_application_id(java.lang.String learner_application_id)  {
		this.learner_application_id = learner_application_id;
	}

	public java.lang.String getLearner_id()  {
		
		return learner_id;
	}

	public void setLearner_id(java.lang.String learner_id)  {
		this.learner_id = learner_id;
	}

	public java.lang.String getShowMyFilesTable()  {
		
		return showMyFilesTable;
	}

	public void setShowMyFilesTable(java.lang.String showMyFilesTable)  {
		this.showMyFilesTable = showMyFilesTable;
	}

	public java.lang.String getUserID()  {
		
		return userID;
	}

	public void setUserID(java.lang.String userID)  {
		this.userID = userID;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.addshelldocedm_wsd.AddShellDocEDM_WSC getAddShellDocEDM()  {
		if (addShellDocEDM == null) {
		    addShellDocEDM = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.addshelldocedm_wsd.AddShellDocEDM_WSC)resolveExpression("#{AddShellDocEDM}");
		}
	
	    resolveDataBinding(ADDSHELLDOCEDM_PROPERTY_BINDINGS, addShellDocEDM, "addShellDocEDM", false, false);
		return addShellDocEDM;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.deletefile_wsd.DeleteFile_WSC getDeleteFile()  {
		if (deleteFile == null) {
		    deleteFile = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.deletefile_wsd.DeleteFile_WSC)resolveExpression("#{DeleteFile}");
		}
	
	    resolveDataBinding(DELETEFILE_PROPERTY_BINDINGS, deleteFile, "deleteFile", false, false);
		return deleteFile;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.GetCourseInfo_WSC getGetCourseInfo()  {
		if (getCourseInfo == null) {
		    getCourseInfo = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getcourseinfo_wsd.GetCourseInfo_WSC)resolveExpression("#{GetCourseInfo}");
		}
	
	    resolveDataBinding(GETCOURSEINFO_PROPERTY_BINDINGS, getCourseInfo, "getCourseInfo", false, false);
		return getCourseInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getlearneraddr_wsd.GetLearnerAddr_WSC getGetLearnerAddr()  {
		if (getLearnerAddr == null) {
		    getLearnerAddr = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.getlearneraddr_wsd.GetLearnerAddr_WSC)resolveExpression("#{GetLearnerAddr}");
		}
	
	    resolveDataBinding(GETLEARNERADDR_PROPERTY_BINDINGS, getLearnerAddr, "getLearnerAddr", false, false);
	    
	  
	    
		return getLearnerAddr;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.Initialise_WSC getInitialise()  {
		if (initialise == null) {
		    initialise = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.Initialise_WSC)resolveExpression("#{Initialise}");
		}
	
	    resolveDataBinding(INITIALISE_PROPERTY_BINDINGS, initialise, "initialise", false, false);
		return initialise;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.UnattachedFiles_WSC getUnattachedFiles()  {
		if (unattachedFiles == null) {
		    unattachedFiles = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.UnattachedFiles_WSC)resolveExpression("#{UnattachedFiles}");
		}
	
	    resolveDataBinding(UNATTACHEDFILES_PROPERTY_BINDINGS, unattachedFiles, "unattachedFiles", false, false);
		return unattachedFiles;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getMyFilesProvider()  {
		if (myFilesProvider == null) {
		    myFilesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{MyFilesProvider}");
		}
	
	    resolveDataBinding(MYFILESPROVIDER_PROPERTY_BINDINGS, myFilesProvider, "myFilesProvider", false, false);
		return myFilesProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getShellLettersProvider()  {
		if (shellLettersProvider == null) {
		    shellLettersProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ShellLettersProvider}");
		}
	
	    resolveDataBinding(SHELLLETTERSPROVIDER_PROPERTY_BINDINGS, shellLettersProvider, "shellLettersProvider", false, false);
	    
//	    if(shellLettersProvider.getArray() != null && shellLettersProvider.getArray().length > 0){
//	    	
////	    	com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.ShellLetters[] shellLetters = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.ShellLetters[])shellLettersProvider.getArray();
//
//	    	com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.ShellLetters s = null;
//	    	//	    	#{LearnerShellsDefaultviewView.initialise.result.shellLetters
//	    	
//	    	com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.ShellLetters s2 = null;
//	    	
//	    	for(Object o : shellLettersProvider.getArray()){
//	    		s2 = (com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.initialise_wsd.ShellLetters)o;
//	    		if(s2 != null){
//	    			if(s2)
//	    			
//	    		}
//	    	}
//	    }
	    
		return shellLettersProvider;
	}

	public String attach() {
	    //resolveDataBinding(ATTACH_PROPERTY_BINDINGS, this, "attach.this", true, false);
		
		this.getAddShellDocEDM().refresh();
		return OUTCOME_OK;
	}

	public String createShell() {
	    this.refreshLearnerServices();
		this.getUnattachedFiles().refresh();
	    
		return OUTCOME_OK;
	}

	public String removeFile() {
		String server_target_dir = this.getInitialise().getResult().getShell_server_target_dir_out();
		String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName().toLowerCase() + "/";
		String file = this.getMyFilesProvider().getValue("fullName").toString();
		String filetype = "." + this.getInitialise().getResult().getShell_type_out().toLowerCase();
		com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.deletefile_wsd.deleteFile df = new com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.deletefile_wsd.deleteFile();
		df.setFilename(server_target_dir + user + file + filetype);
		this.getDeleteFile().getParameters().setDeleteFile(df);
	    this.getDeleteFile().refresh();
	    this.getUnattachedFiles().refresh();
		return OUTCOME_OK;
	}

	public void refreshLearnerServices() {
		if(this.getGetLearnerAddr().getParameters().getGetLearnerAddr().getLearner_id_in() != null && (!this.getGetLearnerAddr().getParameters().getGetLearnerAddr().getLearner_id_in().equalsIgnoreCase(""))) {
			this.getGetLearnerAddr().refresh();
			this.getGetCourseInfo().refresh();
		}
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		resetErrorDialogScript();
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
	    this.updatePreferences();
//	    try {
//			log("before RENDER RES Preferences Learner_id:::"+this.getLearnerShells().getLearner_id() );
//			log("before RENDER RES String variable Learner id:::");
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	    this.getInitialise().refresh();
	    refreshLearnerServices();
	    this.checkServiceErrors();
		this.checkMyFiles();
	}

	private void checkMyFiles()
	{
//		try {
//			log("LEARNER ID::::::"+this.getLearnerShells().getLearner_id());
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		this.getUnattachedFiles().refresh();
		com.webmethods.caf.is.wsclient.steps_pt_ui.learnershells.wsd.unattachedfiles_wsd.myFiles mf[] = this.getUnattachedFiles().getResult().getMyFiles();
		if(mf[0]!=null && 
				mf[0].getFullName()!=null && 
					mf[0].getFullName().length() != 0)
	    {
	    	setShowMyFilesTable("true");
	    }
	    else
	    {
	    	setShowMyFilesTable("false");
	    }
	}

	private void checkServiceErrors() {
		StringBuffer sb = new StringBuffer();
		
		if(this.getInitialise().getResult().getError_boolean() != null && this.getInitialise().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Shell Letters','There has been an error with a service used by this portlet. Service name: Initialise: " + cleanIsReturnString(this.getInitialise().getResult().getError_text()) + "','error');");
			this.getInitialise().getResult().setError_boolean("false");
		}
		if(this.getAddShellDocEDM().getResult().getError_boolean() != null && this.getAddShellDocEDM().getResult().getError_boolean().equalsIgnoreCase("true")) {
			sb.append("saas_Steps_createnewobject('Shell Letters','There has been an error with a service used by this portlet. Service name: AddShellDocEDM: " + cleanIsReturnString(this.getAddShellDocEDM().getResult().getError_text()) + "','error');");
			this.getAddShellDocEDM().getResult().setError_boolean("false");
		}
		
		errorMessage = errorMessage + sb.toString();
		
		this.getErrorDialogScript().setValue((String) confirmationMessage + informationMessage + warningMessage + errorMessage);
	}

	private void resetErrorDialogScript() {
		this.getErrorDialogScript().setValue((String)"");
	}

	private void updatePreferences()
	{
		try
		{
			this.setLearner_id(this.getLearnerShells().getLearner_id());
			this.setLearner_application_id(this.getLearnerShells().getLearner_application_id());
			this.setUserID(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
		}
		catch(Exception e)
		{
			log(e);
		}
	}
}