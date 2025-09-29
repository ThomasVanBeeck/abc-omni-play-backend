package be.abcgroep.omniplay_backend.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;

import javax.sql.DataSource;

public class OmniplayBackendConfig {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Bean
    public DataSource dataSource() {
        logger.error("Creating datasource EXPLICITLY.");

        return (new EmbeddedDatabaseBuilder())
                .addScript("classpath: schema.sql")
                .addScript("classpath: data.sql")
                .build();
    }
}