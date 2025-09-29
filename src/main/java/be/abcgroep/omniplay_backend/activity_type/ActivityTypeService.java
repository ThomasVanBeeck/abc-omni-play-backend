package be.abcgroep.omniplay_backend.activity_type;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityTypeService {

    private final ActivityTypePort activityTypePort;

    @Autowired
    public ActivityTypeService(ActivityTypePort activityTypePort) {
        this.activityTypePort = activityTypePort;
    }

    public List<ActivityType> findAll(Sort name) {
        return activityTypePort.findAll(name);
    }
}