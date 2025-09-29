package be.abcgroep.omniplay_backend.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "be.abc-groep")
@Component
@EnableScheduling
@EnableAsync
@Getter
@Setter
public class ConfigProperties {
    private String allowedOrigins;
    private String azureClientId;
    private String azureClientSecret;
    private String azureTenantId;
    private String jwtIssuer;
    private String jwksUri;
}
