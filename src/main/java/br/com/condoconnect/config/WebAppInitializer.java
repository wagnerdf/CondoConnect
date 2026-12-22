package br.com.condoconnect.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
Initializes the Spring web application without using web.xml.

Configures the root application context, the Spring MVC servlet context
and the servlet URL mappings.
*/
public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

	/**
	Defines the root application context configuration classes.

	Includes persistence, security and password encoding configurations.

	@return array of root application configuration classes
	*/
	@Override
	protected Class<?>[] getRootConfigClasses() {
	    return new Class<?>[] {
	        JpaConfig.class,
	        SecurityConfig.class,
	        PasswordEncoderConfig.class
	    };
	}

	/**
	Defines the Spring MVC servlet context configuration classes.

	@return array of servlet application configuration classes
	*/
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[] { WebMvcConfig.class };
    }

    /**
    Defines the URL patterns mapped to the DispatcherServlet.

    @return array containing the root URL mapping
    */
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }

}
