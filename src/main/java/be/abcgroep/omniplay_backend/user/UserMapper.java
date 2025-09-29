package be.abcgroep.omniplay_backend.user;
import be.abcgroep.omniplay_backend.user.DTO.UserDTO;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class UserMapper {
    private UserMapper() {}

    public static User toDomain(UserEntity entity) {
        if (entity == null) return null;

        return new User(
                entity.getId(),
                entity.getObjectId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getAppRole(),
                entity.getExperiencePoints()
        );
    }

    public static List<User> listToDomain(List<UserEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(UserMapper::toDomain)
                .toList();
    }

    public static UserDTO toDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getAppRole(),
                user.getExperiencePoints()
        );
    }

    public static List<UserDTO> listToDTO(List<User> users) {
        if (users == null || users.isEmpty()) return Collections.emptyList();
        return users.stream()
                .filter(Objects::nonNull)
                .map(UserMapper::toDTO)
                .toList();
    }

    public static UserEntity toEntity(User user) {
        if (user == null) return null;

        return new UserEntity(
                user.getId(),
                user.getObjectId(),
                user.getFirstName(),
                user.getLastName(),
                user.getAppRole(),
                user.getExperiencePoints()
        );
    }

    public static List<UserEntity> listToEntity(List<User> users) {
        if (users == null || users.isEmpty()) return Collections.emptyList();
        return users.stream()
                .filter(Objects::nonNull)
                .map(UserMapper::toEntity)
                .toList();
    }
}
