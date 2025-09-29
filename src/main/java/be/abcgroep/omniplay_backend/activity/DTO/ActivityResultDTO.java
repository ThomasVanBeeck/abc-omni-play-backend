package be.abcgroep.omniplay_backend.activity.DTO;

import be.abcgroep.omniplay_backend.activity.ActivityStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityResultDTO {
    private Long id;
    private String name;
    private LocalDate activityDate;
    private ActivityStatus activityStatus;
    private Long ownerId;
    private String result;
}