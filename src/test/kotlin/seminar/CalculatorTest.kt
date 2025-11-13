package seminar

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat

class CalculatorTest {

    @Test
    fun `1과 2를 더하면 3이 반환된다`() {
        assertThat(add(1, 2)).isEqualTo(3)
    }
}
