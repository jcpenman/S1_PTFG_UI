/**
 * 
 */
package caf.war.STEPS_PT_UI_Footer;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-Dev
 *
 */
@ManagedBean(name = "Steps_pt_ui_footer")
@ApplicationScoped
@DTManagedBean(displayName = "STEPS_PT_UI_Footer", beanType = BeanType.APPLICATION)
public class Steps_pt_ui_footer extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public Steps_pt_ui_footer()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "STEPS_PT_UI_Footer" );
	}
}