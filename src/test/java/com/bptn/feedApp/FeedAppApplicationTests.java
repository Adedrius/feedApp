
package com.bptn.feedApp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.h2.tools.Server;

@SpringBootTest
@ActiveProfiles("test")
class FeedAppApplicationTests {

    @DisplayName("Demo Test")
    @Test
    void contextLoads() {
    }

    @MockitoBean
    Server server;

}
