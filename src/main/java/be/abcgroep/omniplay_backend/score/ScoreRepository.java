package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.activity.ActivityEntity;
import be.abcgroep.omniplay_backend.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ScoreRepository extends JpaRepository<ScoreEntity, Long> {

    Optional<ScoreEntity> findByUserEntityAndActivityEntity(UserEntity userEntity, ActivityEntity activityEntity);
}
