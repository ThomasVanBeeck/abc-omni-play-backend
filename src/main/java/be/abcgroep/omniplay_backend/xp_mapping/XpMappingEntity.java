package be.abcgroep.omniplay_backend.xp_mapping;

import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "xp_mappings")
@NoArgsConstructor
@AllArgsConstructor
public class XpMappingEntity {

    public XpMappingEntity(String resultName, short xpToEarn, boolean rankingItem) {
        this.resultName = resultName;
        this.xpToEarn = xpToEarn;
        this.rankingItem = rankingItem;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "result_name", nullable = false)
    private String resultName;

    @Column(name = "xp_to_earn", nullable = false)
    private short xpToEarn;

    @Column(name = "ranking_item", nullable = false)
    private boolean rankingItem;
}
