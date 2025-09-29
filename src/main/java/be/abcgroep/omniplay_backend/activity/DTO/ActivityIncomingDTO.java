package be.abcgroep.omniplay_backend.activity.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityIncomingDTO {
    private Long activityTypeId;
    private Long ownerId;
    private String name;
    private String category;
    private String description;
    private LocalDate activityDate;
    private LocalDate deadlineDate;
    private LocalTime startTime;
    private LocalTime endTime;
}