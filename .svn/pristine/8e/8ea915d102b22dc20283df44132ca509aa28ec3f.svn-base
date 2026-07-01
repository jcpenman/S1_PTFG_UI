/**
 * 
 */
package caf.war.STEPS_PT_UI_Footer.footer;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-Dev
 *
 */

@ManagedBean(name = "FooterDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Footer/default", beanType = BeanType.PAGE)
public class FooterDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient caf.war.STEPS_PT_UI_Footer.footer.Footer footer = null;
	private transient caf.war.STEPS_PT_UI_Footer.wsclient.steps_pt_ui_common.footer.wsd.getptfgenvironment_wsd.GetPTFGEnvironment_WSC getPTFGEnvironment = null;
	private transient caf.war.STEPS_PT_UI_Footer.wsclient.steps_pt_ui_common.footer.wsd.getptfgversion_wsd.GetPTFGVersion_WSC getPTFGVersion = null;
	private static final String[][] GETPTFGENVIRONMENT_PROPERTY_BINDINGS = new String[][] {
		{"#{getPTFGEnvironment.authCredentials.authenticationMethod}", "1"},
		{"#{getPTFGEnvironment.authCredentials.requiresAuth}", "true"},
		{"#{getPTFGEnvironment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPTFGEnvironment.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPTFGEnvironment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI_Common.Footer.WSD:getPTFGEnvironment_WSD"},
	};
	private static final String[][] GETPTFGVERSION_PROPERTY_BINDINGS = new String[][] {
		{"#{getPTFGVersion.authCredentials.authenticationMethod}", "1"},
		{"#{getPTFGVersion.authCredentials.requiresAuth}", "true"},
		{"#{getPTFGVersion.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPTFGVersion.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getPTFGVersion.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_PT_UI_Common.Footer.WSD:getPTFGVersion_WSD"},
	};
	private static final String PROPS_PATH = "../../MWS/server/default/deploy/STEPS_PT_UI_Footer/WEB-INF/FooterProps.properties";
	private static final String PROPS_IN_WAR_PATH = "/WEB-INF/FooterProps.properties"; 
	private static final String WARFILE_PATH = "/projects/app/webmethods/MWS/server/default/deploy/STEPS_PT_UI_Footer.war";
	private java.lang.String specification;
	private java.lang.String implementation;

	public caf.war.STEPS_PT_UI_Footer.footer.Footer getFooter()  {
		if (footer == null) {
		    footer = (caf.war.STEPS_PT_UI_Footer.footer.Footer)resolveExpression("#{Footer}");
		}
		return footer;
	}

	public caf.war.STEPS_PT_UI_Footer.wsclient.steps_pt_ui_common.footer.wsd.getptfgenvironment_wsd.GetPTFGEnvironment_WSC getGetPTFGEnvironment()  {
		if (getPTFGEnvironment == null) {
		    getPTFGEnvironment = (caf.war.STEPS_PT_UI_Footer.wsclient.steps_pt_ui_common.footer.wsd.getptfgenvironment_wsd.GetPTFGEnvironment_WSC)resolveExpression("#{GetPTFGEnvironment}");
		}
	
	    resolveDataBinding(GETPTFGENVIRONMENT_PROPERTY_BINDINGS, getPTFGEnvironment, "getPTFGEnvironment", false, false);
		return getPTFGEnvironment;
	}

	public caf.war.STEPS_PT_UI_Footer.wsclient.steps_pt_ui_common.footer.wsd.getptfgversion_wsd.GetPTFGVersion_WSC getGetPTFGVersion()  {
		if (getPTFGVersion == null) {
		    getPTFGVersion = (caf.war.STEPS_PT_UI_Footer.wsclient.steps_pt_ui_common.footer.wsd.getptfgversion_wsd.GetPTFGVersion_WSC)resolveExpression("#{GetPTFGVersion}");
		}
	
	    resolveDataBinding(GETPTFGVERSION_PROPERTY_BINDINGS, getPTFGVersion, "getPTFGVersion", false, false);
		return getPTFGVersion;
	}
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
	    
		    this.getGetPTFGEnvironment().refresh();
		    String env = this.getGetPTFGEnvironment().getResult().getEnvironment();

		    if (env.startsWith("DEV")) {
		    	this.setVersionInfo();
		    }		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	/**
	 * Get the version information from the DEV database and update the properties file
	 */
	private void setVersionInfo() {
		
		this.getGetPTFGVersion().refresh();		
		String localSpec = getGetPTFGVersion().getResult().getSpecification();
		String localImp = getGetPTFGVersion().getResult().getImplementation();
		
		Properties inProps = new Properties();
		
		// Update and store props if they have changed
		try (FileInputStream in = new FileInputStream(PROPS_PATH)) {
			inProps.load(in);
			if (inProps.getProperty("specification").equalsIgnoreCase(localSpec) && inProps.getProperty("implementation").equalsIgnoreCase(localImp)) {
				// do nothing no need to update
			} else {
				// Update and store properties in war
				Properties defaultProps = new Properties();
				try (FileOutputStream out = new FileOutputStream(PROPS_PATH)) {
					defaultProps.setProperty("specification", getGetPTFGVersion().getResult().getSpecification());
					defaultProps.setProperty("implementation", getGetPTFGVersion().getResult().getImplementation());
					defaultProps.store(out, null);

					// Copy the updated FooterProps.properties file into the war replacing the original
					Map<String, String> env = new HashMap<>();
					env.put("create", "true");
					// locate the war file
					Path warfile = Paths.get(WARFILE_PATH);
					// Create Filesystem with the war file
					try (FileSystem warfs = FileSystems.newFileSystem(warfile, null)) {
						Path propsFile = Paths.get(PROPS_PATH);
						Path warInFile = warfs.getPath(PROPS_IN_WAR_PATH);
						// copy file into the war
						java.nio.file.Files.copy(propsFile, warInFile, StandardCopyOption.REPLACE_EXISTING);
					} catch (IOException e) {
						log("******************************ERROR: Exception trying to open WAR as filesystem");
						e.printStackTrace();
					}
				} catch (IOException e1) {
					log("******************************ERROR: Exception trying to store properties file");
					e1.printStackTrace();
				}
			}
		} catch (IOException e2) {
			log("******************************ERROR: Exception trying to open properties file");
			e2.printStackTrace();
		}		
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		// load default properties
		Properties defaultProps = new Properties();
		
		try (FileInputStream in = new FileInputStream(PROPS_PATH)){
			defaultProps.load(in);
			setSpecification(defaultProps.getProperty("specification"));
			setImplementation(defaultProps.getProperty("implementation"));
		} catch (IOException e) {
			log("******************************ERROR: Exception trying to open properties file");
			e.printStackTrace();
		}
	}
	
	public java.lang.String getSpecification()  {		
		return specification;
	}

	public void setSpecification(java.lang.String specification)  {
		this.specification = specification;
	}

	public java.lang.String getImplementation()  {
		return implementation;
	}

	public void setImplementation(java.lang.String implementation)  {
		this.implementation = implementation;
	}
	
}