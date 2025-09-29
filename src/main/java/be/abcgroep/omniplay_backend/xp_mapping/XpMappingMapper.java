package be.abcgroep.omniplay_backend.xp_mapping;
import be.abcgroep.omniplay_backend.xp_mapping.DTO.XpMappingDTO;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class XpMappingMapper {
    private XpMappingMapper() {}

    public static XpMapping toDomain(XpMappingEntity entity) {
        if (entity == null) return null;

        return new XpMapping(
                entity.getId(),
                entity.getResultName(),
                entity.getXpToEarn(),
                entity.isRankingItem()
        );
    }

    public static List<XpMapping> listToDomain(List<XpMappingEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();

        return entities.stream()
                .filter(Objects::nonNull)
                .map(XpMappingMapper::toDomain)
                .toList();
    }

    public static XpMappingDTO toDTO(XpMapping xpMapping) {
        if (xpMapping == null) return null;

        return new XpMappingDTO(
                xpMapping.getId(),
                xpMapping.getResultName(),
                xpMapping.getXpToEarn(),
                xpMapping.isRankingItem()
        );
    }

    public static List<XpMappingDTO> listToDTO(List<XpMapping> xpMappings) {
        if (xpMappings == null || xpMappings.isEmpty()) return Collections.emptyList();

        return xpMappings.stream()
                .filter(Objects::nonNull)
                .map(XpMappingMapper::toDTO)
                .toList();
    }

    public static XpMappingEntity toEntity(XpMapping xpMapping) {
        if (xpMapping == null) return null;

        return new XpMappingEntity(
                xpMapping.getId(),
                xpMapping.getResultName(),
                xpMapping.getXpToEarn(),
                xpMapping.isRankingItem()
        );
    }

    public static List<XpMappingEntity> listToEntity(List<XpMapping> xpMappings) {
        if (xpMappings == null || xpMappings.isEmpty()) return Collections.emptyList();

        return xpMappings.stream()
                .filter(Objects::nonNull)
                .map(XpMappingMapper::toEntity)
                .toList();
    }
}
