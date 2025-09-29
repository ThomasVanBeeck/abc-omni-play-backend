package be.abcgroep.omniplay_backend.xp_mapping.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class XpMappingPatchDTO {
        private Long id;
        private short xpToEarn;
    }