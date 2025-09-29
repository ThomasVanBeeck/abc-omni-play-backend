package be.abcgroep.omniplay_backend.activity_type;

import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

public interface ActivityTypePort {

    List<ActivityType> findAll(Sort name);
    Optional<ActivityType> findById(Long id);
    void save(ActivityTypeEntity activityTypeEntity);
    long count();
}
