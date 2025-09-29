package be.abcgroep.omniplay_backend.xp_mapping.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class XpMappingDTO {
    private Long id;
    private String resultName;
    private short xpToEarn;
    private boolean rankingItem;
}