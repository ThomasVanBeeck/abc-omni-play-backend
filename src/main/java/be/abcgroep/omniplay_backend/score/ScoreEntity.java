package be.abcgroep.omniplay_backend.score;


import be.abcgroep.omniplay_backend.activity.ActivityEntity;
import be.abcgroep.omniplay_backend.user.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity userEntity;

    @ManyToOne()
    @JoinColumn(name = "activity_id", nullable = false)
    private ActivityEntity activityEntity;

    @Column(name = "result", nullable = false)
    private String result;

    @Column(name = "xp_earned", nullable = false)
    private short xpEarned;

    @Column(name = "score_date", nullable = false)
    private LocalDate scoreDate;
}