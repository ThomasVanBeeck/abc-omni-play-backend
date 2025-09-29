package be.abcgroep.omniplay_backend.score;

import be.abcgroep.omniplay_backend.score.DTO.ScoreDTO;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(ScoreController.class)
class ScoreControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ScoreService scoreService;

    @Test
    void testGetByUserIdAndActivityId_found() throws Exception {
        Long userId = 111L;
        Long activityId = 222L;

        ScoreDTO mockDTO = new ScoreDTO();
        mockDTO.setId(123L);
        mockDTO.setResult("Result");

        Score mockScore = Mockito.mock(Score.class);

        Mockito.when(scoreService.findByUserIdAndActivityId(userId, activityId))
                .thenReturn(Optional.of(mockScore));

        try (MockedStatic<ScoreMapper> mockedMapper = Mockito.mockStatic(ScoreMapper.class)) {
            mockedMapper.when(() -> ScoreMapper.toDTO(mockScore))
                    .thenReturn(mockDTO);

            mockMvc.perform(get("/v1/api/score/{userId}/{activityId}", userId, activityId))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(123))
                    .andExpect(jsonPath("$.result").value("Result"));
        }
    }

    @Test
    void testGetByUserIdAndActivityId_notFound() throws Exception {
        Long userId = 1L;
        Long activityId = 999L;

        Mockito.when(scoreService.findByUserIdAndActivityId(userId, activityId))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/v1/api/score/{userId}/{activityId}", userId, activityId))
                .andExpect(status().isNotFound());
    }
}
