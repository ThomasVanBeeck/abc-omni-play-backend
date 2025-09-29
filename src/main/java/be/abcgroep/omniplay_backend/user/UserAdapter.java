package be.abcgroep.omniplay_backend.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;


@Component
public class UserAdapter implements UserPort {
    private final UserRepository userRepository;

    public UserAdapter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<User> findByObjectId(String objectId) {
        return userRepository.findByObjectId(objectId)
                .map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> save(UserEntity userEntity) {
        return Optional.of(userRepository.save(userEntity))
                .map(UserMapper::toDomain);
    }

    @Override
    public void saveAll(List<UserEntity> userEntityList) {
        userRepository.saveAll(userEntityList);
    }

    @Override
    public Optional<User> findById(Long userId) {
        return userRepository.findById(userId)
                .map(UserMapper::toDomain);
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        Page<UserEntity> entityPage = userRepository.findAll(pageable);
        List<User> domainUsers = UserMapper.listToDomain(entityPage.getContent());
        return new PageImpl<>(domainUsers, pageable, entityPage.getTotalElements());
    }
}