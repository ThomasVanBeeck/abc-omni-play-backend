package be.abcgroep.omniplay_backend.activity_type;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ActivityTypeAdapter implements ActivityTypePort{
    private final ActivityTypeRepository activityTypeRepository;

    public ActivityTypeAdapter(ActivityTypeRepository activityTypeRepository) {
        this.activityTypeRepository = activityTypeRepository;
    }

    @Override
    public List<ActivityType> findAll(Sort name) {
        List<ActivityTypeEntity> entities = activityTypeRepository.findAll(name);
        return ActivityTypeMapper.listToDomain(entities);
    }

    public Optional<ActivityType> findById(Long id) {
        return activityTypeRepository.findById(id)
                .map(ActivityTypeMapper::toDomain);
    }

    @Override
    public void save(ActivityTypeEntity activityTypeEntity) {
        Optional.of(activityTypeRepository.save(activityTypeEntity))
                .map(ActivityTypeMapper::toDomain);
    }

    @Override
    public long count() {
        return activityTypeRepository.count();
    }
}