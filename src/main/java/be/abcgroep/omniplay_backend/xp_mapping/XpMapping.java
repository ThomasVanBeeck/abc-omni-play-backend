package be.abcgroep.omniplay_backend.xp_mapping;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class XpMapping {
    private Long id;
    private String resultName;
    private short xpToEarn;
    private boolean rankingItem;
}