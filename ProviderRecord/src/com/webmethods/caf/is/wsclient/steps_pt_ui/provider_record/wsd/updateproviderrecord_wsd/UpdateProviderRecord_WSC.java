package com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.IupdateProviderRecord_WSD_PortType.updateProviderRecord.
 */
public class UpdateProviderRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2014330549079029760L;

	/**
	 * Default constructor
	 */
	public UpdateProviderRecord_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.IupdateProviderRecord_WSD_PortType.class, // port type proxy class
			"updateProviderRecord", // method to invoke
			new String[] { "updateProviderRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateProviderRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateProviderRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6714577101484647424L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecord updateProviderRecord  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecord() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecord getUpdateProviderRecord() {
			return updateProviderRecord;
		}

		public void setUpdateProviderRecord(com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecord updateProviderRecord) {
			this.updateProviderRecord = updateProviderRecord;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecordResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.provider_record.wsd.updateproviderrecord_wsd.updateProviderRecordResponse)result;
	}
	

		
}