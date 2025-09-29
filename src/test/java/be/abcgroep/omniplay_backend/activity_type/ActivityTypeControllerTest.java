package be.abcgroep.omniplay_backend.activity_type;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(ActivityTypeController.class)
class ActivityTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ActivityTypeService activityTypeService;

    @Test
    void testGetAllActivityTypes() throws Exception {
        ActivityType activityType1 = new ActivityType(
                1L,
                "Name",
                (short)1,
                (short)6,
                (short)15,
                false,
                (short) 2,
                false
                );

        ActivityType activityType2 = new ActivityType(
                2L,
                "Name",
                (short)10,
                (short)60,
                (short)150,
                true,
                (short) 0,
                true
        );

        List<ActivityType> activityTypeList = new ArrayList<>();
        activityTypeList.add(activityType1);
        activityTypeList.add(activityType2);

        when(activityTypeService.findAll(any(Sort.class))).thenReturn(activityTypeList);

        mockMvc.perform(get("/v1/api/activity-types/"))
                .andDo(print())
                .andExpect(status().isOk())

                .andExpect(jsonPath("$[0].id").value(activityType1.getId()))
                .andExpect(jsonPath("$[0].name").value(activityType1.getName()))
                .andExpect(jsonPath("$[0].minParticipants").value((int) activityType1.getMinParticipants()))
                .andExpect(jsonPath("$[0].maxParticipants").value((int) activityType1.getMaxParticipants()))
                .andExpect(jsonPath("$[0].duration").value((int) activityType1.getDuration()))
                .andExpect(jsonPath("$[0].hasRanking").value(activityType1.isHasRanking()))
                .andExpect(jsonPath("$[0].teamsPerActivity").value((int) activityType1.getTeamsPerActivity()))
                .andExpect(jsonPath("$[0].deleted").value(activityType1.isDeleted()))

                .andExpect(jsonPath("$[1].id").value(activityType2.getId()))
                .andExpect(jsonPath("$[1].name").value(activityType2.getName()))
                .andExpect(jsonPath("$[1].minParticipants").value((int) activityType2.getMinParticipants()))
                .andExpect(jsonPath("$[1].maxParticipants").value((int) activityType2.getMaxParticipants()))
                .andExpect(jsonPath("$[1].duration").value((int) activityType2.getDuration()))
                .andExpect(jsonPath("$[1].hasRanking").value(activityType2.isHasRanking()))
                .andExpect(jsonPath("$[1].teamsPerActivity").value((int) activityType2.getTeamsPerActivity()))
                .andExpect(jsonPath("$[1].deleted").value(activityType2.isDeleted()))

                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$").isArray())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testGetAllActivityTypesEmpty() throws Exception {
        when(activityTypeService.findAll(Sort.by(Sort.Direction.DESC, "name"))).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/v1/api/activity-types/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(0));
    }
}
