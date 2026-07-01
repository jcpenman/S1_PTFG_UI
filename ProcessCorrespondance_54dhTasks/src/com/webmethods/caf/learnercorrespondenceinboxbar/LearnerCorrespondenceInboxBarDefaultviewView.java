/**
 * 
 */
package com.webmethods.caf.learnercorrespondenceinboxbar;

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
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "LearnerCorrespondenceInboxBarDefaultviewView")
@RequestScoped
@DTManagedBean(displayName = "LearnerCorrespondenceInboxBar/default", beanType = BeanType.PAGE)
public class LearnerCorrespondenceInboxBarDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxBarPageBean {
 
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
			fSavedSearchProvider = new DboSavedSearchProvider(getSearchQueryFactory(), "Learner Correspondence Saved Searches" );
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

	private com.webmethods.caf.learnercorrespondenceinboxbar.LearnerCorrespondenceInboxBar learnerCorrespondenceInboxBar = null;

	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAppStatusResultProvider = null;

	private static final String[][] GETAPPSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatus.autoRefresh}", "true"},
		{"#{getAppStatus.endpointAddress}", "#{LearnerCorrespondenceInboxBarDefaultviewView.learnerCorrespondenceInboxBar.integrationServerURL}#{environment[\"wsclient-getappstatus\"]}"},
	};

	public static String[][] SEARCH_QUERY_PROPERTIES = new String[][] {{"taskStatus.field", "taskData.taskStatus"},{"taskStatus.operator", "="},{"taskType.field", "taskData.taskType"},{"taskType.operator", "="},{"name.field", "taskData.name"},{"name.operator", "like"},{"postcode.field", "taskData.postcode"},{"postcode.operator", "="},{"dob.field", "taskData.dob"},{"dob.operator", "="},{"ilRefNum.operator", "="},{"ilRefNum.field", "correspondence.ilRefNum"},{"referenceID.operator", "="},{"referenceID.field", "taskData.referenceID"},
	};

	private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatusLC_WSD getAppStatusLC = null;

	private static final String[][] GETAPPSTATUSRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatusResultProvider.rowVariable}", "result"},
		{"#{getAppStatusResultProvider.valueBinding}", "#{result.value}"},
		{"#{getAppStatusResultProvider.labelBinding}", "#{result.label}"},
		{"#{getAppStatusResultProvider.array}", "#{LearnerCorrespondenceInboxBarDefaultviewView.getAppStatusLC.result.taskStatus}"},
	};

	private static final String[][] GETAPPSTATUSLC_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatusLC.authCredentials.requiresAuth}", "true"},
		{"#{getAppStatusLC.autoRefresh}", "true"},
		{"#{getAppStatusLC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Tasks.WSD:getAppStatus_WSD"},
		{"#{getAppStatusLC.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAppStatusLC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};

	private java.lang.String inboxTitle;

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		  //Get the task type from the preference if necessary
		    String taskType = this.getTaskTypeForRefineFields();
		    //Update the refine fields with that value
		    if (taskType != null) {
		    	Map<String, Object> searchFields = this.getActiveSearchQuery().getRefineFields();
				searchFields.put("taskType", taskType);		
		    }
		    
		    this.setInboxTitle(taskType);
		    
		    this.doSearch();
		    
		    
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.learnercorrespondenceinboxbar.LearnerCorrespondenceInboxBar getLearnerCorrespondenceInboxBar()  {
		if (learnerCorrespondenceInboxBar == null) {
		    learnerCorrespondenceInboxBar = (com.webmethods.caf.learnercorrespondenceinboxbar.LearnerCorrespondenceInboxBar)resolveExpression("#{LearnerCorrespondenceInboxBar}");
		}
		return learnerCorrespondenceInboxBar;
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

	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatusLC_WSD getGetAppStatusLC()  {
		if (getAppStatusLC == null) {
		    getAppStatusLC = (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.getappstatus_wsd.GetAppStatusLC_WSD)resolveExpression("#{GetAppStatusLC}");
		}
	
	    resolveDataBinding(GETAPPSTATUSLC_PROPERTY_BINDINGS, getAppStatusLC, "getAppStatusLC", false, false);
		return getAppStatusLC;
	}

	public java.lang.String getInboxTitle()  {
		
		return inboxTitle;
	}

	public void setInboxTitle(java.lang.String inboxTitle)  {
		this.inboxTitle = inboxTitle;
	}
	
	private String getTaskTypeForRefineFields() {
		String taskType = null;

		// Get the taskType preference if any
		try {
			taskType = this.getLearnerCorrespondenceInboxBar().getTaskType();
		
			
		} catch (Exception ex) {
			log("Exception in LearnerCorrespondanceInboxBarDefaultviewView.getTaskTypeForRefineFields()");
			log(ex.toString());
		}
		
		return taskType;
	}
}