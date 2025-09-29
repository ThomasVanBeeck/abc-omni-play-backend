package be.abcgroep.omniplay_backend.activity.DTO;

import be.abcgroep.omniplay_backend.user.DTO.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityScoreFormDTO {
    private Long id;
    private String name;
    private boolean hasRanking;
    private short teamsPerActivity = (short) 0;
    private List<UserDTO> participantDTOs;
}