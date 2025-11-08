package br.com.lsoares.cadastrojsfjpa.config;

import jakarta.faces.webapp.FacesServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuração para garantir que o FacesServlet e o ciclo de vida do JSF
 * sejam registrados corretamente no Spring Boot 3, resolvendo o erro de FacesContextFactory.
 */
@Configuration
public class FacesConfig {

    /**
     * Registra o FacesServlet, que é o coração do JSF.
     * É mapeado para a URL padrão do JSF (*.xhtml e /faces/*).
     */
    @Bean
    public ServletRegistrationBean<FacesServlet> facesServletRegistration() {
        ServletRegistrationBean<FacesServlet> registration = new ServletRegistrationBean<>(new FacesServlet(), "*.xhtml", "/faces/*");
        // Garante que o FacesServlet só seja carregado após todo o contexto do Spring/JoinFaces
        registration.setLoadOnStartup(1); 
        return registration;
    }
}
