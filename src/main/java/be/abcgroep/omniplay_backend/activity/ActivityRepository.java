package be.abcgroep.omniplay_backend.activity;

import be.abcgroep.omniplay_backend.user.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<ActivityEntity, Long> {

    List<ActivityEntity> findByActivityStatus(ActivityStatus activityStatus);
    List<ActivityEntity> findByActivityStatusIn(List<ActivityStatus> list);
    Page<ActivityEntity> findByActivityStatusAndOwnerEntity(ActivityStatus activityStatus, UserEntity ownerEntity, Pageable pageable);
    Page<ActivityEntity> findByActivityStatusInAndOwnerEntity(List<ActivityStatus> list, UserEntity ownerEntity, Pageable pageable);
    Page<ActivityEntity> findByParticipantEntitiesContainingAndActivityStatusIn(UserEntity user, List<ActivityStatus> list, Pageable pageable);
    Page<ActivityEntity> findByActivityStatusInAndActivityDateGreaterThanEqual(List<ActivityStatus> list, LocalDate date, Pageable pageable);
}