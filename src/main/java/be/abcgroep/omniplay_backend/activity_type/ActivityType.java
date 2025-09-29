package be.abcgroep.omniplay_backend.activity_type;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityType {
    private Long id;
    private String name;
    private short minParticipants;
    private short maxParticipants;
    private short duration;
    private boolean hasRanking;
    private short teamsPerActivity;
    private boolean isDeleted;
}