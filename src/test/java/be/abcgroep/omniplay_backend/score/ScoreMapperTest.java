package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.activity.Activity;
import be.abcgroep.omniplay_backend.activity.ActivityEntity;
import be.abcgroep.omniplay_backend.score.DTO.ScoreDTO;
import be.abcgroep.omniplay_backend.user.User;
import be.abcgroep.omniplay_backend.user.UserEntity;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ScoreMapperTest {

    @Test
    void testToDomain() {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(100L);

        ActivityEntity activityEntity = new ActivityEntity();
        activityEntity.setId(200L);

        ScoreEntity entity = new ScoreEntity(
                1L,
                userEntity,
                activityEntity,
                "Result",
                (short) 123,
                LocalDate.of(2025,1,1)
        );

        Score score = ScoreMapper.toDomain(entity);
        assertNotNull(score);
        assertEquals(1L, score.getId());
        assertEquals(100L, score.getUser().getId());
        assertEquals(200L, score.getActivity().getId());
        assertEquals("Result", score.getResult());
        assertEquals((short) 123, score.getXpEarned());
        assertEquals(LocalDate.of(2025,1,1), score.getScoreDate());
    }

    @Test
    void testToDTO() {

        User user = new User();
        user.setId(100L);

        Activity activity = new Activity();
        activity.setId(200L);

        Score score = new Score(
                1L,
                user,
                activity,
                "Result",
                (short) 123,
                LocalDate.of(2025,1,1)
        );

        ScoreDTO scoreDTO = ScoreMapper.toDTO(score);
        assertNotNull(scoreDTO);
        assertEquals(1L, scoreDTO.getId());
        assertEquals("Result", scoreDTO.getResult());
    }

    @Test
    void testToEntity() {

        User user = new User();
        user.setId(100L);

        Activity activity = new Activity();
        activity.setId(200L);

        Score score = new Score(
                1L,
                user,
                activity,
                "Result",
                (short) 123,
                LocalDate.of(2025,1,1)
        );

        ScoreEntity entity = ScoreMapper.toEntity(score);
        assertNotNull(entity);
        assertEquals(1L, entity.getId());
        assertEquals(100L, entity.getUserEntity().getId());
        assertEquals(200L, entity.getActivityEntity().getId());
        assertEquals("Result", entity.getResult());
        assertEquals((short) 123, entity.getXpEarned());
        assertEquals(LocalDate.of(2025,1,1), entity.getScoreDate());
    }

    @Test
    void testListToDomain() {
        ScoreEntity entity1 = new ScoreEntity();
        ScoreEntity entity2 = new ScoreEntity();
        ScoreEntity entity3 = null;
        List<Score> scores = ScoreMapper.listToDomain(Arrays.asList(entity1, entity2, entity3));
        assertEquals(2, scores.size());
    }

    @Test
    void testListToEntity() {
        Score score1 = new Score();
        Score score2 = new Score();
        Score score3 = null;
        List<ScoreEntity> entities = ScoreMapper.listToEntity(Arrays.asList(score1, score2, score3));
        assertEquals(2, entities.size());
    }

    @Test
    void testListToDTO() {
        Score score1 = new Score();
        Score score2 = new Score();
        Score score3 = null;
        List<ScoreDTO> scoreDTOs = ScoreMapper.listToDTO(Arrays.asList(score1, score2, score3));
        assertEquals(2, scoreDTOs.size());
    }
}