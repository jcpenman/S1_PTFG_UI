package com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.IGenerateAdHocQA_PortType.FS_triggerAdHocQA.
 */
@ManagedBean(name = "Fs_triggeradhocqaLA")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Fs_triggeradhocqaLA_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1880822947280326656L;

	/**
	 * Default constructor
	 */
	public Fs_triggeradhocqaLA_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.IGenerateAdHocQA_PortType.class, // port type proxy class
			"FS_triggerAdHocQA", // method to invoke
			new String[] { "fs_triggeradhocqainput", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:GenerateAdHocQA.wsdl");
		setMapUrls(new String[] { "classpath:GenerateAdHocQA.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5306194279954522112L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAInput fs_triggeradhocqainput  = new  com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAInput() ;

		public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAInput getFs_triggeradhocqainput() {
			return fs_triggeradhocqainput;
		}

		public void setFs_triggeradhocqainput(com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAInput fs_triggeradhocqainput) {
			this.fs_triggeradhocqainput = fs_triggeradhocqainput;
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
	public com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_pt_ui.tasks.wsd.generateadhocqa.FS_triggerAdHocQAOutput)result;
	}
	

		
}