package be.abcgroep.omniplay_backend.activity_type;

import be.abcgroep.omniplay_backend.activity_type.DTO.ActivityTypeDTO;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class ActivityTypeMapper {
    private ActivityTypeMapper() {}

    public static ActivityType toDomain(ActivityTypeEntity entity) {
        if (entity == null) return null;

        return new ActivityType(
                entity.getId(),
                entity.getName(),
                entity.getMinParticipants(),
                entity.getMaxParticipants(),
                entity.getDuration(),
                entity.isHasRanking(),
                entity.getTeamsPerActivity(),
                entity.isDeleted()
        );
    }

    public static List<ActivityType> listToDomain(List<ActivityTypeEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(ActivityTypeMapper::toDomain)
                .toList();
    }

    public static ActivityTypeDTO toDTO(ActivityType activityType) {
        if (activityType == null) return null;

        return new ActivityTypeDTO(
                activityType.getId(),
                activityType.getName(),
                activityType.getMinParticipants(),
                activityType.getMaxParticipants(),
                activityType.getDuration(),
                activityType.isHasRanking(),
                activityType.getTeamsPerActivity(),
                activityType.isDeleted()
        );
    }

    public static List<ActivityTypeDTO> listToDTO(List<ActivityType> activityTypes) {
        if (activityTypes == null || activityTypes.isEmpty()) return Collections.emptyList();
        return activityTypes.stream()
                .filter(Objects::nonNull)
                .map(ActivityTypeMapper::toDTO)
                .toList();
    }

    public static ActivityTypeEntity toEntity(ActivityType activityType) {
        if (activityType == null) return null;

        return new ActivityTypeEntity(
                activityType.getId(),
                activityType.getName(),
                activityType.getMinParticipants(),
                activityType.getMaxParticipants(),
                activityType.getDuration(),
                activityType.isHasRanking(),
                activityType.getTeamsPerActivity(),
                activityType.isDeleted()
        );
    }

    public static List<ActivityTypeEntity> listToEntity(List<ActivityType> activityTypes) {
        if (activityTypes == null || activityTypes.isEmpty()) return Collections.emptyList();

        return activityTypes.stream()
                .filter(Objects::nonNull)
                .map(ActivityTypeMapper::toEntity)
                .toList();
    }
}
