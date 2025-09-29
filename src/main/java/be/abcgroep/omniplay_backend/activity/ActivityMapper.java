package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.activity.DTO.ActivityDTO;
import be.abcgroep.omniplay_backend.activity.DTO.ActivityDetailedDTO;
import be.abcgroep.omniplay_backend.activity.DTO.ActivityResultDTO;
import be.abcgroep.omniplay_backend.activity.DTO.ActivityScoreFormDTO;
import be.abcgroep.omniplay_backend.activity_type.ActivityTypeMapper;
import be.abcgroep.omniplay_backend.user.UserMapper;
import java.util.*;

public final class ActivityMapper {

    private ActivityMapper() {}

    public static Activity toDomain(ActivityEntity entity) {
        if (entity == null) return null;

        return new Activity(
                entity.getId(),
                UserMapper.toDomain(entity.getOwnerEntity()),
                ActivityTypeMapper.toDomain(entity.getActivityTypeEntity()),
                entity.getCompetitionId(),
                entity.getName(),
                entity.getCategory(),
                entity.getDescription(),
                entity.getActivityDate(),
                entity.getDeadlineDate(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getActivityStatus(),
                UserMapper.listToDomain(entity.getParticipantEntities())
        );
    }

    public static List<Activity> listToDomain(List<ActivityEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();

        return entities.stream()
                .filter(Objects::nonNull)
                .map(ActivityMapper::toDomain)
                .toList();
    }

    public static ActivityDTO toDTO(Activity activity) {
        if (activity == null) return null;

        return new ActivityDTO(
                activity.getId(),
                activity.getName(),
                activity.getActivityDate(),
                activity.getActivityStatus(),
                activity.getOwner().getId());
    }

    public static List<ActivityDTO> listToDTO(List<Activity> activities) {
        if (activities == null || activities.isEmpty()) return Collections.emptyList();

        return activities.stream()
                .filter(Objects::nonNull)
                .map(ActivityMapper::toDTO)
                .toList();
    }

    public static ActivityDetailedDTO toDetailedDTO(Activity activity) {
        if (activity == null) return null;

        return new ActivityDetailedDTO(
                activity.getId(),
                UserMapper.toDTO(activity.getOwner()),
                ActivityTypeMapper.toDTO(activity.getActivityType()),
                activity.getCompetitionId(),
                activity.getName(),
                activity.getCategory(),
                activity.getDescription(),
                activity.getActivityDate(),
                activity.getDeadlineDate(),
                activity.getStartTime(),
                activity.getEndTime(),
                activity.getActivityStatus(),
                UserMapper.listToDTO(activity.getParticipants())
        );
    }

    public static ActivityScoreFormDTO toScoreFormDTO(Activity activity) {
        if (activity == null) return null;

        return new ActivityScoreFormDTO(
                activity.getId(),
                activity.getName(),
                activity.getActivityType().isHasRanking(),
                activity.getActivityType().getTeamsPerActivity(),
                UserMapper.listToDTO(activity.getParticipants())
        );
    }

    public static ActivityResultDTO withResultToDTO(Activity activity, String result) {
        if (activity == null || result == null) return null;

        return new ActivityResultDTO(
                activity.getId(),
                activity.getName(),
                activity.getActivityDate(),
                activity.getActivityStatus(),
                activity.getOwner().getId(),
                result);
    }

    public static ActivityEntity toEntity(Activity activity) {
        if (activity == null) return null;

        return new ActivityEntity(
                activity.getId(),
                UserMapper.toEntity(activity.getOwner()),
                ActivityTypeMapper.toEntity(activity.getActivityType()),
                activity.getCompetitionId(),
                activity.getName(),
                activity.getCategory(),
                activity.getDescription(),
                activity.getActivityDate(),
                activity.getDeadlineDate(),
                activity.getStartTime(),
                activity.getEndTime(),
                activity.getActivityStatus(),
                UserMapper.listToEntity(activity.getParticipants())
        );
    }

    public static List<ActivityEntity> listToEntity(List<Activity> activities) {
        if (activities == null || activities.isEmpty()) return Collections.emptyList();

        return activities.stream()
                .filter(Objects::nonNull)
                .map(ActivityMapper::toEntity)
                .toList();
    }
}