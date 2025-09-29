package be.abcgroep.omniplay_backend.xp_mapping;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(XpMappingController.class)
class XpMappingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private XpMappingService xpMappingService;

    @Test
    void testGetAllXpMappings() throws Exception {
        XpMapping xpMapping1 = new XpMapping(
                1L,
                "Result 1",
                (short)10,
                true
        );

        XpMapping xpMapping2 = new XpMapping(
                2L,
                "Result 2",
                (short) 25,
                false
        );

        List<XpMapping> xpMappingList = new ArrayList<>();
        xpMappingList.add(xpMapping1);
        xpMappingList.add(xpMapping2);

        when(xpMappingService.findAll()).thenReturn(xpMappingList);
        mockMvc.perform(get("/v1/api/xp-mappings/"))
                .andDo(print())
                .andExpect(jsonPath("$[0].id").value(xpMapping1.getId()))
                .andExpect(jsonPath("$[0].resultName").value(xpMapping1.getResultName()))
                .andExpect(jsonPath("$[0].xpToEarn").value((int)xpMapping1.getXpToEarn()))
                .andExpect(jsonPath("$[0].rankingItem").value(xpMapping1.isRankingItem()))
                .andExpect(jsonPath("$[1].id").value(xpMapping2.getId()))
                .andExpect(jsonPath("$[1].resultName").value(xpMapping2.getResultName()))
                .andExpect(jsonPath("$[1].xpToEarn").value((int)xpMapping2.getXpToEarn()))
                .andExpect(jsonPath("$[1].rankingItem").value(xpMapping2.isRankingItem()))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$").isArray())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testGetAllXpMappingsEmpty() throws Exception {
        when(xpMappingService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/v1/api/xp-mappings/"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(0));
    }
}