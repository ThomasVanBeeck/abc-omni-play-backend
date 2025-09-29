package be.abcgroep.omniplay_backend.activity_type;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "activity_types")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivityTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false)
    private String name;

    @Column(name = "min_participants", nullable = false)
    private short minParticipants;

    @Column(name = "max_participants", nullable = false)
    private short maxParticipants;

    @Column(name="duration", nullable = false)
    private short duration;

    @Column(name = "has_ranking", nullable = false)
    private boolean hasRanking;

    @Column(name = "teams_per_activity", nullable = false)
    private short teamsPerActivity;

    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted = false;
}