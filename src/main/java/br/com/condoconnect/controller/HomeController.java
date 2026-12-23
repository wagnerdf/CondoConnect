package br.com.condoconnect.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
/**
*REST controller responsible for providing basic application endpoints.
*
*Exposes a health check endpoint to verify that the CondoConnect
*application is running.
*/
@RestController
public class HomeController {

	/**
	*Checks whether the application is running.
	*
	*@return application status message
	*/
    @GetMapping("/health")
    public String health() {

        return "CondoConnect - Spring MVC funcionando!";

    }

}
