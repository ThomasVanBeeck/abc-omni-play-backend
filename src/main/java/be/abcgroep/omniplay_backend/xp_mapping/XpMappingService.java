package be.abcgroep.omniplay_backend.xp_mapping;

import be.abcgroep.omniplay_backend.user.AppRole;
import be.abcgroep.omniplay_backend.user.User;
import be.abcgroep.omniplay_backend.user.UserPort;
import be.abcgroep.omniplay_backend.xp_mapping.DTO.XpMappingPatchDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@Service
public class XpMappingService {
    private final XpMappingPort xpMappingPort;
    private final UserPort userPort;

    @Autowired
    public XpMappingService(XpMappingPort xpMappingPort, UserPort userPort) {
        this.xpMappingPort = xpMappingPort;
        this.userPort = userPort;
    }

    public List<XpMapping> findAll() {
        return xpMappingPort.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public void updateAll(List<XpMappingPatchDTO> mappings, String objectId) {
        User user = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (user.getAppRole() != AppRole.SUPERADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden. Wrong user.");
        }

        for (XpMappingPatchDTO dto : mappings) {
            XpMapping xpMapping = xpMappingPort.findById(dto.getId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "XpMapping not found"));
            xpMapping.setXpToEarn(dto.getXpToEarn());
            xpMappingPort.save(XpMappingMapper.toEntity(xpMapping));
        }
    }
}