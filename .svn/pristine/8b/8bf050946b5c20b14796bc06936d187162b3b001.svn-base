/**
 * 
 */
package com.webmethods.caf.learnerapplicationinboxbar;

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

public class LearnerApplicationInboxBarDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxBarPageBean {
 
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

	private static final String[][] TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskPriorityMapProvider.labelFieldName}", "label"},
		{"#{TaskPriorityMapProvider.array}", "#{TaskDisplayProvider.taskPriorityItems}"},
		{"#{TaskPriorityMapProvider.valueFieldName}", "value"},
	};
	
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
			fSavedSearchProvider = new DboSavedSearchProvider(getSearchQueryFactory(), "Learner Application Saved Searches" );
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
	
	public String doSearch() {
		return getSearchBarControl().getControlBean().constructSearchQueryString();
	}

	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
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
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};

	private com.webmethods.caf.learnerapplicationinboxbar.LearnerApplicationInboxBar learnerApplicationInboxBar = null;

	public static String[][] SEARCH_QUERY_PROPERTIES = new String[][] {{"ilarefnum.field", "application.application.sectionA.ilarefnum"},{"ilarefnum.operator", "="},{"name.field", "taskData.name"},{"name.operator", "like"},{"postcode.field", "taskData.postcode"},{"postcode.operator", "="},{"dob.field", "taskData.dob"},{"dob.operator", "="},{"taskStatus.field", "taskData.taskStatus"},{"taskStatus.operator", "="},{"taskType.field", "taskData.taskType"},{"taskType.operator", "="},{"referenceID.operator", "="},{"referenceID.field", "taskData.referenceID"},
	};

	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAppStatusResultProvider = null;

	private static final String[][] GETAPPSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatus.autoRefresh}", "true"},
		{"#{getAppStatus.endpointAddress}", "#{LearnerApplicationInboxBarDefaultviewView.learnerApplicationInboxBar.integrationServerURL}#{environment[\"wsclient-getappstatus\"]}"},
	};

	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatusLA_WSC getAppStatusLA = null;

	private static final String[][] GETAPPSTATUSRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatusResultProvider.rowVariable}", "result"},
		{"#{getAppStatusResultProvider.valueBinding}", "#{result.value}"},
		{"#{getAppStatusResultProvider.labelBinding}", "#{result.label}"},
		{"#{getAppStatusResultProvider.array}", "#{LearnerApplicationInboxBarDefaultviewView.getAppStatusLA.result.taskStatus}"},
	};

	private static final String[][] GETAPPSTATUSLA_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatusLA.authCredentials.requiresAuth}", "true"},
		{"#{getAppStatusLA.autoRefresh}", "true"},
		{"#{getAppStatusLA.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:getAppStatus_WSD"},
		{"#{getAppStatusLA.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAppStatusLA.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.learnerapplicationinboxbar.LearnerApplicationInboxBar getLearnerApplicationInboxBar()  {
		if (learnerApplicationInboxBar == null) {
		    learnerApplicationInboxBar = (com.webmethods.caf.learnerapplicationinboxbar.LearnerApplicationInboxBar)resolveExpression("#{LearnerApplicationInboxBar}");
		}
		return learnerApplicationInboxBar;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getGetAppStatusResultProvider()  {
		if (getAppStatusResultProvider == null) {
		    getAppStatusResultProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{GetAppStatusResultProvider}");
		}
	
	    resolveDataBinding(GETAPPSTATUSRESULTPROVIDER_PROPERTY_BINDINGS, getAppStatusResultProvider, "getAppStatusResultProvider", false, false);
		return getAppStatusResultProvider;
	}

	public void setGetAppStatusResultProvider(com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAppStatusResultProvider)  {
		this.getAppStatusResultProvider = getAppStatusResultProvider;
	}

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

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatusLA_WSC getGetAppStatusLA()  {
		if (getAppStatusLA == null) {
		    getAppStatusLA = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatusLA_WSC)resolveExpression("#{GetAppStatusLA}");
		}
	
	    resolveDataBinding(GETAPPSTATUSLA_PROPERTY_BINDINGS, getAppStatusLA, "getAppStatusLA", false, false);
		return getAppStatusLA;
	}
}