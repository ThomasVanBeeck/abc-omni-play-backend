package be.abcgroep.omniplay_backend.xp_mapping;

import be.abcgroep.omniplay_backend.xp_mapping.DTO.XpMappingDTO;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class XpMappingMapperTest {

    @Test
    void testToDomain() {
        XpMappingEntity entity = new XpMappingEntity(
                1L,
                "Result",
                (short) 123,
                false
        );

        XpMapping xpMapping = XpMappingMapper.toDomain(entity);
        assertNotNull(xpMapping);
        assertEquals(1L, xpMapping.getId());
        assertEquals("Result", xpMapping.getResultName());
        assertEquals((short)123, xpMapping.getXpToEarn());
        assertFalse(xpMapping.isRankingItem());
    }

    @Test
    void testToDTO() {
        XpMapping xpMapping = new XpMapping(
                1L,
                "Result",
                (short) 456,
                false
        );

        XpMappingDTO xpMappingDTO = XpMappingMapper.toDTO(xpMapping);
        assertNotNull(xpMappingDTO);
        assertEquals(1L, xpMappingDTO.getId());
        assertEquals("Result", xpMappingDTO.getResultName());
        assertEquals((short)456, xpMappingDTO.getXpToEarn());
        assertFalse(xpMappingDTO.isRankingItem());
    }

    @Test
    void testToEntity() {
        XpMapping xpMapping = new XpMapping(
                5L,
                "Result",
                (short) 555,
                false
        );

        XpMappingEntity entity = XpMappingMapper.toEntity(xpMapping);
        assertNotNull(entity);
        assertNotNull(entity);
        assertEquals(5L, entity.getId());
        assertEquals("Result", entity.getResultName());
        assertEquals((short)555, entity.getXpToEarn());
        assertFalse(entity.isRankingItem());
    }

    @Test
    void testListToDomain() {
        XpMappingEntity entity1 = new XpMappingEntity();
        XpMappingEntity entity2 = new XpMappingEntity();
        XpMappingEntity entity3 = null;

        List<XpMapping> xpMappingList = XpMappingMapper.listToDomain(Arrays.asList(entity1, entity2, entity3));
        assertEquals(2, xpMappingList.size());
    }

    @Test
    void testListToEntity() {
        XpMapping xpMapping1 = new XpMapping();
        XpMapping xpMapping2 = new XpMapping();
        XpMapping xpMapping3 = null;
        List<XpMappingEntity> entities = XpMappingMapper.listToEntity(Arrays.asList(xpMapping1, xpMapping2, xpMapping3));
        assertEquals(2, entities.size());
    }

    @Test
    void testListToDTO() {
        XpMapping xpMapping1 = new XpMapping();
        XpMapping xpMapping2 = new XpMapping();
        XpMapping xpMapping3 = null;
        List<XpMappingDTO> xpMappingDTOs = XpMappingMapper.listToDTO(Arrays.asList(xpMapping1, xpMapping2, xpMapping3));
        assertEquals(2, xpMappingDTOs.size());
    }
}