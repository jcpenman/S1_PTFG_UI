/**
 * 
 */
package com.webmethods.caf.maintaincl;

/**
 * @author Neil
 *
 */

public class MaintainCLDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.maintaincl.MaintainCL maintainCL = null;
	private static final String[][] CLUPDATEANDREFRESH_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainCLDefaultviewView.setCourseLevel.refresh}", null},
		{"#{MaintainCLDefaultviewView.getCourseLevels.refresh}", null},
	};
	private static final String[][] CLSETCLANDGETCLEVELS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLINSERTCLANDGETCLEVELS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REFRESHTABLE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARGETTERBOOLEAN_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainCLDefaultviewView.getCourseLevels.output.error_boolean}", "\'\'"},
	};
	private static final String[][] CLEARSETTERBOOLEAN_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainCLDefaultviewView.setCourseLevel.output.result}", "\'\'"},
	};
	private static final String[][] CLEARINSERTERBOOLEAN_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainCLDefaultviewView.insertCourseLevel.output.error_boolean}", "\'\'"},
	};
	private static final String[][] CLEARALLERRORBOOLEANS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] MAINTAINCL_PROPERTY_BINDINGS = new String[][] {
		{"#{maintainCL.getCourseLevelEndPoint}", "/ws/STEPS_PT_UI.MaintainCL.WSD:getCourseLevels"},
		{"#{maintainCL.courseLevelEndPoint}", "Course Level End Point Value"},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.GetCourseLevels_WSC getCourseLevels = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.SetCourseLevel_WSC setCourseLevel = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.insertcourselevel_wsd.InsertCourseLevel_WSC insertCourseLevel = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider maintainCourseLevelsResultProvider = null;
	private static final String[][] MAINTAINCOURSELEVELSRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{maintainCourseLevelsResultProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.CourseLevels"},
		{"#{maintainCourseLevelsResultProvider.rowVariable}", "courseLevel"},
		{"#{maintainCourseLevelsResultProvider.rowIdBinding}", "#{courseLevel.course_id}"},
		{"#{maintainCourseLevelsResultProvider.array}", "#{MaintainCLDefaultviewView.getCourseLevels.result.courseLevels}"},
	};
	private static final String[][] SETCOURSELEVEL_PROPERTY_BINDINGS = new String[][] {
		{"#{setCourseLevel.authCredentials.requiresAuth}", "true"},
		{"#{setCourseLevel.autoRefresh}", "false"},
		{"#{setCourseLevel.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainCL.WSD:setCourseLevel_WSD"},
		{"#{setCourseLevel.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setCourseLevel.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETCOURSELEVELS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseLevels.authCredentials.requiresAuth}", "true"},
		{"#{getCourseLevels.autoRefresh}", "true"},
		{"#{getCourseLevels.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainCL.WSD:getCourseLevels_WSD"},
		{"#{getCourseLevels.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCourseLevels.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] INSERTCOURSELEVEL_PROPERTY_BINDINGS = new String[][] {
		{"#{insertCourseLevel.authCredentials.requiresAuth}", "true"},
		{"#{insertCourseLevel.autoRefresh}", "false"},
		{"#{insertCourseLevel.parameters.insertCourseLevel.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertCourseLevel.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainCL.WSD:insertCourseLevel_WSD"},
		{"#{insertCourseLevel.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertCourseLevel.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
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

	public com.webmethods.caf.maintaincl.MaintainCL getMaintainCL()  {
		if (maintainCL == null) {
		    maintainCL = (com.webmethods.caf.maintaincl.MaintainCL)resolveExpression("#{MaintainCL}");
		}
		return maintainCL;
	}

	public String cLSetCLAndGetCLevels() {
		String course_id = getMaintainCourseLevelsResultProvider().getValue("course_id").toString();
		String course_desc = getMaintainCourseLevelsResultProvider().getValue("course_level_desc").toString();			
		String last_updated_by = com.webmethods.caf.faces.context.ServletFacesContext.getCurrentInstance().getExternalContext().getUserPrincipal().getName();
		    
		this.getSetCourseLevel().getParameters().getSetCourseLevel().setCourse_id_in(course_id);
		this.getSetCourseLevel().getParameters().getSetCourseLevel().setCourse_level_desc_in(course_desc);
		this.getSetCourseLevel().getParameters().getSetCourseLevel().setLast_updated_by(last_updated_by);
		    
		this.getSetCourseLevel().refresh();
		this.getGetCourseLevels().refresh();
	    
		return OUTCOME_OK;
	}

	public String cLInsertCLANDGetCLevels() {
	    this.getInsertCourseLevel().refresh();
	    this.getGetCourseLevels().refresh();
		return OUTCOME_OK;
	}

	public String clearAllErrorBooleans() {
		if(this.getGetCourseLevels()!=null)
		{
			this.clearGetterBoolean();
		}
		if(this.getSetCourseLevel()!=null)
		{
			this.clearSetterBoolean();
		}
		if(this.getInsertCourseLevel()!=null)
		{
			this.clearInserterBoolean();
		}
		return OUTCOME_OK;
	}

	public String clearGetterBoolean() {
	    resolveDataBinding(CLEARGETTERBOOLEAN_PROPERTY_BINDINGS, this, "clearGetterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String clearInserterBoolean() {
	    resolveDataBinding(CLEARINSERTERBOOLEAN_PROPERTY_BINDINGS, this, "clearInserterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String clearSetterBoolean() {
	    resolveDataBinding(CLEARSETTERBOOLEAN_PROPERTY_BINDINGS, this, "clearSetterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String refreshTable() {
	    this.getGetCourseLevels().refresh();
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.GetCourseLevels_WSC getGetCourseLevels()  {
		if (getCourseLevels == null) {
		    getCourseLevels = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.getcourselevels_wsd.GetCourseLevels_WSC)resolveExpression("#{GetCourseLevels}");
		}
	
	    resolveDataBinding(GETCOURSELEVELS_PROPERTY_BINDINGS, getCourseLevels, "getCourseLevels", false, false);
		return getCourseLevels;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.SetCourseLevel_WSC getSetCourseLevel()  {
		if (setCourseLevel == null) {
		    setCourseLevel = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.setcourselevel_wsd.SetCourseLevel_WSC)resolveExpression("#{SetCourseLevel}");
		}
	
	    resolveDataBinding(SETCOURSELEVEL_PROPERTY_BINDINGS, setCourseLevel, "setCourseLevel", false, false);
		return setCourseLevel;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.insertcourselevel_wsd.InsertCourseLevel_WSC getInsertCourseLevel()  {
		if (insertCourseLevel == null) {
		    insertCourseLevel = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintaincl.wsd.insertcourselevel_wsd.InsertCourseLevel_WSC)resolveExpression("#{InsertCourseLevel}");
		}
	
	    resolveDataBinding(INSERTCOURSELEVEL_PROPERTY_BINDINGS, insertCourseLevel, "insertCourseLevel", false, false);
		return insertCourseLevel;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getMaintainCourseLevelsResultProvider()  {
		if (maintainCourseLevelsResultProvider == null) {
		    maintainCourseLevelsResultProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{maintainCourseLevelsResultProvider}");
		}
	
	    resolveDataBinding(MAINTAINCOURSELEVELSRESULTPROVIDER_PROPERTY_BINDINGS, maintainCourseLevelsResultProvider, "maintainCourseLevelsResultProvider", false, false);
		return maintainCourseLevelsResultProvider;
	}
	
}