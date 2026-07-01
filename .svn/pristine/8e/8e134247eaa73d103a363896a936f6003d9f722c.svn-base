/**
 * 
 */
package com.webmethods.caf.stepsptcustominboxinboxbar;

/**
 * @author Neil
 *
 */

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import com.webmethods.caf.faces.data.object.DateRange;
import com.webmethods.caf.faces.search.saved.DboSavedSearchProvider;
import com.webmethods.caf.faces.search.saved.ISavedSearchProvider;
import com.webmethods.caf.faces.search.query.ISearchQuery;

public class StepsPTCustomInboxInboxBarDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxBarPageBean {
 
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;

	private com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider taskPriorityMapProvider = null;

	private com.webmethods.caf.stepsptcustominboxinboxbar.StepsPTCustomInboxInboxBar stepsPTCustomInboxInboxBar = null;

	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider taskStatusProvider = null;

	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider applicationTypesProvider = null;

	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatus_WSC getAppStatus = null;

	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getapptypes_wsd.GetAppTypes_WSC getAppTypes = null;

	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};

	public static String[][] SEARCH_QUERY_PROPERTIES = new String[][] {
			{ "referenceID.operator", "=" },
			{ "referenceID.field", "taskData.referenceID" },
			{ "name.field", "taskData.name" }, { "name.operator", "like" },
			{ "dob.field", "taskData.dob" }, { "dob.operator", "=" },
			{ "postcode.field", "taskData.postcode" },
			{ "postcode.operator", "=" },
			{ "taskStatus.field", "taskData.taskStatus" },
			{ "taskStatus.operator", "=" },
			{ "taskType.field", "taskData.taskType" },
			{ "taskType.operator", "=" } };

	private static final String[][] TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskPriorityMapProvider.labelFieldName}", "label"},
		{"#{TaskPriorityMapProvider.array}", "#{TaskDisplayProvider.taskPriorityItems}"},
		{"#{TaskPriorityMapProvider.valueFieldName}", "value"},
	};

	private static final String[][] TASKSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{taskStatusProvider.rowVariable}", "result"},
		{"#{taskStatusProvider.valueBinding}", "#{result.value}"},
		{"#{taskStatusProvider.labelBinding}", "#{result.label}"},
		{"#{taskStatusProvider.array}", "#{StepsPTCustomInboxInboxBarDefaultviewView.getAppStatus.result.taskStatus}"},
	};

	private static final String[][] APPLICATIONTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{applicationTypesProvider.rowVariable}", "result"},
		{"#{applicationTypesProvider.valueBinding}", "#{result.value}"},
		{"#{applicationTypesProvider.labelBinding}", "#{result.label}"},
		{"#{applicationTypesProvider.array}", "#{StepsPTCustomInboxInboxBarDefaultviewView.getAppTypes.result.applicationTypes}"},
	};

	private static final String[][] GETAPPSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatus.authCredentials.requiresAuth}", "true"},
		{"#{getAppStatus.autoRefresh}", "true"},
		{"#{getAppStatus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:getAppStatus_WSD"},
		{"#{getAppStatus.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAppStatus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};

	private static final String[][] GETAPPTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppTypes.authCredentials.requiresAuth}", "true"},
		{"#{getAppTypes.autoRefresh}", "true"},
		{"#{getAppTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAppTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAppTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:getAppTypes_WSD"},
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

	public com.webmethods.caf.stepsptcustominboxinboxbar.StepsPTCustomInboxInboxBar getStepsPTCustomInboxInboxBar()  {
		if (stepsPTCustomInboxInboxBar == null) {
		    stepsPTCustomInboxInboxBar = (com.webmethods.caf.stepsptcustominboxinboxbar.StepsPTCustomInboxInboxBar)resolveExpression("#{StepsPTCustomInboxInboxBar}");
		}
		return stepsPTCustomInboxInboxBar;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatus_WSC getGetAppStatus()  {
		if (getAppStatus == null) {
		    getAppStatus = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatus_WSC)resolveExpression("#{GetAppStatus}");
		}
	
	    resolveDataBinding(GETAPPSTATUS_PROPERTY_BINDINGS, getAppStatus, "getAppStatus", false, false);
		return getAppStatus;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getapptypes_wsd.GetAppTypes_WSC getGetAppTypes()  {
		if (getAppTypes == null) {
		    getAppTypes = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getapptypes_wsd.GetAppTypes_WSC)resolveExpression("#{GetAppTypes}");
		}
	
	    resolveDataBinding(GETAPPTYPES_PROPERTY_BINDINGS, getAppTypes, "getAppTypes", false, false);
		return getAppTypes;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTaskStatusProvider()  {
		if (taskStatusProvider == null) {
		    taskStatusProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TaskStatusProvider}");
		}
	
	    resolveDataBinding(TASKSTATUSPROVIDER_PROPERTY_BINDINGS, taskStatusProvider, "taskStatusProvider", false, false);
		return taskStatusProvider;
	}

	public void setTaskStatusProvider(com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider taskStatusProvider)  {
		this.taskStatusProvider = taskStatusProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getApplicationTypesProvider()  {
		if (applicationTypesProvider == null) {
		    applicationTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ApplicationTypesProvider}");
		}
	
	    resolveDataBinding(APPLICATIONTYPESPROVIDER_PROPERTY_BINDINGS, applicationTypesProvider, "applicationTypesProvider", false, false);
		return applicationTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider getTaskPriorityMapProvider()  {
		if (taskPriorityMapProvider == null) {
		    taskPriorityMapProvider = (com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider)resolveExpression("#{TaskPriorityMapProvider}");
		}
	
	    resolveDataBinding(TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS, taskPriorityMapProvider, null, false, true);
		return taskPriorityMapProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.search.BaseSearchBarPageBean#getSavedSearchProvider()
	 */
	public ISavedSearchProvider getSavedSearchProvider() {
		if (fSavedSearchProvider == null) {
			fSavedSearchProvider = new DboSavedSearchProvider(getSearchQueryFactory(), "StepsPTCustomInbox Saved Searches" );
		}
		return fSavedSearchProvider;
	}
	
	@SuppressWarnings("unchecked")
	public DateRange getCreatedRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "createdDateRange" );
	}

	@SuppressWarnings("unchecked")
	public void setCreatedRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "createdDateRange", newVal );
	}

	@SuppressWarnings("unchecked")
	public DateRange getModifiedRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "modifiedDateRange" );
	}
	
	@SuppressWarnings("unchecked")
	public void setModifiedRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "modifiedDateRange", newVal );
	}
	
	@SuppressWarnings("unchecked")
	public DateRange getExpiredRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "expirationDateRange" );
	}
	
	@SuppressWarnings("unchecked")
	public void setExpiredRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "expirationDateRange", newVal );
	}
	
	@SuppressWarnings("unchecked")
	public Boolean getAcceptedByCurrentUser() {
		Boolean retVal = null;
		Object o = getActiveSearchQuery().getRefineFields().get( "acceptedByCurrentUser" ); //$NON-NLS-1$
		if( o != null && o instanceof Boolean ) {
			retVal = ((Boolean)o);
		}
		return retVal;
	}
	
	@SuppressWarnings("unchecked")
	public void setAcceptedByCurrentUser( Boolean newVal ) {
		// Only store a true value, false value is stored as null
		// (to prevent only displaying search results where acceptedByCurrent is false)
		if( newVal != null && newVal.booleanValue() ) {
			// 
			getActiveSearchQuery().getRefineFields().put( "acceptedByCurrentUser", newVal ); //$NON-NLS-1$
		}
		else {
			getActiveSearchQuery().getRefineFields().remove( "acceptedByCurrentUser" ); //$NON-NLS-1$
		}
	}
	
	public String doSearch() {
		return getSearchBarControl().getControlBean().constructSearchQueryString();
	}

	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
	}
	
	protected boolean isDateRangeSet( DateRange range ) {
		if( range == null ) {
			return false;
		}
		if( range.getRelativeRange() == null ) {
			return false;
		}
		// range is non empty if it isn't set to "All"
		boolean setToAll = range.getRelativeRange() == DateRange.FIXED && range.getFixedRange() == 0L;
		return !setToAll;
	}

	@SuppressWarnings("unchecked")
	public void loadSearchQueryDefaults(ISearchQuery searchQuery) {
		super.loadSearchQueryDefaults(searchQuery);
		// assign default search query properties
		for (int i = 0; i < SEARCH_QUERY_PROPERTIES.length; i++) {
			String[] properties = SEARCH_QUERY_PROPERTIES[i];
			searchQuery.getRefineFields().put(properties[0], properties[1]);
		}
	}	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void beforeInvokeApplication() {
		super.beforeInvokeApplication();
		
		//This code sends to upper case all search fields so that the caseworker can
		//input search criteria without having to consider case
		
		Map searchFields = this.getActiveSearchQuery().getRefineFields();
		Set entries = searchFields.entrySet();
		Iterator iter = entries.iterator();
		while(iter.hasNext())
		{
			Map.Entry entry = (Map.Entry)iter.next();
			Object key = entry.getKey();
			Object value = entry.getValue();
			//Exclude operator and field keys and also task status and type which are case sensitive
			if(key.toString().indexOf(".operator")==-1&&key.toString().indexOf(".field")==-1&&!key.toString().equals("taskType")&&!key.toString().equals("taskStatus"))
			{
				searchFields.put(key, value.toString().toUpperCase());				
			}
		}
	}

	@SuppressWarnings({ "unused", "unchecked" })
	private void logSearchFields()
	{
		//This is a utility method which can be used to log the contents of the search fields
		Map searchFields = this.getActiveSearchQuery().getRefineFields();
		Set entries = searchFields.entrySet();
		Iterator iter = entries.iterator();
		while(iter.hasNext())
		{
			Map.Entry entry = (Map.Entry)iter.next();
			Object key = entry.getKey();
			Object value = entry.getValue();
			log("key: "+key+" value: "+value);			
		}		
	}	
}