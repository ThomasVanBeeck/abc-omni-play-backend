package be.abcgroep.omniplay_backend.score;
import be.abcgroep.omniplay_backend.activity.ActivityMapper;
import be.abcgroep.omniplay_backend.score.DTO.ScoreDTO;
import be.abcgroep.omniplay_backend.user.UserMapper;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class ScoreMapper {
    private ScoreMapper() {}

    public static Score toDomain(ScoreEntity entity) {
        if (entity == null) return null;

        return new Score(
                entity.getId(),
                UserMapper.toDomain(entity.getUserEntity()),
                ActivityMapper.toDomain(entity.getActivityEntity()),
                entity.getResult(),
                entity.getXpEarned(),
                entity.getScoreDate()
        );
    }

    public static List<Score> listToDomain(List<ScoreEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(ScoreMapper::toDomain)
                .toList();
    }

    public static ScoreDTO toDTO(Score score) {
        if (score == null) return null;
        return new ScoreDTO(
                score.getId(),
                score.getResult()
        );
    }

    public static List<ScoreDTO> listToDTO(List<Score> scores) {
        if (scores == null || scores.isEmpty()) return Collections.emptyList();
        return scores.stream()
                .filter(Objects::nonNull)
                .map(ScoreMapper::toDTO)
                .toList();
    }

    public static ScoreEntity toEntity(Score score) {
        if (score == null) return null;
        return new ScoreEntity(
                score.getId(),
                UserMapper.toEntity(score.getUser()),
                ActivityMapper.toEntity(score.getActivity()),
                score.getResult(),
                score.getXpEarned(),
                score.getScoreDate()
        );
    }

    public static List<ScoreEntity> listToEntity(List<Score> scores) {
        if (scores == null || scores.isEmpty()) return Collections.emptyList();
        return scores.stream()
                .filter(Objects::nonNull)
                .map(ScoreMapper::toEntity)
                .toList();
    }
}