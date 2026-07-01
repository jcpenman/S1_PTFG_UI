/**
 * 
 */
package com.webmethods.caf.maintainct;

/**
 * @author Neil
 *
 */

import java.util.Date;
import java.text.SimpleDateFormat;

public class MaintainCTDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.maintainct.MaintainCT maintainCT = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.GetCourseTypes_WSC getCourseTypes = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.SetCourseType_WSC setCourseType = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getavailablectsessionsdd_wsd.GetAvailableCTSessionsDD_WSC getAvailableCTSessionsDD = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider courseTypesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionCodesProvider = null;
	private static final String[][] SESSIONCODESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{ "#{SessionCodesProvider.rowVariable}", "session_code" },
		{ "#{SessionCodesProvider.valueBinding}", "#{session_code}" },
		{ "#{SessionCodesProvider.labelBinding}", "#{session_code}" },
		{ "#{SessionCodesProvider.array}", "#{MaintainCTDefaultviewView.getAvailableCTSessionsDD.result.session_codes}" } 
	};
	private static final String[][] COURSETYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CourseTypesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.CourseType"},
		{"#{CourseTypesProvider.rowVariable}", "courseType"},
		{"#{CourseTypesProvider.rowIdBinding}", "#{courseType.course_type_id}"},
		{"#{CourseTypesProvider.array}", "#{MaintainCTDefaultviewView.getCourseTypes.result.courseTypes}"},
	};
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLEARSETTERBOOLEAN_PROPERTY_BINDINGS = new String[][] { {
			"#{MaintainCTDefaultviewView.setCourseTypeWSD.output.error_boolean}",
			"\'\'" } };
	private static final String[][] CLEARGETTERBOOLEAN_PROPERTY_BINDINGS = new String[][] { {
			"#{MaintainCTDefaultviewView.getCourseTypes.result.error_boolean}",
			"\'\'" } };
	
	private static final String[][] GETCOURSETYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseTypes.authCredentials.requiresAuth}", "true"},
		{"#{getCourseTypes.autoRefresh}", "true"},
		{"#{getCourseTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainCT.WSD:getCourseTypes_WSD"},
		{"#{getCourseTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETAVAILABLECTSESSIONSDD_PROPERTY_BINDINGS = new String[][] {
		{"#{getAvailableCTSessionsDD.authCredentials.requiresAuth}", "true"},
		{"#{getAvailableCTSessionsDD.autoRefresh}", "true"},
		{"#{getAvailableCTSessionsDD.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainCT.WSD:getAvailableCTSessionsDD_WSD"},
		{"#{getAvailableCTSessionsDD.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAvailableCTSessionsDD.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETCOURSETYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{setCourseType.authCredentials.requiresAuth}", "true"},
		{"#{setCourseType.autoRefresh}", "false"},
		{"#{setCourseType.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setCourseType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setCourseType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.MaintainCT.WSD:setCourseTypes_WSD"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    //getProviderSuccessModal().setVisible(false);
			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.maintainct.MaintainCT getMaintainCT()  {
		if (maintainCT == null) {
		    maintainCT = (com.webmethods.caf.maintainct.MaintainCT)resolveExpression("#{MaintainCT}");
		}
		return maintainCT;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.GetCourseTypes_WSC getGetCourseTypes()  {
		if (getCourseTypes == null) {
		    getCourseTypes = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getcoursetypes_wsd.GetCourseTypes_WSC)resolveExpression("#{GetCourseTypes}");
		}
	
	    resolveDataBinding(GETCOURSETYPES_PROPERTY_BINDINGS, getCourseTypes, "getCourseTypes", false, false);
		return getCourseTypes;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.SetCourseType_WSC getSetCourseType()  {
		if (setCourseType == null) {
		    setCourseType = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.setcoursetypes_wsd.SetCourseType_WSC)resolveExpression("#{SetCourseType}");
		}
	
	    resolveDataBinding(SETCOURSETYPE_PROPERTY_BINDINGS, setCourseType, "setCourseType", false, false);
		return setCourseType;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getavailablectsessionsdd_wsd.GetAvailableCTSessionsDD_WSC getGetAvailableCTSessionsDD()  {
		if (getAvailableCTSessionsDD == null) {
		    getAvailableCTSessionsDD = (com.webmethods.caf.is.wsclient.steps_pt_ui.maintainct.wsd.getavailablectsessionsdd_wsd.GetAvailableCTSessionsDD_WSC)resolveExpression("#{GetAvailableCTSessionsDD}");
		}
	
	    resolveDataBinding(GETAVAILABLECTSESSIONSDD_PROPERTY_BINDINGS, getAvailableCTSessionsDD, "getAvailableCTSessionsDD", false, false);
		return getAvailableCTSessionsDD;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCourseTypesProvider()  {
		if (courseTypesProvider == null) {
		    courseTypesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CourseTypesProvider}");
		}
	
	    resolveDataBinding(COURSETYPESPROVIDER_PROPERTY_BINDINGS, courseTypesProvider, "courseTypesProvider", false, false);
		return courseTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionCodesProvider()  {
		if (sessionCodesProvider == null) {
		    sessionCodesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SessionCodesProvider}");
		}
	
	    resolveDataBinding(SESSIONCODESPROVIDER_PROPERTY_BINDINGS, sessionCodesProvider, "sessionCodesProvider", false, false);
		return sessionCodesProvider;
	}
	
	public String cLSetAndUpdate() {
	    String course_type_id = this.getCourseTypesProvider().getValue("course_type_id").toString();
	    Date bacs_payment_date = (Date)this.getCourseTypesProvider().getValue("bacs_payment_date");
	    Date fee_cut_off_date = (Date)this.getCourseTypesProvider().getValue("fee_cut_off_date");
	    Date fee_period_start = (Date)this.getCourseTypesProvider().getValue("fee_period_start");
	    Date fee_period_end = (Date)this.getCourseTypesProvider().getValue("fee_period_end");	    
	    Date submitted_date = (Date)this.getCourseTypesProvider().getValue("submitted_date");	    
	    Date batch_run_date = (Date)this.getCourseTypesProvider().getValue("batch_run_date");
	    String last_updated_by = com.webmethods.caf.faces.context.ServletFacesContext.getCurrentInstance().getExternalContext().getUserPrincipal().getName();
	    String course_type_desc = this.getCourseTypesProvider().getValue("course_type_desc").toString();
	    String session_code = this.getCourseTypesProvider().getValue("session_code").toString();
	    
	    SimpleDateFormat sdf = new SimpleDateFormat();
	    sdf.applyPattern("dd'/'MM'/'yyyy");
	
	    String bacs_payment = sdf.format(bacs_payment_date);
	    String fee_cut_off = sdf.format(fee_cut_off_date);
	    String fee_start = sdf.format(fee_period_start);
	    String fee_end = sdf.format(fee_period_end);	    
	    String submitted = sdf.format(submitted_date);
	    String batch_run = sdf.format(batch_run_date);
	    
	    this.getSetCourseType().getParameters().getSetCourseType().setCourse_type_id(course_type_id);
	    this.getSetCourseType().getParameters().getSetCourseType().setBacs_payment_date(bacs_payment);
	    this.getSetCourseType().getParameters().getSetCourseType().setFee_cut_off_date(fee_cut_off);
	    this.getSetCourseType().getParameters().getSetCourseType().setFee_period_start(fee_start);
	    this.getSetCourseType().getParameters().getSetCourseType().setFee_period_end(fee_end);
	    this.getSetCourseType().getParameters().getSetCourseType().setSubmitted_date(submitted);
	    this.getSetCourseType().getParameters().getSetCourseType().setBatch_run_date(batch_run);
	    this.getSetCourseType().getParameters().getSetCourseType().setCourse_type_desc(course_type_desc);
	    this.getSetCourseType().getParameters().getSetCourseType().setLast_updated_by(last_updated_by);
	    this.getSetCourseType().getParameters().getSetCourseType().setSession_code(session_code);
	    
	    this.getSetCourseType().refresh();
	    this.getGetCourseTypes().refresh();
	    
	    return OUTCOME_OK;
	}

	public String clearGetterBoolean() {
	    resolveDataBinding(CLEARGETTERBOOLEAN_PROPERTY_BINDINGS, this, "clearGetterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String clearAllErrorBooleans() {
		if(this.getGetCourseTypes()!=null)
		{
			this.clearGetterBoolean();
		}
		if(this.getSetCourseType()!=null)
		{
			this.clearSetterBoolean();
		}
		return OUTCOME_OK;
	}

	public String clearSetterBoolean() {
	    resolveDataBinding(CLEARSETTERBOOLEAN_PROPERTY_BINDINGS, this, "clearSetterBoolean.this", true, false);
		return OUTCOME_OK;
	}

	public String refreshTable() {
	    this.getGetAvailableCTSessionsDD().refresh();
		this.getGetCourseTypes().refresh();

		return OUTCOME_OK;
	}


	
}