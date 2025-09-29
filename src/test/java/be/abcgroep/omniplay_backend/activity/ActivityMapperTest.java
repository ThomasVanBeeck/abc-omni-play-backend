package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.activity.DTO.ActivityDTO;
import be.abcgroep.omniplay_backend.activity.DTO.ActivityDetailedDTO;
import be.abcgroep.omniplay_backend.activity.DTO.ActivityResultDTO;
import be.abcgroep.omniplay_backend.activity.DTO.ActivityScoreFormDTO;
import be.abcgroep.omniplay_backend.activity_type.ActivityType;
import be.abcgroep.omniplay_backend.activity_type.ActivityTypeEntity;
import be.abcgroep.omniplay_backend.user.User;
import be.abcgroep.omniplay_backend.user.UserEntity;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class ActivityMapperTest {

    @Test
    void testToDomain() {
        UserEntity ownerEntity = new UserEntity();
        ownerEntity.setId(10L);

        ActivityTypeEntity activityTypeEntity = new ActivityTypeEntity();
        activityTypeEntity.setId(20L);

        UserEntity participant1 = new UserEntity();
        participant1.setId(30L);

        UserEntity participant2 = new UserEntity();
        participant2.setId(31L);

        ActivityStatus status = ActivityStatus.OPEN;

        ActivityEntity entity = new ActivityEntity(
                1L,
                ownerEntity,
                activityTypeEntity,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                status,
                List.of(participant1, participant2)
        );

        Activity activity = ActivityMapper.toDomain(entity);

        assertNotNull(activity);
        assertEquals(1L, activity.getId());
        assertEquals(10L, activity.getOwner().getId());
        assertEquals(20L, activity.getActivityType().getId());
        assertEquals(123L, activity.getCompetitionId());
        assertEquals("Name", activity.getName());
        assertEquals("Category", activity.getCategory());
        assertEquals("Description", activity.getDescription());
        assertEquals(LocalDate.of(2025,4,1), activity.getActivityDate());
        assertEquals(LocalDate.of(2025,3,25), activity.getDeadlineDate());
        assertEquals(LocalTime.of(14,0), activity.getStartTime());
        assertEquals(LocalTime.of(17,0), activity.getEndTime());
        assertEquals(ActivityStatus.OPEN, activity.getActivityStatus());
        assertEquals(2, activity.getParticipants().size());
        assertEquals(30L, activity.getParticipants().get(0).getId());
        assertEquals(31L, activity.getParticipants().get(1).getId());
    }

    @Test
    void testToDTO() {
        User owner = new User();
        owner.setId(10L);

        ActivityType activityType = new ActivityType();
        activityType.setId(20L);

        User participant1 = new User();
        participant1.setId(30L);

        User participant2 = new User();
        participant2.setId(31L);

        Activity activity = new Activity(
                11L,
                owner,
                activityType,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                ActivityStatus.OPEN,
                List.of(participant1, participant2)
        );


        ActivityDTO activityDTO = ActivityMapper.toDTO(activity);
        assertNotNull(activityDTO);
        assertEquals(11L, activityDTO.getId());
        assertEquals("Name", activityDTO.getName());
        assertEquals(LocalDate.of(2025,4,1), activityDTO.getActivityDate());
        assertEquals(ActivityStatus.OPEN, activityDTO.getActivityStatus());
        assertEquals(10L, activityDTO.getOwnerId());
    }



    @Test
    void testToDetailedDTO() {
        User owner = new User();
        owner.setId(10L);

        ActivityType activityType = new ActivityType();
        activityType.setId(20L);

        User participant1 = new User();
        participant1.setId(30L);

        User participant2 = new User();
        participant2.setId(31L);

        Activity activity = new Activity(
                11L,
                owner,
                activityType,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                ActivityStatus.OPEN,
                List.of(participant1, participant2)
        );
        ActivityDetailedDTO detailedDTO = ActivityMapper.toDetailedDTO(activity);
        assertNotNull(detailedDTO);
        assertEquals(11L, detailedDTO.getId());
        assertEquals(10L, detailedDTO.getOwnerDTO().getId());
        assertEquals("Name", detailedDTO.getName());
        assertEquals("Category", detailedDTO.getCategory());
        assertEquals("Description", detailedDTO.getDescription());
        assertEquals(LocalDate.of(2025,4,1), detailedDTO.getActivityDate());
        assertEquals(LocalDate.of(2025,3,25), detailedDTO.getDeadlineDate());
        assertEquals(LocalTime.of(14,0), detailedDTO.getStartTime());
        assertEquals(LocalTime.of(17,0), detailedDTO.getEndTime());
        assertEquals(ActivityStatus.OPEN, detailedDTO.getActivityStatus());
        assertEquals(30L, detailedDTO.getParticipantDTOs().get(0).getId());
        assertEquals(31L, detailedDTO.getParticipantDTOs().get(1).getId());
        assertEquals(2, detailedDTO.getParticipantDTOs().size());
    }

    @Test
    void testWithResultToDTO() {
        User owner = new User();
        owner.setId(10L);

        ActivityType activityType = new ActivityType();
        activityType.setId(20L);

        User participant1 = new User();
        participant1.setId(30L);

        User participant2 = new User();
        participant2.setId(31L);

        Activity activity = new Activity(
                11L,
                owner,
                activityType,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                ActivityStatus.OPEN,
                List.of(participant1, participant2)
        );
        String result = "Result";
        ActivityResultDTO activityResultDTO = ActivityMapper.withResultToDTO(activity, result);
        assertNotNull(activityResultDTO);
        assertEquals(11L, activityResultDTO.getId());
        assertEquals("Name", activityResultDTO.getName());
        assertEquals(LocalDate.of(2025,4,1), activityResultDTO.getActivityDate());
        assertEquals(ActivityStatus.OPEN, activityResultDTO.getActivityStatus());
        assertEquals(10L, activityResultDTO.getOwnerId());
        assertEquals("Result", activityResultDTO.getResult());
    }

    @Test
    void testToScoreFormDTO() {
        User owner = new User();
        owner.setId(10L);

        ActivityType activityType = new ActivityType();
        activityType.setId(20L);
        activityType.setHasRanking(false);
        activityType.setTeamsPerActivity((short)3);

        User participant1 = new User();
        participant1.setId(30L);

        User participant2 = new User();
        participant2.setId(31L);

        Activity activity = new Activity(
                11L,
                owner,
                activityType,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                ActivityStatus.OPEN,
                List.of(participant1, participant2)
        );
        ActivityScoreFormDTO activityScoreFormDTO = ActivityMapper.toScoreFormDTO(activity);
        assertNotNull(activityScoreFormDTO);
        assertEquals(11L, activityScoreFormDTO.getId());
        assertEquals("Name", activityScoreFormDTO.getName());
        assertFalse(activityScoreFormDTO.isHasRanking());
        assertEquals((short)3,activityScoreFormDTO.getTeamsPerActivity());
    }

    @Test
    void testToEntity() {
        User owner = new User();
        owner.setId(10L);

        ActivityType activityType = new ActivityType();
        activityType.setId(20L);

        User participant1 = new User();
        participant1.setId(30L);

        User participant2 = new User();
        participant2.setId(31L);

        ActivityStatus status = ActivityStatus.OPEN;

        Activity activity = new Activity(
                1L,
                owner,
                activityType,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                status,
                List.of(participant1, participant2)
        );

        ActivityEntity entity = ActivityMapper.toEntity(activity);

        assertNotNull(entity);
        assertEquals(1L, entity.getId());
        assertEquals(10L, entity.getOwnerEntity().getId());
        assertEquals(20L, entity.getActivityTypeEntity().getId());
        assertEquals(123L, entity.getCompetitionId());
        assertEquals("Name", entity.getName());
        assertEquals("Category", entity.getCategory());
        assertEquals("Description", entity.getDescription());
        assertEquals(LocalDate.of(2025,4,1), entity.getActivityDate());
        assertEquals(LocalDate.of(2025,3,25), entity.getDeadlineDate());
        assertEquals(LocalTime.of(14,0), entity.getStartTime());
        assertEquals(LocalTime.of(17,0), entity.getEndTime());
        assertEquals(ActivityStatus.OPEN, entity.getActivityStatus());
        assertEquals(2, entity.getParticipantEntities().size());
        assertEquals(30L, entity.getParticipantEntities().get(0).getId());
        assertEquals(31L, entity.getParticipantEntities().get(1).getId());
    }

    @Test
    void testListToDomain() {
        ActivityEntity entity1 = new ActivityEntity();
        ActivityEntity entity2 = new ActivityEntity();
        ActivityEntity entity3 = null;
        List<Activity> activities = ActivityMapper.listToDomain(Arrays.asList(entity1, entity2, entity3));
        assertEquals(2, activities.size());
    }

    @Test
    void testListToEntity() {
        Activity activity1 = new Activity();
        Activity activity2 = new Activity();
        Activity activity3 = null;
        List<ActivityEntity> activityEntities = ActivityMapper.listToEntity(Arrays.asList(activity1, activity2, activity3));
        assertEquals(2, activityEntities.size());
    }

    @Test
    void testListToDTO() {
        Activity activity1 = new Activity();
        User owner1 = new User();
        owner1.setId(80L);
        activity1.setOwner(owner1);

        Activity activity2 = new Activity();
        User owner2 = new User();
        owner2.setId(81L);
        activity2.setOwner(owner2);

        Activity activity3 = null;
        List<ActivityDTO> activityDTOs = ActivityMapper.listToDTO(Arrays.asList(activity1, activity2, activity3));
        assertEquals(2, activityDTOs.size());
    }
}