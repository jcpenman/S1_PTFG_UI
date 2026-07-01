/**
 * 
 */
package com.webmethods.caf.previousapplications;

/**
 * @author Paddy
 *
 */

public class PreviousApplicationsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.previousapplications.PreviousApplications previousApplications = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.showpreviousapplications_wsd.ShowPrevApps_WSC showPreviousApplications = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider applicationSummariesProvider = null;
	private static final String[][] APPLICATIONSUMMARIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ApplicationSummariesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.showpreviousapplications_wsd.ApplicationSummary"},
		{"#{ApplicationSummariesProvider.rowVariable}", "applicationSummarie"},
		{"#{ApplicationSummariesProvider.array}", "#{PreviousApplicationsDefaultviewView.showPreviousApplications.result.applicationSummaries}"},
	};
	private static final String[][] SHOWPREVIOUSAPPLICATIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{showPreviousApplications.authCredentials.requiresAuth}", "true"},
		{"#{showPreviousApplications.autoRefresh}", "true"},
		{"#{showPreviousApplications.parameters.showPreviousApplications.learner_id_in}", "#{PreviousApplicationsDefaultviewView.previousApplications.learner_id}"},
		{"#{showPreviousApplications.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{showPreviousApplications.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{showPreviousApplications.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Shared_Resources.WSD:showPreviousApplications_WSD"},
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

	public com.webmethods.caf.previousapplications.PreviousApplications getPreviousApplications()  {
		if (previousApplications == null) {
		    previousApplications = (com.webmethods.caf.previousapplications.PreviousApplications)resolveExpression("#{PreviousApplications}");
		}
		return previousApplications;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.showpreviousapplications_wsd.ShowPrevApps_WSC getShowPreviousApplications()  {
		if (showPreviousApplications == null) {
		    showPreviousApplications = (com.webmethods.caf.is.wsclient.steps_pt_ui.shared_resources.wsd.showpreviousapplications_wsd.ShowPrevApps_WSC)resolveExpression("#{ShowPreviousApplications}");
		}
	
	    resolveDataBinding(SHOWPREVIOUSAPPLICATIONS_PROPERTY_BINDINGS, showPreviousApplications, "showPreviousApplications", false, false);
		return showPreviousApplications;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getApplicationSummariesProvider()  {
		if (applicationSummariesProvider == null) {
		    applicationSummariesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ApplicationSummariesProvider}");
		}
	
	    resolveDataBinding(APPLICATIONSUMMARIESPROVIDER_PROPERTY_BINDINGS, applicationSummariesProvider, "applicationSummariesProvider", false, false);
		return applicationSummariesProvider;
	}
	
}