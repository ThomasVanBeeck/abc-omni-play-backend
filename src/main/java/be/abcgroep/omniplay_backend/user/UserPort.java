package be.abcgroep.omniplay_backend.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserPort {
    Optional<User> findByObjectId(String objectId);
    Optional<User> save(UserEntity userEntity);
    void saveAll(List<UserEntity> userEntityList);
    Optional<User> findById(Long userId);
    Page<User> findAll(Pageable pageable);
}