package be.abcgroep.omniplay_backend.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "object_id", unique = true, nullable = false)
    private String objectId;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "app_role", nullable = false)
    @Enumerated(EnumType.STRING)
    private AppRole appRole = AppRole.USER;

    @Column(name = "experience_points", nullable = false)
    private long experiencePoints = 0;
}