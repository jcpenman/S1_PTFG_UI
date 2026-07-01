/**
 * 
 */
package com.webmethods.caf.providersearch;

import java.util.Iterator;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;

import com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended;
import com.webmethods.caf.portlet.IPortletURL;

/**
 * @author Neil
 *
 */

public class ProviderSearchDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.providersearch.ProviderSearch providerSearch = null;
	private static final String[][] ACCEPTANDOPENTASK_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARSIMPLESEARCH_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEARTASKSEARCH_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simpleprovidersearchquery_wsd.SimpleProviderSearchQuery_WSC simpleProviderSearchQuery = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery_WSC taskProviderSearchQuery = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider providerContentProvider = null;
	private static final String[][] PROVIDERCONTENTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{providerContentProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchResultsList"},
		{"#{providerContentProvider.rowVariable}", "finalList"},
		{"#{providerContentProvider.rowIdBinding}", "#{finalList.rowID}"},
		{"#{providerContentProvider.array}", "#{ProviderSearchDefaultviewView.taskProviderSearchQuery.result.finalList}"},
		{"#{providerContentProvider.parentIdBinding}", "#{finalList.parentRowID}"},
	};
	private static final String[][] SIMPLEPROVIDERSEARCHQUERY_PROPERTY_BINDINGS = new String[][] {
		{"#{simpleProviderSearchQuery.authCredentials.requiresAuth}", "true"},
		{"#{simpleProviderSearchQuery.autoRefresh}", "false"},
		{"#{simpleProviderSearchQuery.socketTimeout}", "30000"},
		{"#{simpleProviderSearchQuery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Search.WSD:SimpleProviderSearchQuery_WSD"},
		{"#{simpleProviderSearchQuery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{simpleProviderSearchQuery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] TASKPROVIDERSEARCHQUERY_PROPERTY_BINDINGS = new String[][] {
		{"#{taskProviderSearchQuery.authCredentials.requiresAuth}", "true"},
		{"#{taskProviderSearchQuery.autoRefresh}", "false"},
		{"#{taskProviderSearchQuery.socketTimeout}", "30000"},
		{"#{taskProviderSearchQuery.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Search.WSD:TaskProviderSearchQuery_WSD"},
		{"#{taskProviderSearchQuery.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{taskProviderSearchQuery.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.providersearch.ProviderSearch getProviderSearch()  {
		if (providerSearch == null) {
		    providerSearch = (com.webmethods.caf.providersearch.ProviderSearch)resolveExpression("#{ProviderSearch}");
		}
		return providerSearch;
	}

	public String getTaskTypeID() throws Exception
	{
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
	    task1.setTaskID(getCurrentTaskID());
	    
	    String taskTypeID = task1.getTaskTypeID();
	    
		return taskTypeID;
		
	}

	/**
	 * Getter method for the control with id='ProviderSearchForm:ProviderSimpleSearchClear'
	 */
	public com.webmethods.caf.faces.component.panel.StaticCell getProviderSimpleSearchClear()  {
		return (com.webmethods.caf.faces.component.panel.StaticCell)findComponentInRoot("ProviderSearchForm:ProviderSimpleSearchClear");
	}

	/**
	 * Getter method for the control with id='ProviderSearchForm:ProviderTaskSearchClear'
	 */
	public com.webmethods.caf.faces.component.panel.StaticCell getProviderTaskSearchClear()  {
		return (com.webmethods.caf.faces.component.panel.StaticCell)findComponentInRoot("ProviderSearchForm:ProviderTaskSearchClear");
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

	public String clearSimpleSearch() {
	    // TODO: implement java method
		recursiveReset(getProviderSimpleSearchClear());	
		return OUTCOME_OK;
	}

	public String clearTaskSearch() {
	    // TODO: implement java method
		recursiveReset(getProviderTaskSearchClear());		    
		return OUTCOME_OK;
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

    private String getCurrentTaskID()
	{
	    return (String)resolveExpression("#{ProviderSearchDefaultviewView.providerContentProvider.taskID}");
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

	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simpleprovidersearchquery_wsd.SimpleProviderSearchQuery_WSC getSimpleProviderSearchQuery()  {
		if (simpleProviderSearchQuery == null) {
		    simpleProviderSearchQuery = (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.simpleprovidersearchquery_wsd.SimpleProviderSearchQuery_WSC)resolveExpression("#{SimpleProviderSearchQuery}");
		}
	
	    resolveDataBinding(SIMPLEPROVIDERSEARCHQUERY_PROPERTY_BINDINGS, simpleProviderSearchQuery, "simpleProviderSearchQuery", false, false);
		return simpleProviderSearchQuery;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery_WSC getTaskProviderSearchQuery()  {
		if (taskProviderSearchQuery == null) {
		    taskProviderSearchQuery = (com.webmethods.caf.is.wsclient.steps_pt_ui.search.wsd.taskprovidersearchquery_wsd.TaskProviderSearchQuery_WSC)resolveExpression("#{TaskProviderSearchQuery}");
		}
	
	    resolveDataBinding(TASKPROVIDERSEARCHQUERY_PROPERTY_BINDINGS, taskProviderSearchQuery, "taskProviderSearchQuery", false, false);
		return taskProviderSearchQuery;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getProviderContentProvider()  {
		if (providerContentProvider == null) {
		    providerContentProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{providerContentProvider}");
		}
	
	    resolveDataBinding(PROVIDERCONTENTPROVIDER_PROPERTY_BINDINGS, providerContentProvider, "providerContentProvider", false, false);
		return providerContentProvider;
	}	    
	
}