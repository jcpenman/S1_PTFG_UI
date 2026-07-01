package com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.ISTEPS_PT_UITasksWSD_assignToFinanceRole_PortType.assignToFinanceRole.
 */
public class AssignToFinanceRoleWSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4136352472099977216L;

	/**
	 * Default constructor
	 */
	public AssignToFinanceRoleWSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.ISTEPS_PT_UITasksWSD_assignToFinanceRole_PortType.class, // port type proxy class
			"assignToFinanceRole", // method to invoke
			new String[] { "assignToFinanceRole", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRole.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:assignToFinanceRole.wsdl");
		setMapUrls(new String[] { "classpath:assignToFinanceRole.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRoleResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6341559716451377152L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRole assignToFinanceRole  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRole() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRole getAssignToFinanceRole() {
			return assignToFinanceRole;
		}

		public void setAssignToFinanceRole(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRole assignToFinanceRole) {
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRoleResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.assigntofinancerole.assignToFinanceRoleResponse)result;
	}
	

		
}