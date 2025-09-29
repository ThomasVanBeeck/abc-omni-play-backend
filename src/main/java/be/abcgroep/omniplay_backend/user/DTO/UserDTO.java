package be.abcgroep.omniplay_backend.user.DTO;

import be.abcgroep.omniplay_backend.user.AppRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private AppRole appRole;
    private long experiencePoints;
}