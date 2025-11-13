package seminar

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class KotestCalculatorTest : StringSpec({
    "1과 2를 더하면 3이 반환된다" {
        add(1, 2) shouldBe 3
    }
})
