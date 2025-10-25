package com.example.coursereg.config;

import com.example.coursereg.service.EnrollmentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration
public class ThymeleafConfig {
    @Bean
    public org.thymeleaf.spring6.view.ThymeleafViewResolver thymeleafViewResolver(org.thymeleaf.spring6.SpringTemplateEngine templateEngine, EnrollmentService enrollmentService) {
        ThymeleafViewResolver resolver = new ThymeleafViewResolver();
        resolver.setTemplateEngine(templateEngine);
        resolver.setOrder(1);
        resolver.setStaticVariables(java.util.Map.of("enrollmentService", enrollmentService));
        return resolver;
    }
}
