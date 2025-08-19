package com.om.demospringmodulith.supports;

import com.om.demospringmodulith.DemoSpringModulithApplication;
import com.om.demospringmodulith.legacy.infrastructure.adapters.in.LegacyController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.context.ApplicationContext;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ApplicationModuleTest(
        mode = ApplicationModuleTest.BootstrapMode.STANDALONE,
        classes = DemoSpringModulithApplication.class // <- important
)@AutoConfigureMockMvc
public class SupportsModuleWebIsolationIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    ApplicationContext context;

    @Test
    void repartition() throws Exception {

        assertThat(context.getBeansOfType(LegacyController.class)).isEmpty();

        mockMvc.perform(MockMvcRequestBuilders.get("/legacy"))
                .andExpect(status().isNotFound());

        mockMvc.perform(MockMvcRequestBuilders.get("/support"))
                .andExpect(status().isOk());
    }
}
