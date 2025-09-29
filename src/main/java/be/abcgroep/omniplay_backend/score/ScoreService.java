package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.activity.*;
import be.abcgroep.omniplay_backend.activity_type.ActivityTypeEntity;
import be.abcgroep.omniplay_backend.score.DTO.IncomingScoreDTO;
import be.abcgroep.omniplay_backend.user.*;
import be.abcgroep.omniplay_backend.xp_mapping.XpMapping;
import be.abcgroep.omniplay_backend.xp_mapping.XpMappingPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ScoreService {

    private final ActivityPort activityPort;
    private final UserPort userPort;
    private final ScorePort scorePort;
    private final XpMappingPort xpMappingPort;
    private static final Logger logger = LoggerFactory.getLogger(ScoreService.class);

    @Autowired
    public ScoreService(ActivityPort activityPort,
                        UserPort userPort,
                        ScorePort scorePort,
                        XpMappingPort xpMappingPort) {
        this.activityPort = activityPort;
        this.userPort = userPort;
        this.scorePort = scorePort;
        this.xpMappingPort = xpMappingPort;
    }

    public Optional<Score> findByUserIdAndActivityId(Long userId, Long activityId) {
        User user = userPort.findById(userId).orElse(null);
        Activity activity = activityPort.findById(activityId).orElse(null);
        if (user != null && activity != null) {
            UserEntity userEntity = UserMapper.toEntity(user);
            ActivityEntity activityEntity = ActivityMapper.toEntity(activity);
            return scorePort.findByUserEntityAndActivityEntity(userEntity, activityEntity);
        }
        return Optional.empty();
    }
    @Transactional
    public void newScores(List<IncomingScoreDTO> dtoList, String objectId, Long activityId) {
        LocalDate currentDate = LocalDate.now();
        Activity activity = activityPort.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity not found."));
        if(activity.getActivityStatus() == ActivityStatus.CLOSED || activity.getActivityStatus() == ActivityStatus.CANCELLED)
            throw new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED, "Activity cancelled or closed.");
        User user = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        if (!(user.getAppRole() == AppRole.ADMIN || user.getAppRole() == AppRole.SUPERADMIN) &&
                !Objects.equals(activity.getOwner().getObjectId(), user.getObjectId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden. Wrong user.");
        }
        activity.setActivityStatus(ActivityStatus.CLOSED);
        activityPort.save(ActivityMapper.toEntity(activity));
        List<User> usersToUpdate = new ArrayList<>();
        for (IncomingScoreDTO score : dtoList) {
            User scoreUser = userPort.findById(score.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found."));

            XpMapping xpMapping = xpMappingPort.findByResultName(score.getResult())
                .orElseThrow(() -> new RuntimeException("Result name not found."));

            Optional<Score> existingScoreOpt = scorePort.findByUserEntityAndActivityEntity(UserMapper.toEntity(scoreUser),ActivityMapper.toEntity(activity));

            if (existingScoreOpt.isPresent()) {
                Score existingScore = existingScoreOpt.get();
                existingScore.setResult(score.getResult());
                existingScore.setScoreDate(currentDate);
                existingScore.setXpEarned(xpMapping.getXpToEarn());
                scorePort.save(ScoreMapper.toEntity(existingScore));
            } else {
                Score newScore = new Score(
                        scoreUser,
                        activity,
                        score.getResult(),
                        xpMapping.getXpToEarn(),
                        currentDate
                );

            ScoreEntity newScoreEntity = ScoreMapper.toEntity(newScore);
            scorePort.save(newScoreEntity);

            }
            long newXP = scoreUser.getExperiencePoints() + xpMapping.getXpToEarn();
            logger.debug("User id: {}", scoreUser.getId());
            logger.debug("User {} XP : {}", scoreUser.getFirstName(), scoreUser.getExperiencePoints());
            scoreUser.setExperiencePoints(newXP);
            logger.debug(" changed to {}", scoreUser.getExperiencePoints());
            UserEntity scoreUserEntity = UserMapper.toEntity(scoreUser);
            logger.debug(" after mapping (xp): {}", scoreUserEntity.getExperiencePoints());
            usersToUpdate.add(scoreUser);
            Long userId = scoreUser.getId();
            logger.debug("saved user Id: {}", userId);
        }
        List<UserEntity> entitiesToUpdate = UserMapper.listToEntity(usersToUpdate);
        userPort.saveAll(entitiesToUpdate);
    }
}