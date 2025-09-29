package be.abcgroep.omniplay_backend.debug;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/api/debug")
public class TokenContentController {

    @GetMapping("/token")
    public ResponseEntity<String> getCurrentUser(@AuthenticationPrincipal Jwt jwt) {
        if (jwt == null) {
            System.out.println("no jwt found!");
            return ResponseEntity.status(401).body("No JWT token found");
        }
        System.out.println("=== JWT Token Content ===");
        jwt.getClaims().forEach((key, value) -> System.out.println(key + ": " + value));
        System.out.println("========================");

        return ResponseEntity.ok("Check de server console voor de volledige token inhoud.");
    }
}


