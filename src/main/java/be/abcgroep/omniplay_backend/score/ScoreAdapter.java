package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.activity.ActivityEntity;
import be.abcgroep.omniplay_backend.user.UserEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ScoreAdapter implements ScorePort {
    private final ScoreRepository scoreRepository;

    public ScoreAdapter(ScoreRepository scoreRepository) {
        this.scoreRepository = scoreRepository;
    }

    @Override
    public Optional<Score> findByUserEntityAndActivityEntity(UserEntity userEntity, ActivityEntity activityEntity) {
        return scoreRepository.findByUserEntityAndActivityEntity(userEntity, activityEntity)
                .map(ScoreMapper::toDomain);
    }

    @Override
    public void save(ScoreEntity scoreEntity) {
        Optional.of(scoreRepository.save(scoreEntity))
                .map(ScoreMapper::toDomain);
    }
}