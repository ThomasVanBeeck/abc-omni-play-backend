package be.abcgroep.omniplay_backend.user;

import be.abcgroep.omniplay_backend.config.SuperAdminConfig;
import be.abcgroep.omniplay_backend.user.DTO.AppRoleUpdateDTO;
import be.abcgroep.omniplay_backend.user.DTO.UserDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("v1/api/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public ResponseEntity<UserDTO> getByObjectId(@AuthenticationPrincipal Jwt jwt) {
        String objectId = jwt.getClaim("oid");
        String fullName = jwt.getClaim("name");
        String email = jwt.getClaim("preferred_username");

        String[] nameParts = fullName.split(" ", 2);

        String firstName = nameParts[0];
        String lastName = nameParts.length > 1 ? nameParts[1] : "";

        logger.info("user {} {} just called homepage.", firstName, lastName);

        Optional<User> existingUser = userService.findByObjectId(objectId);
        User user;

        if (existingUser.isPresent()) {
            logger.info("user already exists.");
            user = existingUser.get();
            if (user.getAppRole() == AppRole.SUPERADMIN && !SuperAdminConfig.isSuperAdmin(email)) {
                user.setAppRole(AppRole.USER);
                user = userService.save(user);
            }
            if (SuperAdminConfig.isSuperAdmin(email)) {
                user.setAppRole(AppRole.SUPERADMIN);
                user = userService.save(user);
            }
        } else {
            logger.info("This user is new.");
            user = new User();
            user.setObjectId(objectId);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            if (SuperAdminConfig.isSuperAdmin(email)) {
                user.setAppRole(AppRole.SUPERADMIN);
            }
            else {
                user.setAppRole(AppRole.USER);
            }
            user = userService.save(user);
        }

        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable Long id) {
        return userService.findById(id)
                .map(user -> ResponseEntity.ok(UserMapper.toDTO(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateUserRole(@PathVariable Long id,
                                            @RequestBody AppRoleUpdateDTO dto,
                                            @AuthenticationPrincipal Jwt jwt) throws AccessDeniedException {
        userService.updateUserRole(id, dto.getAppRole(), jwt);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/all")
    public ResponseEntity<Page<UserDTO>> getAll(
            Pageable pageable) {
        Page<User> domainPage = userService.findAll(pageable);
        List<UserDTO> dtoUsers = UserMapper.listToDTO(domainPage.getContent());
        Page<UserDTO> pageResult = new PageImpl<>(dtoUsers, pageable, domainPage.getTotalElements());
        return ResponseEntity.ok(pageResult);
    }
}