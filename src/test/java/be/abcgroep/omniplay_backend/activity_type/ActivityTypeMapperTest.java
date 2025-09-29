package be.abcgroep.omniplay_backend.activity_type;

import be.abcgroep.omniplay_backend.activity_type.DTO.ActivityTypeDTO;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ActivityTypeMapperTest {

    @Test
    void testToDomain() {

        ActivityTypeEntity entity = new ActivityTypeEntity(
                1L,
                "Name",
                (short) 2,
                (short) 10,
                (short) 25,
                true,
                (short)2,
                false
        );

        ActivityType activityType = ActivityTypeMapper.toDomain(entity);
        assertNotNull(activityType);
        assertEquals(1L, activityType.getId());
        assertEquals("Name", activityType.getName());
        assertEquals((short) 2, activityType.getMinParticipants());
        assertEquals((short) 10, activityType.getMaxParticipants());
        assertEquals((short) 25, activityType.getDuration());
        assertTrue(activityType.isHasRanking());
        assertEquals((short) 2, activityType.getTeamsPerActivity());
        assertFalse(activityType.isDeleted());
    }

    @Test
    void testToDTO() {

        ActivityType activityType = new ActivityType(
                1L,
                "Name",
                (short) 2,
                (short) 10,
                (short) 25,
                true,
                (short)2,
                false
        );

        ActivityTypeDTO activityTypeDTO = ActivityTypeMapper.toDTO(activityType);
        assertNotNull(activityTypeDTO);
        assertEquals(1L, activityTypeDTO.getId());
        assertEquals("Name", activityTypeDTO.getName());
        assertEquals((short) 2, activityTypeDTO.getMinParticipants());
        assertEquals((short) 10, activityTypeDTO.getMaxParticipants());
        assertEquals((short) 25, activityTypeDTO.getDuration());
        assertTrue(activityTypeDTO.isHasRanking());
        assertEquals((short) 2, activityTypeDTO.getTeamsPerActivity());
        assertFalse(activityTypeDTO.isDeleted());
    }

    @Test
    void testToEntity() {

        ActivityType activityType = new ActivityType(
                1L,
                "Name",
                (short) 2,
                (short) 10,
                (short) 25,
                true,
                (short)2,
                false
        );

        ActivityTypeEntity entity = ActivityTypeMapper.toEntity(activityType);
        assertNotNull(entity);
        assertEquals(1L, entity.getId());
        assertEquals("Name", entity.getName());
        assertEquals((short) 2, entity.getMinParticipants());
        assertEquals((short) 10, entity.getMaxParticipants());
        assertEquals((short) 25, entity.getDuration());
        assertTrue(entity.isHasRanking());
        assertEquals((short) 2, entity.getTeamsPerActivity());
        assertFalse(entity.isDeleted());
    }

    @Test
    void testListToDomain() {
        ActivityTypeEntity entity1 = new ActivityTypeEntity();
        ActivityTypeEntity entity2 = new ActivityTypeEntity();
        ActivityTypeEntity entity3 = null;
        List<ActivityType> activities = ActivityTypeMapper.listToDomain(Arrays.asList(entity1, entity2, entity3));
        assertEquals(2, activities.size());
    }

    @Test
    void testListToEntity() {
        ActivityType activityType1 = new ActivityType();
        ActivityType activityType2 = new ActivityType();
        ActivityType activityType3 = null;
        List<ActivityTypeEntity> entities = ActivityTypeMapper.listToEntity(Arrays.asList(activityType1, activityType2, activityType3));
        assertEquals(2, entities.size());
    }

    @Test
    void testListToDTO() {
        ActivityType activityType1 = new ActivityType();
        ActivityType activityType2 = new ActivityType();
        ActivityType activityType3 = null;
        List<ActivityTypeDTO> activityTypeDTOs = ActivityTypeMapper.listToDTO(Arrays.asList(activityType1, activityType2, activityType3));
        assertEquals(2, activityTypeDTOs.size());
    }
}