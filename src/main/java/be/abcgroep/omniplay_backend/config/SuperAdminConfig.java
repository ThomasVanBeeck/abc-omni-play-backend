package be.abcgroep.omniplay_backend.config;

import java.util.Set;

public class SuperAdminConfig {
    private static final Set<String> SUPERADMIN_EMAILS = Set.of(
            "thomas.vanbeeck@cereus.be"
    );

    public static boolean isSuperAdmin(String email) {
        return SUPERADMIN_EMAILS.contains(email.toLowerCase());
    }
}