package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.activity.ActivityEntity;
import be.abcgroep.omniplay_backend.user.UserEntity;

import java.util.Optional;

public interface ScorePort {
    Optional<Score> findByUserEntityAndActivityEntity(UserEntity userEntity, ActivityEntity activityEntity);
    void save(ScoreEntity scoreEntity);
}