package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.user.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class ActivityAdapter implements ActivityPort {
    private final ActivityRepository activityRepository;

    public ActivityAdapter(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    @Override
    public Page<Activity> findByActivityStatusInAndActivityDateGreaterThanEqual(List<ActivityStatus> list, LocalDate date, Pageable pageable) {
        Page<ActivityEntity> entityPage = activityRepository.findByActivityStatusInAndActivityDateGreaterThanEqual(list, date, pageable);
        List<Activity> domainActivities = ActivityMapper.listToDomain(entityPage.getContent());
        return new PageImpl<>(domainActivities, pageable, entityPage.getTotalElements());
    }

    @Override
    public Page<Activity> findByParticipantEntitiesContainingAndActivityStatusIn(UserEntity user, List<ActivityStatus> list, Pageable pageable) {
        Page<ActivityEntity> entityPage = activityRepository.findByParticipantEntitiesContainingAndActivityStatusIn(user, list, pageable);
        List<Activity> domainActivities = ActivityMapper.listToDomain(entityPage.getContent());
        return new PageImpl<>(domainActivities, pageable, entityPage.getTotalElements());
    }

    @Override
    public Optional<Activity> findById(Long id) {
        return activityRepository.findById(id)
                .map(ActivityMapper::toDomain);
    }

    @Override
    public void save(ActivityEntity activityEntity) {
        Optional.of(activityRepository.save(activityEntity));
    }
}