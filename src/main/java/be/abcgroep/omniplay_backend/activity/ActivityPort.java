package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.user.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ActivityPort {

    Page<Activity> findByActivityStatusInAndActivityDateGreaterThanEqual(List<ActivityStatus> list, LocalDate date, Pageable pageable);
    Page<Activity> findByParticipantEntitiesContainingAndActivityStatusIn(UserEntity user, List<ActivityStatus> list, Pageable pageable);
    Optional<Activity> findById(Long id);
    void save(ActivityEntity activityEntity);
}