package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.activity_type.ActivityTypeEntity;
import be.abcgroep.omniplay_backend.user.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Getter
@Table(name = "activities")
@NoArgsConstructor
@AllArgsConstructor
public class ActivityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "owner_id", nullable = false)
    private UserEntity ownerEntity;

    @ManyToOne()
    @JoinColumn(name = "activity_type_id", nullable = false)
    private ActivityTypeEntity activityTypeEntity;

    // enable when competition objects are implemented
    //@ManyToOne
    //@JoinColumn(name="competition_id", nullable=true)
    //private Competition competition;

    // remove when competition objects are implemented
    @Column(name = "competition_id", nullable = true)
    private Long competitionId = null;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "description", columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(name = "activity_date", nullable = false)
    private LocalDate activityDate;

    @Column(name = "deadline_date", nullable = false)
    private LocalDate deadlineDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "activity_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ActivityStatus activityStatus = ActivityStatus.OPEN;

    @ManyToMany(cascade = {CascadeType.MERGE}, fetch=FetchType.EAGER)
    @JoinTable(name = "activity_participants",
            joinColumns = @JoinColumn(name = "activity_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "participant_id", referencedColumnName = "id")
    )
    private List<UserEntity> participantEntities = new ArrayList<>();
}