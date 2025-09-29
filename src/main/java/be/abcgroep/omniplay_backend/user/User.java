package be.abcgroep.omniplay_backend.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long id;
    private String objectId;
    private String firstName;
    private String lastName;
    private AppRole appRole;
    private long experiencePoints = 0;
}