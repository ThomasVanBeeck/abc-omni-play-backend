package be.abcgroep.omniplay_backend.user;
import be.abcgroep.omniplay_backend.user.DTO.UserDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Mock
    private Jwt jwt;

    @Autowired
    UserController userController;

    @Test
    void testGetByObjectId_userExists() {

        String objectId = "1234";
        String fullName = "John Doe";

        User existingUser = new User();
        existingUser.setObjectId(objectId);
        existingUser.setFirstName("John");
        existingUser.setLastName("Doe");

        when(jwt.getClaim("oid")).thenReturn(objectId);
        when(jwt.getClaim("name")).thenReturn(fullName);
        when(userService.findByObjectId(objectId)).thenReturn(Optional.of(existingUser));

        ResponseEntity<UserDTO> response = userController.getByObjectId(jwt);

        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertEquals("John", response.getBody().getFirstName());
        Assertions.assertEquals("Doe", response.getBody().getLastName());
    }

    @Test
    void testGetByObjectId_userIsNew() {

        String objectId = "5678";
        String fullName = "Alice Smith";

        User newUser = new User();
        newUser.setObjectId(objectId);
        newUser.setFirstName("Alice");
        newUser.setLastName("Smith");

        when(jwt.getClaim("oid")).thenReturn(objectId);
        when(jwt.getClaim("name")).thenReturn(fullName);
        when(userService.findByObjectId(objectId)).thenReturn(Optional.empty());
        when(userService.save(Mockito.any(User.class))).thenReturn(newUser);

        ResponseEntity<UserDTO> response = userController.getByObjectId(jwt);

        Assertions.assertEquals(HttpStatus.OK, response.getStatusCode());
        Assertions.assertEquals("Alice", response.getBody().getFirstName());
        Assertions.assertEquals("Smith", response.getBody().getLastName());
    }

    @Test
    void testGetUserById() throws Exception {
        Long userId = 66L;
        User expectedUser = new User(
                userId,
                "ObjectId",
                "First Name",
                "Last Name",
                AppRole.SUPERADMIN,
                999L
        );

        when(userService.findById(userId)).thenReturn(Optional.of(expectedUser));
        mockMvc.perform(get("/v1/api/user/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(expectedUser.getId()))
                .andExpect(jsonPath("$.firstName").value(expectedUser.getFirstName()))
                .andExpect(jsonPath("$.lastName").value(expectedUser.getLastName()))
                .andExpect(jsonPath("$.experiencePoints").value(expectedUser.getExperiencePoints()));
    }

    @Test
    void testGetUserByIdNotFound() throws Exception {
        Long userId = 987654L;

        when(userService.findById(userId)).thenReturn(Optional.empty());
        mockMvc.perform(get("/v1/api/user/{id}", userId))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetAllUsers() throws Exception {
    User user1 = new User(
            1L,
            "1234-abcd",
            "John",
            "Doe",
            AppRole.USER,
            10L
    );

    User user2 = new User(
            2L,
            "5678-efgh",
            "Jane",
            "Jackson",
            AppRole.SUPERADMIN,
            20L
    );

        List<User> userList = Arrays.asList(user1, user2);
        Pageable pageable = PageRequest.of(0, 2);
        Page<User> userPage = new PageImpl<>(userList, pageable, 1);

        when(userService.findAll(pageable)).thenReturn(userPage);

        mockMvc.perform(get("/v1/api/user/all")
                .param("page", "0")
                .param("size", "2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].id").value(user1.getId()))
            .andExpect(jsonPath("$.content[0].firstName").value(user1.getFirstName()))
            .andExpect(jsonPath("$.content[0].lastName").value(user1.getLastName()))
            .andExpect(jsonPath("$.content[0].experiencePoints").value(user1.getExperiencePoints()))
            .andExpect(jsonPath("$.content[1].id").value(user2.getId()))
            .andExpect(jsonPath("$.content[1].firstName").value(user2.getFirstName()))
            .andExpect(jsonPath("$.content[1].lastName").value(user2.getLastName()))
            .andExpect(jsonPath("$.content[1].experiencePoints").value(user2.getExperiencePoints()))
            .andExpect(jsonPath("$.content.length()").value(2))
            .andExpect(jsonPath("$.totalElements").value(2));
    }
}