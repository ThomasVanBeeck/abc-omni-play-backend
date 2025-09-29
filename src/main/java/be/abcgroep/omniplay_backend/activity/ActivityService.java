package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.activity.DTO.ActivityIncomingDTO;
import be.abcgroep.omniplay_backend.activity_type.ActivityType;
import be.abcgroep.omniplay_backend.activity_type.ActivityTypePort;
import be.abcgroep.omniplay_backend.user.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.*;

@Service
public class ActivityService {

    private final ActivityPort activityPort;
    private final ActivityTypePort activityTypePort;
    private final UserPort userPort;

    @Autowired
    public ActivityService(ActivityPort activityPort, ActivityTypePort activityTypePort, UserPort userPort) {
        this.activityPort = activityPort;
        this.activityTypePort = activityTypePort;
        this.userPort = userPort;
    }

    public Optional<Activity> findById(Long id) {
        return activityPort.findById(id);
    }

    public Page<Activity> findUpcomingActivities(Pageable pageable) {
        LocalDate date = LocalDate.now();
        return activityPort.findByActivityStatusInAndActivityDateGreaterThanEqual(List.of(ActivityStatus.OPEN, ActivityStatus.FULL), date, pageable);
    }

    public Page<Activity> findClosedActivitiesByUserId(Long userId, Pageable pageable) {
        UserEntity participant = userPort.findById(userId)
                .map(UserMapper::toEntity)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return activityPort.findByParticipantEntitiesContainingAndActivityStatusIn(participant, List.of(ActivityStatus.CLOSED), pageable);
    }

    public Page<Activity> findOpenFullActivitiesByUserId(Long userId, Pageable pageable) {
        UserEntity participant = userPort.findById(userId)
                .map(UserMapper::toEntity)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return activityPort.findByParticipantEntitiesContainingAndActivityStatusIn(participant, List.of(ActivityStatus.OPEN, ActivityStatus.FULL), pageable);
    }

    public void joinActivity(Long activityId, Long userId, String objectId) {
        User user = userPort.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (!user.getObjectId().equals(objectId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden. Wrong user.");
        }
        Activity activity = activityPort.findById(activityId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Activity not found"));
        if (activity.getParticipants().size() >= activity.getActivityType().getMaxParticipants())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No more participants allowed.");
        if (activity.getParticipants().size() +1 >= activity.getActivityType().getMaxParticipants())
            activity.setActivityStatus(ActivityStatus.FULL);
        if (!activity.getParticipants().contains(user)) {
            List<User> updatedParticipants = new ArrayList<>(activity.getParticipants());
            updatedParticipants.add(user);
            activity.setParticipants(updatedParticipants);
            activityPort.save(ActivityMapper.toEntity(activity));
        } else {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already joined activity.");
        }
    }

    public void leaveActivity(Long activityId, Long userId, String objectId) {
        User user = userPort.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (!user.getObjectId().equals(objectId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden. Wrong user.");
        }
        Activity activity = activityPort.findById(activityId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Activity not found"));
        if (activity.getParticipants().size() -1 < activity.getActivityType().getMaxParticipants())
            activity.setActivityStatus(ActivityStatus.OPEN);
        if (activity.getParticipants().contains(user)) {
            List<User> updatedParticipants = new ArrayList<>(activity.getParticipants());
            updatedParticipants.remove(user);
            activity.setParticipants(updatedParticipants);

            activityPort.save(ActivityMapper.toEntity(activity));
        } else {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already joined activity.");
        }
    }

    public void kickUserFromActivity(Long activityId, Long userId, String objectId) {
        User userToDelete = userPort.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User to delete from activity not found"));
        User userGlobal = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Activity activity = activityPort.findById(activityId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Activity not found"));

        if (!EnumSet.of(ActivityStatus.OPEN, ActivityStatus.FULL).contains(activity.getActivityStatus())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden action for this activity.");
        }

        if ((userGlobal.getAppRole() == AppRole.ADMIN || userGlobal.getAppRole() == AppRole.SUPERADMIN)
                || Objects.equals(userGlobal.getId(), activity.getOwner().getId())) {
            if (activity.getParticipants().size() - 1 < activity.getActivityType().getMaxParticipants())
                activity.setActivityStatus(ActivityStatus.OPEN);
            if (activity.getParticipants().contains(userToDelete)) {
                List<User> updatedParticipants = new ArrayList<>(activity.getParticipants());
                updatedParticipants.remove(userToDelete);
                activity.setParticipants(updatedParticipants);
                activityPort.save(ActivityMapper.toEntity(activity));
            }
        } else throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden action for this user.");
    }

    public void newActivity(ActivityIncomingDTO dto, String objectId) {
        Activity activity = new Activity();

        ActivityType type = activityTypePort.findById(dto.getActivityTypeId())
                .orElseThrow(() -> new RuntimeException("ActivityType not found"));

        User user = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        List<User> participants = new ArrayList<>();
        participants.add(user);

        activity.setOwner(user);
        activity.setActivityType(type);
        activity.setName(dto.getName());
        activity.setCategory(dto.getCategory());
        activity.setDescription(dto.getDescription());
        activity.setActivityDate(dto.getActivityDate());
        activity.setStartTime(dto.getStartTime());
        activity.setEndTime(dto.getEndTime());
        activity.setDeadlineDate(dto.getDeadlineDate());
        activity.setParticipants(participants);
        ActivityEntity entity = ActivityMapper.toEntity(activity);

        activityPort.save(entity);
    }

    public void editActivity(Long activityId, ActivityIncomingDTO dto, String objectId) {
        Activity activity = activityPort.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));

        ActivityType type = activityTypePort.findById(dto.getActivityTypeId())
                .orElseThrow(() -> new RuntimeException("ActivityType not found"));

        User user = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!(user.getAppRole() == AppRole.ADMIN || user.getAppRole() == AppRole.SUPERADMIN) &&
                !Objects.equals(activity.getOwner().getObjectId(), user.getObjectId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden. Wrong user.");
        }

        activity.setActivityType(type);
        activity.setName(dto.getName());
        activity.setCategory(dto.getCategory());
        activity.setDescription(dto.getDescription());
        activity.setActivityDate(dto.getActivityDate());
        activity.setStartTime(dto.getStartTime());
        activity.setEndTime(dto.getEndTime());
        activity.setDeadlineDate(dto.getDeadlineDate());

        List<User> updatedParticipants = new ArrayList<>(activity.getParticipants());
        if (updatedParticipants.stream().noneMatch(p -> p.getId().equals(activity.getOwner().getId()))) {
            updatedParticipants.add(activity.getOwner());
            activity.setParticipants(updatedParticipants);
        }

        ActivityEntity entity = ActivityMapper.toEntity(activity);

        activityPort.save(entity);
    }

    public void cancelActivity(Long activityId, ActivityStatus status, String objectId) {
        if (status != ActivityStatus.CANCELLED)
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Wrong Activity status");

        Activity activity = activityPort.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found"));

        User user = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!(user.getAppRole() == AppRole.ADMIN || user.getAppRole() == AppRole.SUPERADMIN) &&
                !Objects.equals(activity.getOwner().getObjectId(), user.getObjectId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden. Wrong user.");
        }

        activity.setActivityStatus(ActivityStatus.CANCELLED);
        ActivityEntity entity = ActivityMapper.toEntity(activity);
        activityPort.save(entity);
    }
}