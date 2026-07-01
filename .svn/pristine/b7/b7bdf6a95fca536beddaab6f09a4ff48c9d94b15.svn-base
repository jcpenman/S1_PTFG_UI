/**
 * 
 */
package com.webmethods.caf.maintainqa;

/**
 * @author Neil
 *
 */

public class MaintainQADefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.maintainqa.MaintainQA maintainQA = null;
	private static final String[][] QAUSERSETANDGET_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETQAUSERSCONTENTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getQAUsersContentProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.gusrs_wsd_rpc.qa_cursor"},
		{"#{getQAUsersContentProvider.rowVariable}", "qa_cursor"},
		{"#{getQAUsersContentProvider.rowIdBinding}", "#{qa_cursor.username}"},
		{"#{getQAUsersContentProvider.array}", "#{MaintainQADefaultviewView.getQAUsers.result.qa_cursor}"},
	};
	private static final String[][] QALEVELSET_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] QASETUSERANDGETUSERS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARERRORBOOLEANSANDREFRESH_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainQADefaultviewView.setQAUser.result.error_boolean}", "\'\'"},
		{"#{MaintainQADefaultviewView.getQAUsers.result.error_boolean}", "\'\'"},
		{"#{MaintainQADefaultviewView.getQAUsers.refresh}", null},
	};
	private static final String[][] REFRESHTABLE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARSETTERBOOLEAN_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainQADefaultviewView.setQAUser.result.error_boolean}", "\'\'"},
	};
	private static final String[][] CLEARGETTERBOOLEAN_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainQADefaultviewView.getQAUsers.result.error_boolean}", "\'\'"},
	};
	private static final String[][] CLEARERRORBOOLEANS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] UPDATESELECTEDROW_PROPERTY_BINDINGS = new String[][] {
		{"#{MaintainQADefaultviewView.setQAUser.parameters.setQAUser.username}", "#{MaintainQADefaultviewView.getQAUsersContentProvider.selectedRows[0].username}"},
		{"#{MaintainQADefaultviewView.setQAUser.parameters.setQAUser.qa_level}", "#{MaintainQADefaultviewView.getQAUsersContentProvider.selectedRows[0].qa_level}"},
		{"#{MaintainQADefaultviewView.setQAUser.parameters.setQAUser.last_updated_by}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{MaintainQADefaultviewView.setQAUser.refresh}", null},
		{"#{MaintainQADefaultviewView.getQAUsers.refresh}", null},
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.getqausers_wsd.GetQAUsers_WSC getQAUsers = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.setqauser_wsd.SetQAUser_WSC setQAUser = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider userQAProvider = null;
	private static final String[][] USERQAPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{userQAProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.getqausers_wsd.qa_cursor"},
		{"#{userQAProvider.rowVariable}", "qa_cursor"},
		{"#{userQAProvider.rowIdBinding}", "#{qa_cursor.username}"},
		{"#{userQAProvider.array}", "#{MaintainQADefaultviewView.getQAUsers.result.qa_cursor}"},
	};
	private static final String[][] GETQAUSERS_PROPERTY_BINDINGS = new String[][] {
		{"#{getQAUsers.authCredentials.requiresAuth}", "true"},
		{"#{getQAUsers.autoRefresh}", "true"},
		{"#{getQAUsers.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainQA.WSD:getQAUsers_WSD"},
		{"#{getQAUsers.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getQAUsers.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETQAUSER_PROPERTY_BINDINGS = new String[][] {
		{"#{setQAUser.authCredentials.requiresAuth}", "true"},
		{"#{setQAUser.autoRefresh}", "false"},
		{"#{setQAUser.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainQA.WSD:setQAUser_WSD"},
		{"#{setQAUser.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setQAUser.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.maintainqa.MaintainQA getMaintainQA()  {
		if (maintainQA == null) {
		    maintainQA = (com.webmethods.caf.maintainqa.MaintainQA)resolveExpression("#{MaintainQA}");
		}
		return maintainQA;
	}

	public String clearErrorBooleans() {
	    if(this.getGetQAUsers()!=null)
	    {
			this.clearGetterBoolean();	    
	    }
	    if(this.getSetQAUser()!=null)
	    {
	   	    this.clearSetterBoolean();	    	
	    }
	    return OUTCOME_OK;
	}

	public String clearGetterBoolean() {
	    resolveDataBinding(CLEARGETTERBOOLEAN_PROPERTY_BINDINGS, this, "clearGetterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String clearSetterBoolean() {
	    resolveDataBinding(CLEARSETTERBOOLEAN_PROPERTY_BINDINGS, this, "clearSetterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String qALevelSet() {
	    resolveDataBinding(QALEVELSET_PROPERTY_BINDINGS, this, "qALevelSet.this", true, false);
		return OUTCOME_OK;
	}

	public String qASetUserAndGetUsers() {
	    clearErrorBooleans();
	    String username = this.getUserQAProvider().getValue("username").toString();
	    String qa_level = this.getUserQAProvider().getValue("qa_level").toString();
	    String last_updated_by = com.webmethods.caf.faces.context.ServletFacesContext.getCurrentInstance().getExternalContext().getUserPrincipal().getName();
	    
	    getSetQAUser().getParameters().getSetQAUser().setUsername(username);
	    getSetQAUser().getParameters().getSetQAUser().setQa_level(qa_level);
	    getSetQAUser().getParameters().getSetQAUser().setLast_updated_by(last_updated_by);
	    
	    getSetQAUser().refresh();
	    getGetQAUsers().refresh();
	    return OUTCOME_OK;
	}

	public String updateSelectedRow() {
	    resolveDataBinding(UPDATESELECTEDROW_PROPERTY_BINDINGS, this, "updateSelectedRow.this", true, false);
		return OUTCOME_OK;
	}

	public String refreshTable() {
	    clearErrorBooleans();
	    this.getGetQAUsers().refresh();
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.getqausers_wsd.GetQAUsers_WSC getGetQAUsers()  {
		if (getQAUsers == null) {
		    getQAUsers = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.getqausers_wsd.GetQAUsers_WSC)resolveExpression("#{GetQAUsers}");
		}
	
	    resolveDataBinding(GETQAUSERS_PROPERTY_BINDINGS, getQAUsers, "getQAUsers", false, false);
		return getQAUsers;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.setqauser_wsd.SetQAUser_WSC getSetQAUser()  {
		if (setQAUser == null) {
		    setQAUser = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainqa.wsd.setqauser_wsd.SetQAUser_WSC)resolveExpression("#{SetQAUser}");
		}
	
	    resolveDataBinding(SETQAUSER_PROPERTY_BINDINGS, setQAUser, "setQAUser", false, false);
		return setQAUser;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getUserQAProvider()  {
		if (userQAProvider == null) {
		    userQAProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{userQAProvider}");
		}
	
	    resolveDataBinding(USERQAPROVIDER_PROPERTY_BINDINGS, userQAProvider, "userQAProvider", false, false);
		return userQAProvider;
	}
	
}