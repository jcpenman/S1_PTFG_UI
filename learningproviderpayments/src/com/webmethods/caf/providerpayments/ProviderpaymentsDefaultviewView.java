/**
 * 
 */
package com.webmethods.caf.providerpayments;

/**
 * @author Mike
 *
 */

public class ProviderpaymentsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.providerpayments.Providerpayments providerpayments = null;
	private static final String[][] GETMETHODLISTWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getMethodListWSC.autoRefresh}", "true"},
		{"#{getMethodListWSC.endpointAddress}", "#{ProviderpaymentsDefaultviewView.providerpayments.integrationServerURL}#{environment[\"wsclient-getmethodlistwsc\"]}"},
	};
	private static final String[][] GETSTATUSLISTWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getStatusListWSC.autoRefresh}", "true"},
		{"#{getStatusListWSC.endpointAddress}", "#{ProviderpaymentsDefaultviewView.providerpayments.integrationServerURL}#{environment[\"wsclient-getstatuslistwsc\"]}"},
	};
	private static final String[][] UPDATEPROVIDERPAYMENTSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] UPDATEPAYMENTSWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{updatePaymentsWSC.parameters.updateProviderPayments.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updatePaymentsWSC.endpointAddress}", "#{ProviderpaymentsDefaultviewView.providerpayments.integrationServerURL}#{environment[\"wsclient-updatepaymentswsc\"]}"},
	};
	private static final String[][] GETPAYMENTSWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getPaymentsWSC.autoRefresh}", "true"},
		{"#{getPaymentsWSC.parameters.getProviderPayments.provider_id_in}", "#{ProviderpaymentsDefaultviewView.providerpayments.reference_id}"},
		{"#{getPaymentsWSC.endpointAddress}", "#{ProviderpaymentsDefaultviewView.providerpayments.integrationServerURL}#{environment[\"wsclient-getpaymentswsc\"]}"},
	};
	/**
	 * Initialize page
	 */
	
	public String confirmationMessage = "";
	public String informationMessage = "";
	public String warningMessage = "";
	public String errorMessage = "";
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getmethodlist_wsd.GetMethodList_WSC getMethodList = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getstatuslist_wsd.GetStatusList_WSC getStatusList = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.GetPayments_WSC getProviderPayments = null;
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.UpdPymts_WSC updateProviderPayments = null;
	private static final String[][] STATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{statusProvider.rowVariable}", "result"},
		{"#{statusProvider.valueBinding}", "#{result.id}"},
		{"#{statusProvider.labelBinding}", "#{result.description}"},
		{"#{statusProvider.array}", "#{ProviderpaymentsDefaultviewView.getStatusList.result.statusDoc}"},
	};
	private static final String[][] METHODPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{methodProvider.rowVariable}", "result"},
		{"#{methodProvider.valueBinding}", "#{result.id}"},
		{"#{methodProvider.labelBinding}", "#{result.description}"},
		{"#{methodProvider.array}", "#{ProviderpaymentsDefaultviewView.getMethodList.result.methodDoc}"},
	};
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider methodDocProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider statusDocProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getProviderPaymentsDocProvider = null;
	private static final String[][] GETPROVIDERPAYMENTSDOCPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{GetProviderPaymentsDocProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.getProviderPaymentsDoc"},
		{"#{GetProviderPaymentsDocProvider.rowVariable}", "getProviderPaymentsDoc"},
		{"#{GetProviderPaymentsDocProvider.rowIdBinding}", "#{getProviderPaymentsDoc.id}"},
		{"#{GetProviderPaymentsDocProvider.array}", "#{ProviderpaymentsDefaultviewView.getProviderPayments.result.getProviderPaymentsDoc}"},
	};
	private static final String[][] METHODDOCPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{methodDocProvider.rowVariable}", "methodDoc"},
		{"#{methodDocProvider.valueBinding}", "#{methodDoc.id}"},
		{"#{methodDocProvider.labelBinding}", "#{methodDoc.description}"},
		{"#{methodDocProvider.array}", "#{ProviderpaymentsDefaultviewView.getMethodList.result.methodDoc}"},
	};
	private static final String[][] STATUSDOCPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{statusDocProvider.rowVariable}", "statusDoc"},
		{"#{statusDocProvider.valueBinding}", "#{statusDoc.id}"},
		{"#{statusDocProvider.labelBinding}", "#{statusDoc.description}"},
		{"#{statusDocProvider.array}", "#{ProviderpaymentsDefaultviewView.getStatusList.result.statusDoc}"},
	};
	private static final String[][] GETMETHODLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getMethodList.authCredentials.requiresAuth}", "true"},
		{"#{getMethodList.autoRefresh}", "true"},
		{"#{getMethodList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getMethodList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getMethodList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Payments.WSD:getMethodList_WSD"},
	};
	private static final String[][] GETSTATUSLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getStatusList.authCredentials.requiresAuth}", "true"},
		{"#{getStatusList.autoRefresh}", "true"},
		{"#{getStatusList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStatusList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStatusList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Payments.WSD:getStatusList_WSD"},
	};
	private static final String[][] GETPROVIDERPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getProviderPayments.authCredentials.requiresAuth}", "true"},
		{"#{getProviderPayments.autoRefresh}", "true"},
		{"#{getProviderPayments.parameters.getProviderPayments.provider_id_in}", "#{ProviderpaymentsDefaultviewView.providerpayments.reference_id}"},
		{"#{getProviderPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProviderPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getProviderPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Payments.WSD:getProviderPayments_WSD"},
	};
	private static final String[][] UPDATEPROVIDERPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateProviderPayments.authCredentials.requiresAuth}", "true"},
		{"#{updateProviderPayments.autoRefresh}", "false"},
		{"#{updateProviderPayments.parameters.updateProviderPayments.last_updated_by_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateProviderPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateProviderPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateProviderPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Payments.WSD:updateProviderPayments_WSD"},
	};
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

	public com.webmethods.caf.providerpayments.Providerpayments getProviderpayments()  {
		if (providerpayments == null) {
		    providerpayments = (com.webmethods.caf.providerpayments.Providerpayments)resolveExpression("#{Providerpayments}");
		}
		return providerpayments;
	}

	public String cleanIsReturnString(String inString)
	{
		     //Firstly find and replace non printing characters : ASCII 0-31
	        int i = inString.length();
	        int j = 0;
	        while (j < i)
	        {
	        int asciiVal = (int)inString.charAt(j);
	        if(asciiVal >=0 && asciiVal <=31)
	        {
	         if(j == 0)
	         {
	         //If its the first character : do not simply drop as this will change the length of the string
	         inString = " " + inString.substring(1);
	         }
	         else if (j == i-1)
	         {
	         //If its the last character : do not simply drop as this will change the length of the string
	         inString = inString.substring(0, i-1) + " ";
	         }
	         else
	         {
	         //If its any other character
	         inString = inString.substring(0,j) + " " + inString.substring(j+1);
	         }
	        }
	        j++;
	        }
	
	        //Replace problem characters
	        //Do this one first so you dont replace the & in the entity references
	        inString = inString.replace("&", "&amp;");
	        inString = inString.replace("'", "&quot;");
	        inString = inString.replace("<", "&lt;");
	        inString = inString.replace(">", "&gt;");
	        inString = inString.replace("\"", "&quot;");
		
	String outString = inString;	
	return outString;
	
	}

	/**
	 * Getter method for the control with id='providerpaymentsForm:errorscript'
	 */
	public javax.faces.component.UIOutput getErrorscript()  {
		return (javax.faces.component.UIOutput)findComponentInRoot("providerpaymentsForm:errorscript");
	}

	//Method for standard services
	public String setJavascriptMessage(String errortext)  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("providerpaymentsForm:errorscript");
		errorscript.setValue(errortext);
		return OUTCOME_OK;
	}

	//Method to reset script block
	public String resetJavascriptMessage()  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("providerpaymentsForm:errorscript");
		errorscript.setValue("");
		return OUTCOME_OK;
	}

	public String updateProviderPaymentsAction() {
	    this.getUpdateProviderPayments().refresh();
		this.getGetProviderPayments().refresh();
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getmethodlist_wsd.GetMethodList_WSC getGetMethodList()  {
		if (getMethodList == null) {
		    getMethodList = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getmethodlist_wsd.GetMethodList_WSC)resolveExpression("#{GetMethodList}");
		}
	
	    resolveDataBinding(GETMETHODLIST_PROPERTY_BINDINGS, getMethodList, "getMethodList", false, false);
		return getMethodList;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getstatuslist_wsd.GetStatusList_WSC getGetStatusList()  {
		if (getStatusList == null) {
		    getStatusList = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getstatuslist_wsd.GetStatusList_WSC)resolveExpression("#{GetStatusList}");
		}
	
	    resolveDataBinding(GETSTATUSLIST_PROPERTY_BINDINGS, getStatusList, "getStatusList", false, false);
		return getStatusList;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.GetPayments_WSC getGetProviderPayments()  {
		if (getProviderPayments == null) {
		    getProviderPayments = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.GetPayments_WSC)resolveExpression("#{GetProviderPayments}");
		}
	
	    resolveDataBinding(GETPROVIDERPAYMENTS_PROPERTY_BINDINGS, getProviderPayments, "getProviderPayments", false, false);
		return getProviderPayments;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.UpdPymts_WSC getUpdateProviderPayments()  {
		if (updateProviderPayments == null) {
		    updateProviderPayments = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.updateproviderpayments_wsd.UpdPymts_WSC)resolveExpression("#{UpdateProviderPayments}");
		}
	
	    resolveDataBinding(UPDATEPROVIDERPAYMENTS_PROPERTY_BINDINGS, updateProviderPayments, "updateProviderPayments", false, false);
		return updateProviderPayments;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getMethodDocProvider()  {
		if (methodDocProvider == null) {
		    methodDocProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{MethodDocProvider}");
		}
	
	    resolveDataBinding(METHODDOCPROVIDER_PROPERTY_BINDINGS, methodDocProvider, "methodDocProvider", false, false);
		return methodDocProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStatusDocProvider()  {
		if (statusDocProvider == null) {
		    statusDocProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{StatusDocProvider}");
		}
	
	    resolveDataBinding(STATUSDOCPROVIDER_PROPERTY_BINDINGS, statusDocProvider, "statusDocProvider", false, false);
		return statusDocProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getGetProviderPaymentsDocProvider()  {
		if (getProviderPaymentsDocProvider == null) {
		    getProviderPaymentsDocProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{GetProviderPaymentsDocProvider}");
		}
	
	    resolveDataBinding(GETPROVIDERPAYMENTSDOCPROVIDER_PROPERTY_BINDINGS, getProviderPaymentsDocProvider, "getProviderPaymentsDocProvider", false, false);
		return getProviderPaymentsDocProvider;
	}

	protected void afterRenderResponse() {
		super.afterRenderResponse();
		// After the response is rendered ..,
		//reset the value of the error script
		resetJavascriptMessage();
		//reset the values of the modal dialog global variables
		confirmationMessage = "";
		informationMessage = "";
		warningMessage = "";
		errorMessage = "";
		
		
	}

	//Before the response is rendered , check the output of the services for errors and populate the javascript accordingly
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		String error_status = "false";
		StringBuffer sb = new StringBuffer();
		
		//GetPayments Service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getproviderpayments_wsd.GetPayments_WSC a =  this.getGetProviderPayments();
		if(a != null && a.getResult().getError_boolean() != null && a.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("createnewobject('Provider Payments','There has been an error with a service that is used by this portlet.\\nService Name: GetPayments Error: "+cleanIsReturnString(a.getResult().getError_text())+"','error');");
		error_status = "true";
		a.getResult().setError_boolean("false");
		}
		
		//Get Payment Method List Service RPC Literal
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getmethodlist_wsd.GetMethodList_WSC b = this.getGetMethodList();
		if(b != null && b.getResult().getError_boolean() != null && b.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("createnewobject('Provider Payments','There has been an error with a service that is used by this portlet.\\nService Name: GetPaymentMethodList Error: "+cleanIsReturnString(b.getResult().getError_text())+"','error');");
		error_status = "true";
		b.getResult().setError_boolean("false");
		}
		
		//Get Payment Status List Service RPC Literal
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_payments.wsd.getstatuslist_wsd.GetStatusList_WSC c = this.getGetStatusList();
		if(c != null && c.getResult().getError_boolean() != null && c.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("createnewobject('Provider Payments','There has been an error with a service that is used by this portlet.\\nService Name: GetPaymentStatusList Error: "+cleanIsReturnString(c.getResult().getError_text())+"','error');");
		error_status = "true";
		c.getResult().setError_boolean("false");
		}
		
			
		//Add error messages built up in string buffer to global variable
		errorMessage = errorMessage+sb.toString();
		
		//Collect all the modal dialog global strings : confirmation, information, success & error and pass into method to set client side script
		this.setJavascriptMessage(confirmationMessage+informationMessage+warningMessage+errorMessage);
		
	}
	
}