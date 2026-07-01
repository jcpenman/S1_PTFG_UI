/**
 * 
 */
package com.webmethods.caf;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Mike
 *
 */
@ManagedBean(name = "Mike")
@ApplicationScoped
@DTManagedBean(displayName = "mike", beanType = BeanType.APPLICATION)
public class Mike extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public Mike()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "mike" );
	}
}