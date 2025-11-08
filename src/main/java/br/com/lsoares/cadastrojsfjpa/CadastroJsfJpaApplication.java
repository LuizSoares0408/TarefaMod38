package br.com.lsoares.cadastrojsfjpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

// É crucial estender SpringBootServletInitializer para que o Spring ceda o controle
// do ciclo de vida da aplicação web para o Tomcat/JSF corretamente.
@SpringBootApplication
public class CadastroJsfJpaApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(CadastroJsfJpaApplication.class, args);
	}
	
	// Sobrescreve o método configure para garantir que a aplicação seja empacotada corretamente como WAR
    @Override
    protected org.springframework.boot.builder.SpringApplicationBuilder configure(org.springframework.boot.builder.SpringApplicationBuilder application) {
        return application.sources(CadastroJsfJpaApplication.class);
    }

}
