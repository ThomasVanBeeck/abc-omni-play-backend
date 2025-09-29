package be.abcgroep.omniplay_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication
public class OmniplayBackendApplication
        extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(OmniplayBackendApplication.class, args);
    }


    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(OmniplayBackendApplication.class);
    }
}