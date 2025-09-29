package be.abcgroep.omniplay_backend.xp_mapping;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface XpMappingRepository extends JpaRepository<XpMappingEntity, Long> {

    Optional<XpMappingEntity> findByResultName(String resultName);
}