package be.abcgroep.omniplay_backend.activity;
import be.abcgroep.omniplay_backend.activity_type.ActivityType;
import be.abcgroep.omniplay_backend.score.Score;
import be.abcgroep.omniplay_backend.score.ScoreService;
import be.abcgroep.omniplay_backend.user.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(ActivityController.class)
class ActivityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ActivityService activityService;

    @MockitoBean
    private ScoreService scoreService;

    @Test
    void testGetActivityById() throws Exception {
        Long activityId = 1L;
        User owner = new User();
        owner.setId(42L);

        User participant1 = new User();
        participant1.setId(30L);

        User participant2 = new User();
        participant2.setId(31L);

        ActivityType activityType = new ActivityType();

        Activity expectedActivity = new Activity(
                1L,
                owner,
                activityType,
                123L,
                "Name",
                "Category",
                "Description",
                LocalDate.of(2025,4,1),
                LocalDate.of(2025,3,25),
                LocalTime.of(14,0),
                LocalTime.of(17,0),
                ActivityStatus.OPEN,
                List.of(participant1, participant2)
        );

        when(activityService.findById(activityId)).thenReturn(Optional.of(expectedActivity));
        mockMvc.perform(get("/v1/api/activity/{id}", activityId))
                .andExpect(status().isOk())  // Verwacht een OK-status
                .andExpect(jsonPath("$.id").value(expectedActivity.getId()));
    }

    @Test
    void testGetActivityByIdNotFound() throws Exception {
        Long activityId = 9999L;

        when(activityService.findById(activityId)).thenReturn(Optional.empty());
        mockMvc.perform(get("/v1/api/activity/{id}", activityId))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetOpenFullForUser() throws Exception {
        Long userId = 1L;
        User owner = new User();
        owner.setId(42L);
        Activity activity1 = new Activity();
        activity1.setId(100L);
        activity1.setOwner(owner);
        Activity activity2 = new Activity();
        activity2.setId(101L);
        activity2.setOwner(owner);

        List<Activity> activityList = Arrays.asList(activity1, activity2);
        Pageable pageable = PageRequest.of(0, 2);
        Page<Activity> activityPage = new PageImpl<>(activityList, pageable, 1);

        when(activityService.findOpenFullActivitiesByUserId(userId, pageable)).thenReturn(activityPage);

        mockMvc.perform(get("/v1/api/activity/user-open-full/{userId}", userId)
                        .param("page", "0")
                        .param("size", "2"))
                .andExpect(status().isOk())  // Verwacht HTTP 200 OK
                .andExpect(jsonPath("$.content[0].id").value(activity1.getId()))
                .andExpect(jsonPath("$.content[1].id").value(activity2.getId()))
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.totalElements").value(2));
    }

    @Test
    void testGetClosedForUserAndScores() throws Exception {
        Long userId = 1L;
        User owner = new User();
        owner.setId(42L);
        Activity activity1 = new Activity();
        activity1.setId(100L);
        activity1.setOwner(owner);
        Activity activity2 = new Activity();
        activity2.setId(101L);
        activity2.setOwner(owner);

        List<Activity> activityList = Arrays.asList(activity1, activity2);
        Pageable pageable = PageRequest.of(0, 2);
        Page<Activity> activityPage = new PageImpl<>(activityList, pageable, 1);

        Score score1 = new Score();
        score1.setResult("Result1");
        Score score2 = new Score();
        score2.setResult("Result2");

        when(activityService.findClosedActivitiesByUserId(userId, pageable)).thenReturn(activityPage);
        when(scoreService.findByUserIdAndActivityId(userId, activity1.getId())).thenReturn(Optional.of(score1));
        when(scoreService.findByUserIdAndActivityId(userId, activity2.getId())).thenReturn(Optional.of(score2));

        mockMvc.perform(get("/v1/api/activity/user-closed-scores/{userId}", userId)
                        .param("page", "0")
                        .param("size", "2"))
                .andExpect(status().isOk())  // Verwacht HTTP 200 OK
                .andExpect(jsonPath("$.content[0].id").value(activity1.getId()))
                .andExpect(jsonPath("$.content[0].result").value(score1.getResult()))
                .andExpect(jsonPath("$.content[1].id").value(activity2.getId()))
                .andExpect(jsonPath("$.content[1].result").value(score2.getResult()))
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.totalElements").value(2));
    }

    @Test
    void testGetClosedForUserAndScoreIsMissing() throws Exception {
        Long userId = 1L;
        User owner = new User();
        owner.setId(42L);
        Activity activity1 = new Activity();
        activity1.setId(100L);
        activity1.setOwner(owner);
        Activity activity2 = new Activity();
        activity2.setId(101L);
        activity2.setOwner(owner);

        List<Activity> activityList = Arrays.asList(activity1, activity2);
        Pageable pageable = PageRequest.of(0, 2);
        Page<Activity> activityPage = new PageImpl<>(activityList, pageable, 1);

        Score score1 = new Score();
        score1.setResult(null);
        Score score2 = new Score();
        score2.setResult("Score2");

        when(activityService.findClosedActivitiesByUserId(userId, pageable)).thenReturn(activityPage);
        when(scoreService.findByUserIdAndActivityId(userId, activity1.getId())).thenReturn(Optional.empty());
        when(scoreService.findByUserIdAndActivityId(userId, activity2.getId())).thenReturn(Optional.of(score2));

        mockMvc.perform(get("/v1/api/activity/user-closed-scores/{userId}", userId)
                        .param("page", "0")
                        .param("size", "2"))
                .andExpect(status().isOk())  // Verwacht HTTP 200 OK
                .andExpect(jsonPath("$.content[0].id").value(activity2.getId()))
                .andExpect(jsonPath("$.content[0].result").value(score2.getResult()))
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.totalElements").value(1));
    }
}