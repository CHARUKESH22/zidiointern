package com.ZidioIntern;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import com.ZidioIntern.config.TestCloudinaryConfig;

@SpringBootTest
@Import(TestCloudinaryConfig.class)
class ZidioInternApplicationTests {

	@Test
	void contextLoads() {
	}

}
