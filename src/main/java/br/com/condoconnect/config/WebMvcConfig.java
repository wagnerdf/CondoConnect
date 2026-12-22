package br.com.condoconnect.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
Configures the Spring MVC application.

Enables Spring MVC, defines component scanning for controllers
and exception handlers, and configures static resource handling.
*/
@Configuration
@EnableWebMvc
@ComponentScan(basePackages = {
        "br.com.condoconnect.controller",
        "br.com.condoconnect.exception"
})
public class WebMvcConfig implements WebMvcConfigurer {

	/**
	Configures resource handlers for static application resources.

	Maps requests under "/assets/**" to the "/assets/" resource location.

	@param registry registry used to configure resource handlers
	*/
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/assets/**")
                .addResourceLocations("/assets/");

    }

}
