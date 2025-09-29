package be.abcgroep.omniplay_backend.activity_type.DTO;

import lombok.Data;

@Data
public class ActivityTypeDTO {
    private Long id;
    private String name;
    private short minParticipants;
    private short maxParticipants;
    private short duration;
    private boolean hasRanking;
    private short teamsPerActivity;
    private boolean isDeleted;

    public ActivityTypeDTO(Long id, String name, short minParticipants,
                           short maxParticipants, short duration, boolean hasRanking,
                           short teamsPerActivity, boolean isDeleted) {
    this.id = id;
    this.name = name;
    this.minParticipants = minParticipants;
    this.maxParticipants = maxParticipants;
    this.duration = duration;
    this.hasRanking = hasRanking;
    this.teamsPerActivity = teamsPerActivity;
    this.isDeleted = isDeleted;
    }
}