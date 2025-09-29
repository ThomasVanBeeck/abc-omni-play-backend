package be.abcgroep.omniplay_backend.user;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.Optional;

@Service
public class UserService {

    private final UserPort userPort;

    @Autowired
    public UserService(UserPort userPort) {
        this.userPort = userPort;
    }

    public User save(User user) {
        UserEntity userEntity = UserMapper.toEntity(user);
        user = userPort.save(userEntity).orElse(null);
        return user;
    }

    public Optional<User> findByObjectId(String objectId) {
        return userPort.findByObjectId(objectId);
    }

    public Optional<User> findById(Long id) {
        return userPort.findById(id);
    }

    public Page<User> findAll(Pageable pageable) {
        return userPort.findAll(pageable);
    }

    public void updateUserRole(Long id, AppRole appRole, Jwt jwt) throws AccessDeniedException {
        String objectId = jwt.getClaim("oid");
        User userMakingCall = userPort.findByObjectId(objectId)
                .orElseThrow(() -> new EntityNotFoundException("User making call not found"));
        if (userMakingCall.getAppRole() == AppRole.SUPERADMIN) {
        User user = userPort.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with ID " + id + " not found"));
        user.setAppRole(appRole);
        userPort.save(UserMapper.toEntity(user));
        } else {
            throw new AccessDeniedException("Only SUPERADMIN can change user roles.");
        }
    }
}