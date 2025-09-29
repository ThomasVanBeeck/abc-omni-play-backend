package be.abcgroep.omniplay_backend.xp_mapping;

import be.abcgroep.omniplay_backend.xp_mapping.DTO.XpMappingDTO;
import be.abcgroep.omniplay_backend.xp_mapping.DTO.XpMappingPatchDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/api/xp-mappings")
public class XpMappingController {
    private final XpMappingService xpMappingService;

    public XpMappingController(XpMappingService xpMappingService) {
        this.xpMappingService = xpMappingService;
    }

    @GetMapping("/")
    public ResponseEntity<List<XpMappingDTO>> findAll() {
        List<XpMapping> domainList = xpMappingService.findAll();
        List<XpMappingDTO> dtoList = XpMappingMapper.listToDTO(domainList);
        return ResponseEntity.ok(dtoList);
    }

    @PatchMapping("/")
    public ResponseEntity<Void> patchXpMappings(@AuthenticationPrincipal Jwt jwt, @RequestBody List<XpMappingPatchDTO> mappings) {
        String objectId = jwt.getClaim("oid");
        xpMappingService.updateAll(mappings, objectId);
        return ResponseEntity.noContent().build();
    }
}