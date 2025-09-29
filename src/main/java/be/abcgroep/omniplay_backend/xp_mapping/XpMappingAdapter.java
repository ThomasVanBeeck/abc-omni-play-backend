package be.abcgroep.omniplay_backend.xp_mapping;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class XpMappingAdapter implements XpMappingPort {
    private final XpMappingRepository xpMappingRepository;

    public XpMappingAdapter(XpMappingRepository xpMappingRepository) {
        this.xpMappingRepository = xpMappingRepository;
    }

    @Override
    public List<XpMapping> findAll(Sort id) {
        List<XpMappingEntity> entities = xpMappingRepository.findAll(id);
        return XpMappingMapper.listToDomain(entities);
    }

    @Override
    public Optional<XpMapping> findByResultName(String resultName) {
        return xpMappingRepository.findByResultName(resultName)
                .map(XpMappingMapper::toDomain);
    }

    @Override
    public Optional<XpMapping> findById(Long id) {
        return xpMappingRepository.findById(id)
                .map(XpMappingMapper::toDomain);
    }

    @Override
    public void save(XpMappingEntity xpMappingEntity) {
        Optional.of(xpMappingRepository.save(xpMappingEntity))
                .map(XpMappingMapper::toDomain);
    }

    @Override
    public long count() {
        return xpMappingRepository.count();
    }
}
