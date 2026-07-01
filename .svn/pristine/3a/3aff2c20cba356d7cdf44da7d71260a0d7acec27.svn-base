/**
 * 
 */
package com.webmethods.caf.stepsptcustominboxinboxresults;

/**
 * @author Neil
 *
 */

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.html.HtmlPanelGroup;
import javax.faces.model.SelectItem;

import com.webmethods.caf.faces.component.dir.PrincipalPickerModalDialog;
import com.webmethods.caf.faces.component.util.ComponentUtils;
import com.webmethods.caf.faces.context.ContextUtils;
import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.task.ITaskInfo;
import com.webmethods.caf.faces.data.task.TaskDisplayProvider;
import com.webmethods.caf.faces.data.task.TaskProviderUtils;
import com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended;
import com.webmethods.caf.faces.data.task.impl.TaskSearchQueryTerm;
import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.caf.faces.data.task.*;

public class StepsPTCustomInboxInboxResultsDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxResultPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;

	private TaskDisplayProvider taskDisplayProvider = null;

	protected TaskSearchQueryTerm m_typeID = new TaskSearchQueryTerm();

	protected TaskContentProviderExtended m_taskContentProvider;

	protected PrincipalModel m_delegatePrincipal = null;

	private com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider taskTypeNameMapProvider = null;

	private com.webmethods.caf.faces.data.object.ListTableContentProvider selectedTaskInfosProvider = null;

	private com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended taskContentProviderExtended = null;

	private TaskDisplayProvider taskDisplayProviderForDialog = null;

	private com.webmethods.caf.stepsptcustominboxinboxresults.StepsPTCustomInboxInboxResults stepsPTCustomInboxInboxResults = null;

	private com.webmethods.caf.stepsptcustominboxinboxresults.StepsPTCustomInboxSearchProvider taskSearchProvider = null;

	private static final String[][] TASKTYPENAMEMAPPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskTypeNameMapProvider.labelFieldName}", "label"},
		{"#{TaskTypeNameMapProvider.array}", "#{TaskDisplayProvider.taskTypeItems}"},
		{"#{TaskTypeNameMapProvider.valueFieldName}", "value"},
	};
	
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProvider.taskInfo}", "#{row.taskInfo}"},
	};

	private static final String[][] SELECTEDTASKINFOSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SelectedTaskInfosProvider.list}", "#{activePageBean.selectedTaskInfos}"},
		{"#{SelectedTaskInfosProvider.rowVariable}", "varselectedTaskInfo"},
	};

	private static final String[][] TASKCONTENTPROVIDEREXTENDED_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskContentProviderExtended.taskID}", "#{row.taskID}"},
	};

	private static final String[][] TASKCONTENTPROVIDEREXTENDEDFORLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskContentProviderExtended.taskID}", "#{selectedTaskRow.taskID}"},
	};

	private static final String[][] TASKDISPLAYPROVIDERFORDIALOG_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProviderForDialog.taskID}", "#{selectedTaskRow.taskID}"},
	};
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] TASKSEARCHPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{taskSearchProvider.rowIdBinding}", "#{row.taskInfo.taskID}" },
			{ "#{taskSearchProvider.searchQuery.taskID.value}",
					"#{activePageBean.activeSearchQuery.refineFields.taskID}" },
			{ "#{taskSearchProvider.searchQuery.priority.value}",
					"#{activePageBean.activeSearchQuery.refineFields.priority}" },
			{ "#{taskSearchProvider.searchQuery.createdDateRange}",
					"#{activePageBean.activeSearchQuery.refineFields.createdDateRange}" },
			{ "#{taskSearchProvider.searchQuery.modifiedDateRange}",
					"#{activePageBean.activeSearchQuery.refineFields.modifiedDateRange}" },
			{ "#{taskSearchProvider.searchQuery.expirationDateRange}",
					"#{activePageBean.activeSearchQuery.refineFields.expirationDateRange}" },
			{ "#{taskSearchProvider.searchQuery.acceptedByCurrent.value}",
					"#{activePageBean.activeSearchQuery.refineFields.acceptedByCurrentUser}" },
			{ "#{taskSearchProvider.searchQuery.maxResults}",
					"#{activePageBean.activeSearchQuery.maxResults}" },
			{ "#{taskSearchProvider.searchQuery.referenceID.operator}", "=" },
			{ "#{taskSearchProvider.searchQuery.referenceID.value}",
					"#{activePageBean.activeSearchQuery.refineFields[\"referenceID\"]}" },
			{ "#{taskSearchProvider.searchQuery.referenceID.fieldBinding}",
					"#{currentTask.taskData.taskData.referenceID}" },
			{ "#{taskSearchProvider.searchQuery.name.operator}", "like" },
			{ "#{taskSearchProvider.searchQuery.name.value}",
					"#{activePageBean.activeSearchQuery.refineFields[\"name\"]}" },
			{ "#{taskSearchProvider.searchQuery.name.fieldBinding}",
					"#{currentTask.taskData.taskData.name}" },
			{ "#{taskSearchProvider.searchQuery.dob.operator}", "=" },
			{ "#{taskSearchProvider.searchQuery.dob.value}",
					"#{activePageBean.activeSearchQuery.refineFields[\"dob\"]}" },
			{ "#{taskSearchProvider.searchQuery.dob.fieldBinding}",
					"#{currentTask.taskData.taskData.dob}" },
			{ "#{taskSearchProvider.searchQuery.postcode.operator}", "=" },
			{ "#{taskSearchProvider.searchQuery.postcode.value}",
					"#{activePageBean.activeSearchQuery.refineFields[\"postcode\"]}" },
			{ "#{taskSearchProvider.searchQuery.postcode.fieldBinding}",
					"#{currentTask.taskData.taskData.postcode}" },
			{ "#{taskSearchProvider.searchQuery.taskStatus.operator}", "=" },
			{ "#{taskSearchProvider.searchQuery.taskStatus.value}",
					"#{activePageBean.activeSearchQuery.refineFields[\"taskStatus\"]}" },
			{ "#{taskSearchProvider.searchQuery.taskStatus.fieldBinding}",
					"#{currentTask.taskData.taskData.taskStatus}" },
			{ "#{taskSearchProvider.searchQuery.taskType.operator}", "=" },
			{ "#{taskSearchProvider.searchQuery.taskType.value}",
					"#{activePageBean.activeSearchQuery.refineFields[\"taskType\"]}" },
			{ "#{taskSearchProvider.searchQuery.taskType.fieldBinding}",
					"#{currentTask.taskData.taskData.taskType}" },
			{
					"#{taskSearchProvider.searchQuery.doNotShowAcceptedByOthers}",
					"#{StepsPTCustomInboxInboxResultsDefaultviewView.stepsPTCustomInboxInboxResults.hideAcceptedByOthers}" } };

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


	public com.webmethods.caf.stepsptcustominboxinboxresults.StepsPTCustomInboxInboxResults getStepsPTCustomInboxInboxResults()  {
		if (stepsPTCustomInboxInboxResults == null) {
		    stepsPTCustomInboxInboxResults = (com.webmethods.caf.stepsptcustominboxinboxresults.StepsPTCustomInboxInboxResults)resolveExpression("#{StepsPTCustomInboxInboxResults}");
		}
		return stepsPTCustomInboxInboxResults;
	}


	/*
	 * Build a list of selected taskIDs
     */
	@SuppressWarnings("unchecked")
	public List<String> getSelectedTaskIDs() {
		Collection coll = getTaskSearchProvider().getRowSelectedIds();
		return new ArrayList<String>(coll);
	}
	
    public String getTaskTypeID() throws Exception
	{
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
	    task1.setTaskID(getCurrentTaskID());
	    
	    String taskTypeID = task1.getTaskTypeID();
	    
		return taskTypeID;
		
	}


	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
	}

	/**
	 * Getter method for the control with id='searchResultsTableControl'
	 */
	public com.webmethods.caf.faces.component.table.html.DataTable getSearchResultsTableControl() {
		return (com.webmethods.caf.faces.component.table.html.DataTable) findComponentInRoot("searchResultsTableControl");
	}


	/**
	 * Getter method for the control with id=':searchResultsForm:delegatePrincipalPicker'
	 */
	public com.webmethods.caf.faces.component.dir.PrincipalPickerModalDialog getDelegatePrincipalPicker()  {
		return (com.webmethods.caf.faces.component.dir.PrincipalPickerModalDialog)findComponentInRoot(":searchResultsForm:delegatePrincipalPicker");
	}


	/**
	 * Getter method for the control with id=':searchResultsForm:panelDelegateConfirm'
	 */
	public javax.faces.component.html.HtmlPanelGroup getPanelDelegateConfirm()  {
		return (javax.faces.component.html.HtmlPanelGroup)findComponentInRoot(":searchResultsForm:panelDelegateConfirm");
	}


	public void doDelegateCancel() {
	}


	public void doDelegateSelectedTasks() {
		String currentUserID = TaskProviderUtils.getCurrentUserID();
		String delegateToID = getDelegatePrincipalID(); 
	
		List<String> selectedTaskIDs = getSelectedTaskIDs();
		TaskProviderUtils.delegateTasks(selectedTaskIDs, currentUserID, delegateToID);
		getTaskSearchProvider().refresh();
	
	}


	public List<SelectItem> getDelegatePrincipalDisplayList() {
		// can currently only select one principal
		List<SelectItem> displayNameList = new ArrayList<SelectItem>();
		PrincipalModel principalModel = getDelegatePrincipal();
		if( principalModel != null ) {
			String principalUID = principalModel.getPrincipalID();
			displayNameList.add( new SelectItem(principalUID, principalUID) );
		}
		return displayNameList;
	}


	public void setDelegatePrincipalDisplayList( List<SelectItem> newVal ) {
		// do nothing
	}


	public PrincipalModel getDelegatePrincipal() {
		return m_delegatePrincipal;
	}


	public void setDelegatePrincipal( PrincipalModel newVal ) {
		m_delegatePrincipal = newVal;
	}


	public TaskDisplayProvider getTaskDisplayProviderForDialog()  {
		if (taskDisplayProviderForDialog == null) {
		    taskDisplayProviderForDialog = (TaskDisplayProvider)resolveExpression("#{TaskDisplayProviderForDialog}");
		}
	
	    resolveDataBinding(TASKDISPLAYPROVIDERFORDIALOG_PROPERTY_BINDINGS, taskDisplayProviderForDialog, "taskDisplayProviderForDialog", true, false);
		return taskDisplayProviderForDialog;
	}
	
	/*
	 * Build a list of selected ITasksInfo
	 */
	@SuppressWarnings("unchecked")
	public List<ITaskInfo> getSelectedTaskInfos() {
	
		List<ITaskInfo> selectedTasks = new ArrayList<ITaskInfo>(0x10);
		Collection<String> coll = getTaskSearchProvider().getRowSelectedIds();
		if (coll != null) {
			try {
				for( String rowID : coll ) {
					TaskContentProviderExtended tp = getTaskContentProvider(rowID);
					selectedTasks.add(tp.getTaskInfo());
				}
			} catch (Exception ex) {
				String s = getPortletResource( "getselectedids.error");
				ContextUtils.error( s, ex );
			}
		}
		return selectedTasks;
	}


	public TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
		    taskDisplayProvider = (TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}");
		}
	    resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "this", true, false);
		return taskDisplayProvider;
	}


	/*
	 * TaskContentProvider with binding to a list control exposing 'row' 
	 */
	public com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended getTaskContentProviderExtended()  {
		if (taskContentProviderExtended == null) {
		    taskContentProviderExtended = (com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended)resolveExpression("#{TaskContentProviderExtended}");
		}
	
	    resolveDataBinding(TASKCONTENTPROVIDEREXTENDED_PROPERTY_BINDINGS, taskContentProviderExtended, "taskContentProviderExtended", false, false);
		return taskContentProviderExtended;
	}


	/*
	 * TaskContentProvider with binding to a list control exposing 'selectedTaskRow' 
	 */
	public com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended getTaskContentProviderExtendedForList()  {
		if (taskContentProviderExtended == null) {
		    taskContentProviderExtended = (com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended)resolveExpression("#{TaskContentProviderExtended}");
		}
	
		resolveDataBinding(TASKCONTENTPROVIDEREXTENDEDFORLIST_PROPERTY_BINDINGS, taskContentProviderExtended, "taskContentProviderExtended", true, false);
		return taskContentProviderExtended;
	}


	public com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider getTaskTypeNameMapProvider()  {
		if (taskTypeNameMapProvider == null) {
		    taskTypeNameMapProvider = (com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider)resolveExpression("#{TaskTypeNameMapProvider}");
		}
	
	    resolveDataBinding(TASKTYPENAMEMAPPROVIDER_PROPERTY_BINDINGS, taskTypeNameMapProvider, null, false, true);
		return taskTypeNameMapProvider;
	}


	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSelectedTaskInfosProvider()  {
		if (selectedTaskInfosProvider == null) {
		    selectedTaskInfosProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{SelectedTaskInfosProvider}");
		}
	
	    resolveDataBinding(SELECTEDTASKINFOSPROVIDER_PROPERTY_BINDINGS, selectedTaskInfosProvider, "selectedTaskInfosProvider", false, false);
	    return selectedTaskInfosProvider;
	}


	public com.webmethods.caf.stepsptcustominboxinboxresults.StepsPTCustomInboxSearchProvider getTaskSearchProvider()  {
		if (taskSearchProvider == null) {
		    taskSearchProvider = (com.webmethods.caf.stepsptcustominboxinboxresults.StepsPTCustomInboxSearchProvider)resolveExpression("#{StepsPTCustomInboxSearchProvider}");
		}
	
	    resolveDataBinding(TASKSEARCHPROVIDER_PROPERTY_BINDINGS, taskSearchProvider, "taskSearchProvider", false, false);
		return taskSearchProvider;
	}


	/**
	 * Opens task details
	 */
	public void openTask() throws Exception {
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
	
		if (taskTypeID.equals("2B4B2010-0F91-C3D1-A0EC-FDD6410A2848")) {
			portletURL.setBaseURL("spt.pages.tasks.ladqa.view");
			portletURL.setPortlet("spt.pages.tasks.ladqa.view.portlet");
		}
	
		if (taskTypeID.equals("9BB07479-AD29-5070-5137-8A38BB1BA292")) {
			portletURL.setBaseURL("spt.pages.tasks.ladqar.view");
			portletURL.setPortlet("spt.pages.tasks.ladqar.view.portlet");
		}
	
		if (taskTypeID.equals("83759B10-7C1A-EB12-3D6E-2FA1BF1CBE97")) {
			portletURL.setBaseURL("spt.pages.tasks.padqa.view");
			portletURL.setPortlet("spt.pages.tasks.padqa.view.portlet");
		}
		
		if (taskTypeID.equals("54A64963-CD62-C2D7-3DF9-42CC4BEDFEC8")) {
			portletURL.setBaseURL("spt.pages.tasks.padqar.view");
			portletURL.setPortlet("spt.pages.tasks.padqar.view.portlet");
		}
	
		portletURL.setParameter("taskID", getCurrentTaskID());
		IPortletURL finishURL = createActionUrl();
		finishURL.setGlobalParameter(IPortletURL.GLOBAL_PARAMETER_KEEP_STATE, "true");
		finishURL.setTargetAction("#{activePageBean.taskSearchProvider.refresh}");
		portletURL.setParameter("finishUrl", finishURL.toString());
		getFacesContext().getExternalContext().redirect(portletURL.toString());
	}


	public void acceptAndOpenTask() throws Exception {
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
	    task1.setTaskID(getCurrentTaskID());
	
	   	task1.acceptTask();
	    
	    openTask();
	}


	/**
	 * Action Event Handler for the control with id='commandDelegate'
	 */
	public String commandDelegate_action() {
	    doDelegateSelectedTasks();
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='commandUndelegate'
	 */
	public String commandUndelegate_action() {
		String currentUserID = TaskProviderUtils.getCurrentUserID();
		List<String> selectedTaskIDs = getSelectedTaskIDs();
		TaskProviderUtils.undelegateTasks(selectedTaskIDs, currentUserID);
		getTaskSearchProvider().refresh();

	    return null;
	}


	/**
	 * Action Event Handler for the control with id='buttonManageDelegate'
	 */
	public String buttonManageDelegate_action() {
	    return null;
	}

	protected String getCurrentTaskID()
	{
	    return (String)resolveExpression("#{activePreferencesBean.currentTaskID}");
	}


	protected String getDelegatePrincipalID() {
		String principalUID = null;
		if( m_delegatePrincipal != null ) {
			return m_delegatePrincipal.getPrincipalID();
		}
		return principalUID;
	}


	/*
	 * Get the task content provider
	 */
	protected TaskContentProviderExtended getTaskContentProvider( String taskID ) {
		if( m_taskContentProvider == null ) {
			m_taskContentProvider = new TaskContentProviderExtended();
	    	m_taskContentProvider.setAutoAccept(false);
	    	m_taskContentProvider.setNeedAcceptToUpdate(false);
		}
		m_taskContentProvider.setTaskID( taskID );
		return m_taskContentProvider;
	}


	/*
	 * Copy the confirmation list of selected tasks to the bottom of
	 * the principal picker dialog, as well as add action listeners to the 'applyButton' of the picker
	 * (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.search.BaseSearchResultPageBean#beforeRenderResponse()
	 */
	@SuppressWarnings("unchecked")
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			PrincipalPickerModalDialog dialog = getDelegatePrincipalPicker(); 
			if( !dialog.getAttributes().containsKey("principalPickerCopied") ) {
				dialog.ensureEmbeddedViewIsLoaded();
				HtmlPanelGroup panel = getPanelDelegateConfirm();
				UIComponent copyPanel = ComponentUtils.copyComponent( getFacesContext(), panel);
				copyPanel.setRendered(true);
				dialog.getChildren().add( copyPanel );
				dialog.getAttributes().put( "principalPickerCopied", true );
			}
		}
		catch (Exception ex) {
			String s = getPortletResource( "task.delegation.prerender.error" );
			ContextUtils.error( s, ex );
		}
		
		// line added to refresh inbox results prior to rendering 
		this.getTaskSearchProvider().refresh();
		// reset the display providers so they reload fresh task info 
		// if we ask for task info that the provider is alreayd aligned on
		getTaskDisplayProvider().reset();
		getTaskDisplayProviderForDialog().reset();
	}
	
}	