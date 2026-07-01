/**
 * 
 */
package com.webmethods.caf.providerdebt;

/**
 * @author Mike
 *
 */

public class ProviderdebtDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.providerdebt.Providerdebt providerdebt = null;
	private static final String[][] GETPROVIDERDEBTWSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getProviderDebtWSC.authCredentials.requiresAuth}", "true"},
		{"#{getProviderDebtWSC.autoRefresh}", "true"},
		{"#{getProviderDebtWSC.parameters.getProviderDebt.provider_id_in}", "#{ProviderdebtDefaultviewView.providerdebt.reference_id}"},
	};
	/**
	 * Initialize page
	 */
	
	private String errorMessage = "";
	private String informationMessage = "";
	private String warningMessage = "";
	private String confirmationMessage = "";
	private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getproviderdebt_wsd.GetProviderDebt_WSC getProviderDebt = null;
	private static final String[][] GETPROVIDERDEBT_PROPERTY_BINDINGS = new String[][] {
		{"#{getProviderDebt.authCredentials.requiresAuth}", "true"},
		{"#{getProviderDebt.autoRefresh}", "true"},
		{"#{getProviderDebt.parameters.getProviderDebt.provider_id_in}", "#{ProviderdebtDefaultviewView.providerdebt.reference_id}"},
		{"#{getProviderDebt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI.Provider_Record.WSD:getProviderDebt_WSD"},
		{"#{getProviderDebt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getProviderDebt.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.providerdebt.Providerdebt getProviderdebt()  {
		if (providerdebt == null) {
		    providerdebt = (com.webmethods.caf.providerdebt.Providerdebt)resolveExpression("#{Providerdebt}");
		}
		return providerdebt;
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
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("providerdebtForm:errorscript");
		errorscript.setValue(errortext);
		return OUTCOME_OK;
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

	protected void beforeRenderResponse()
	{
		super.beforeRenderResponse();
		String error_status = "false";
		StringBuffer sb = new StringBuffer();
		
		
		
		//GetStatusArray service
		com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getproviderdebt_wsd.GetProviderDebt_WSC a =  this.getGetProviderDebt();
		if(a != null && a.getResult().getError_boolean() != null && a.getResult().getError_boolean().equalsIgnoreCase("true"))
		{
		sb.append("createnewobject('Provider Debt','There Has Been An Error With A Service Used By This Portlet. \\nService Name: GetProviderDebtWSC Error: "+cleanIsReturnString(a.getResult().getError_text())+"','error');");
		error_status = "true";
		a.getResult().setError_boolean("false");
		}
		
		
		
		
		//Add error messages built up in string buffer to global variable
		errorMessage = errorMessage+sb.toString();
		
		//Collect all the modal dialog global strings : confirmation, information, success & error and pass into method to set client side script
		this.setJavascriptMessage(confirmationMessage+informationMessage+warningMessage+errorMessage);
		
		
	}

	//Method to reset script block
	public String resetJavascriptMessage()  {
		javax.faces.component.UIOutput errorscript = (javax.faces.component.UIOutput)findComponentInRoot("providerdebtForm:errorscript");
		errorscript.setValue("");
		return OUTCOME_OK;
	}

	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getproviderdebt_wsd.GetProviderDebt_WSC getGetProviderDebt()  {
		if (getProviderDebt == null) {
		    getProviderDebt = (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.getproviderdebt_wsd.GetProviderDebt_WSC)resolveExpression("#{GetProviderDebt}");
		}
	
	    resolveDataBinding(GETPROVIDERDEBT_PROPERTY_BINDINGS, getProviderDebt, "getProviderDebt", false, false);
		return getProviderDebt;
	}
	
	
	
	
	
}