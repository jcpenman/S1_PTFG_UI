/**
 * 
 */
package com.webmethods.caf.learnersearch;

import com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended;
import com.webmethods.caf.portlet.IPortletURL;
import java.util.*;
import javax.faces.component.*;
/**
 * @author Neil
 *
 */

public class LearnerSearchDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.learnersearch.LearnerSearch learnerSearch = null;
	private static final String[][] ACCEPTANDOPENTASK_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARFORM_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARSIMPLESEARCH_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARTASKSEARCH_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery_WSC simpleLearnerSearchQuery = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery_WSC taskLearnerSearchQuery = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider learnerContentProvider = null;
	private static final String[][] LEARNERCONTENTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{learnerContentProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchResultsList"},
		{"#{learnerContentProvider.rowVariable}", "finalList"},
		{"#{learnerContentProvider.rowIdBinding}", "#{finalList.rowID}"},
		{"#{learnerContentProvider.array}", "#{LearnerSearchDefaultviewView.taskLearnerSearchQuery.result.finalList}"},
		{"#{learnerContentProvider.parentIdBinding}", "#{finalList.parentRowID}"},
	};
	private static final String[][] SIMPLELEARNERSEARCHQUERY_PROPERTY_BINDINGS = new String[][] {
		{"#{simpleLearnerSearchQuery.authCredentials.requiresAuth}", "true"},
		{"#{simpleLearnerSearchQuery.autoRefresh}", "false"},
		{"#{simpleLearnerSearchQuery.socketTimeout}", "30000"},
		{"#{simpleLearnerSearchQuery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Search.WSD:SimpleLearnerSearchQuery_WSD"},
		{"#{simpleLearnerSearchQuery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{simpleLearnerSearchQuery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] TASKLEARNERSEARCHQUERY_PROPERTY_BINDINGS = new String[][] {
		{"#{taskLearnerSearchQuery.authCredentials.requiresAuth}", "true"},
		{"#{taskLearnerSearchQuery.autoRefresh}", "false"},
		{"#{taskLearnerSearchQuery.socketTimeout}", "30000"},
		{"#{taskLearnerSearchQuery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{taskLearnerSearchQuery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{taskLearnerSearchQuery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Search.WSD:TaskLearnerSearchQuery_WSD"},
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

	public com.webmethods.caf.learnersearch.LearnerSearch getLearnerSearch()  {
		if (learnerSearch == null) {
		    learnerSearch = (com.webmethods.caf.learnersearch.LearnerSearch)resolveExpression("#{LearnerSearch}");
		}
		return learnerSearch;
	}

	public String getTaskTypeID() throws Exception
	{
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
	    task1.setTaskID(getCurrentTaskID());
	    
	    String taskTypeID = task1.getTaskTypeID();
	    
		return taskTypeID;
		
	}

	/**
	 * Getter method for the control with id='LearnerSearchForm'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlForm getLearnerSearchForm()  {
		return (com.webmethods.caf.faces.component.standard.HtmlForm)findComponentInRoot("LearnerSearchForm");
	}

	/**
	 * Getter method for the control with id='LearnerSearchForm:LearnerSimpleSearchClear'
	 */
	public com.webmethods.caf.faces.component.panel.StaticCell getLearnerSimpleSearchClear()  {
		return (com.webmethods.caf.faces.component.panel.StaticCell)findComponentInRoot("LearnerSearchForm:LearnerSimpleSearchClear");
	}

	/**
	 * Getter method for the control with id='LearnerSearchForm:LearnerTaskSearchClear'
	 */
	public com.webmethods.caf.faces.component.panel.StaticCell getLearnerTaskSearchClear()  {
		return (com.webmethods.caf.faces.component.panel.StaticCell)findComponentInRoot("LearnerSearchForm:LearnerTaskSearchClear");
	}

	public void acceptAndOpenTask() throws Exception {
		//super.acceptAndOpenTask();
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
	    task1.setTaskID(getCurrentTaskID());
	    try {
	    	task1.acceptTask();
	    } catch (Exception ex) 
	    {
	    	
	    }
	    openTask();
	}

	/**
	 * Opens task details
	 */
	public void openTask() throws Exception {
		//super.openTask();
		IPortletURL portletURL = createRenderUrl();
		portletURL.clearParameters();
		portletURL.clearState();
		String taskTypeID = getTaskTypeID();
		
		if (taskTypeID.equals("41980F48-93E7-8E9B-AF58-3781AC402679")) {
			portletURL.setBaseURL("spt.pages.tasks.la.view");
			portletURL.setPortlet("spt.pages.tasks.la.view.portlet");
		}
		if (taskTypeID.equals("A8F71658-E953-C566-065B-ED93D2AA172E")) {
			portletURL.setBaseURL("spt.pages.tasks.laqa.view");
			portletURL.setPortlet("spt.pages.tasks.laqa.view.portlet");
		}
		if (taskTypeID.equals("B81457B4-ACD8-E027-F8FB-D537B24463E9")) {
			portletURL.setBaseURL("spt.pages.tasks.lc.view");
			portletURL.setPortlet("spt.pages.tasks.lc.view.portlet");
		}
		if (taskTypeID.equals("EC7D6645-E2B1-A107-CF16-49500844321D")) {
			portletURL.setBaseURL("spt.pages.tasks.lcqa.view");
			portletURL.setPortlet("spt.pages.tasks.lcqa.view.portlet");
		}
		if (taskTypeID.equals("664E5940-658C-B555-9BE0-18F89FEF5C8D")) {
			portletURL.setBaseURL("spt.pages.tasks.pc.view");
			portletURL.setPortlet("spt.pages.tasks.pc.view.portlet");
		}
		if (taskTypeID.equals("0ACD325B-E1ED-A864-FA67-E87BFFD60BF0")) {
			portletURL.setBaseURL("spt.pages.tasks.pcqa.view");
			portletURL.setPortlet("spt.pages.tasks.pcqa.view.portlet");
		}


		portletURL.setParameter("taskID", getCurrentTaskID());
		IPortletURL finishURL = createActionUrl();
		finishURL.setGlobalParameter(IPortletURL.GLOBAL_PARAMETER_KEEP_STATE, "true");
		finishURL.setTargetAction("#{activePageBean.taskSearchProvider.refresh}");
		portletURL.setParameter("finishUrl", finishURL.toString());
		getFacesContext().getExternalContext().redirect(portletURL.toString());
	}		

    public String clearSimpleSearch() {
	
			recursiveReset(getLearnerSimpleSearchClear());	    
			//return OUTCOME_OK;
		return OUTCOME_OK;
	}

	public String clearTaskSearch() {
		recursiveReset(getLearnerTaskSearchClear());	    
		//return OUTCOME_OK;
	return OUTCOME_OK;
	}

	private String getCurrentTaskID()
    {
        return (String)resolveExpression("#{LearnerSearchDefaultviewView.learnerContentProvider.taskID}");
    }

    /*
	 * Iterates through all the controls and resets their values to an empty string
	 */
	@SuppressWarnings("unchecked")
	private void recursiveReset(javax.faces.component.UIComponent parent)
	{
		Iterator<UIComponent> children = parent.getChildren().iterator();
		while(children.hasNext())
		{
			UIComponent comp = children.next();
			if(comp instanceof UIInput)
			{
				((UIInput)comp).setValue("");
			}
			else
			{
				recursiveReset(comp);
			}
		}
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery_WSC getSimpleLearnerSearchQuery()  {
		if (simpleLearnerSearchQuery == null) {
		    simpleLearnerSearchQuery = (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simplelearnersearchquery_wsd.SimpleLearnerSearchQuery_WSC)resolveExpression("#{SimpleLearnerSearchQuery}");
		}
	
	    resolveDataBinding(SIMPLELEARNERSEARCHQUERY_PROPERTY_BINDINGS, simpleLearnerSearchQuery, "simpleLearnerSearchQuery", false, false);
		return simpleLearnerSearchQuery;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery_WSC getTaskLearnerSearchQuery()  {
		if (taskLearnerSearchQuery == null) {
		    taskLearnerSearchQuery = (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.tasklearnersearchquery_wsd.TaskLearnerSearchQuery_WSC)resolveExpression("#{TaskLearnerSearchQuery}");
		}
	
	    resolveDataBinding(TASKLEARNERSEARCHQUERY_PROPERTY_BINDINGS, taskLearnerSearchQuery, "taskLearnerSearchQuery", false, false);
		return taskLearnerSearchQuery;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getLearnerContentProvider()  {
		if (learnerContentProvider == null) {
		    learnerContentProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{learnerContentProvider}");
		}
	
	    resolveDataBinding(LEARNERCONTENTPROVIDER_PROPERTY_BINDINGS, learnerContentProvider, "learnerContentProvider", false, false);
		return learnerContentProvider;
	}


		
	
}