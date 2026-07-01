package com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.IassignToFinanceRole_WSD_PortType.assignToFinanceRole.
 */
public class AssignToFinanceRolePC_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6692005768937028608L;

	/**
	 * Default constructor
	 */
	public AssignToFinanceRolePC_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.IassignToFinanceRole_WSD_PortType.class, // port type proxy class
			"assignToFinanceRole", // method to invoke
			new String[] { "assignToFinanceRole", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRole.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:assignToFinanceRole_WSD.wsdl");
		setMapUrls(new String[] { "classpath:assignToFinanceRole_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRoleResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1373278188725772288L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRole assignToFinanceRole  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRole() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRole getAssignToFinanceRole() {
			return assignToFinanceRole;
		}

		public void setAssignToFinanceRole(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRole assignToFinanceRole) {
			this.assignToFinanceRole = assignToFinanceRole;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRoleResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole_wsd.assignToFinanceRoleResponse)result;
	}
	

		
}