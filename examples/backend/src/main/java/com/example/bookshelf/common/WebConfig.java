package com.example.bookshelf.common;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final String[] allowedOrigins;

    public WebConfig(@Value("${app.cors.allowed-origins}") String[] allowedOrigins) {
        this.allowedOrigins = allowedOrigins;
    }

    /** CORS: the Vite dev server (another origin) may call the API. */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE");
    }

    /** React Router pages: send them to index.html so a page refresh works. */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/books").setViewName("forward:/index.html");
        registry.addViewController("/books/{id}").setViewName("forward:/index.html");
        registry.addViewController("/books/{id}/edit").setViewName("forward:/index.html");
        registry.addViewController("/books/new").setViewName("forward:/index.html");
        registry.addViewController("/categories").setViewName("forward:/index.html");
        registry.addViewController("/stats").setViewName("forward:/index.html");
    }
}
