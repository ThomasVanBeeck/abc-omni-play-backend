package be.abcgroep.omniplay_backend.user;

import be.abcgroep.omniplay_backend.user.DTO.UserDTO;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserMapperTest {

    @Test
    void testToDomain() {

        UserEntity userEntity = new UserEntity(
                1L,
                "ObjectId",
                "First name",
                "Last name",
                AppRole.USER,
                123L
        );

        User user = UserMapper.toDomain(userEntity);
        assertNotNull(user);
        assertEquals(1L, user.getId());
        assertEquals("ObjectId", user.getObjectId());
        assertEquals("First name", user.getFirstName());
        assertEquals("Last name", user.getLastName());
        assertEquals(AppRole.USER, user.getAppRole());
        assertEquals(123L, user.getExperiencePoints());
    }

    @Test
    void testToDTO() {

        User user = new User(
                1L,
                "ObjectId",
                "First name",
                "Last name",
                AppRole.USER,
                123L
        );

        UserDTO userDTO = UserMapper.toDTO(user);
        assertNotNull(userDTO);
        assertEquals(1L, userDTO.getId());
        assertEquals("First name", user.getFirstName());
        assertEquals("Last name", user.getLastName());
        assertEquals(AppRole.USER, user.getAppRole());
        assertEquals(123L, user.getExperiencePoints());
    }

    @Test
    void testToEntity() {

        User user = new User(
                1L,
                "ObjectId",
                "First name",
                "Last name",
                AppRole.USER,
                123L
        );

        UserEntity entity = UserMapper.toEntity(user);
        assertNotNull(entity);
        assertEquals(1L, entity.getId());
        assertEquals("ObjectId", entity.getObjectId());
        assertEquals("First name", entity.getFirstName());
        assertEquals("Last name", entity.getLastName());
        assertEquals(AppRole.USER, entity.getAppRole());
        assertEquals(123L, entity.getExperiencePoints());
    }

    @Test
    void testListToDomain() {
        UserEntity entity1 = new UserEntity();
        UserEntity entity2 = new UserEntity();
        UserEntity entity3 = null;
        List<User> users = UserMapper.listToDomain(Arrays.asList(entity1, entity2, entity3));
        assertEquals(2, users.size());
    }

    @Test
    void testListToEntity() {
        User user1 = new User();
        User user2 = new User();
        User user3 = null;
        List<UserEntity> entities = UserMapper.listToEntity(Arrays.asList(user1, user2, user3));
        assertEquals(2, entities.size());
    }

    @Test
    void testListToDTO() {
        User user1 = new User();
        User user2 = new User();
        User user3 = null;
        List<UserDTO> userDTOs = UserMapper.listToDTO(Arrays.asList(user1, user2, user3));
        assertEquals(2, userDTOs.size());
    }
}