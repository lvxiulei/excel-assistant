package io.github.lvxiulei.excelassistant

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.env.Environment
import kotlin.test.assertEquals

@SpringBootTest
class ExcelAssistantApplicationTests {

    @Test
    fun `starts with the default configuration`(@Autowired environment: Environment) {
        assertEquals("excel-assistant", environment.getRequiredProperty("spring.application.name"))
    }
}
