package be.abcgroep.omniplay_backend.activity.DTO;
import be.abcgroep.omniplay_backend.activity.ActivityStatus;
import be.abcgroep.omniplay_backend.activity_type.DTO.ActivityTypeDTO;
import be.abcgroep.omniplay_backend.user.DTO.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityDetailedDTO {
    private Long id;
    private UserDTO ownerDTO;
    private ActivityTypeDTO activityTypeDTO;
    private Long competitionId;
    private String name;
    private String category;
    private String description;
    private LocalDate activityDate;
    private LocalDate deadlineDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private ActivityStatus activityStatus;
    private List<UserDTO> participantDTOs;
}