package be.abcgroep.omniplay_backend.xp_mapping;

import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

public interface XpMappingPort {

    List<XpMapping> findAll(Sort id);
    Optional<XpMapping> findByResultName(String resultName);
    Optional<XpMapping> findById(Long id);
    void save(XpMappingEntity xpMappingEntity);
    long count();
}
