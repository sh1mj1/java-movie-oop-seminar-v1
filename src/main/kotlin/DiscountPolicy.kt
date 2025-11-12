import java.time.LocalDateTime
import java.time.LocalTime

interface DiscountPolicy {
    fun apply(originalPrice: Long): Long
}

class CinemaCompositeDiscountPolicy(
    private val discountPoliciesByOrder: List<DiscountPolicy>
) : DiscountPolicy {

    override fun apply(originalPrice: Long): Long {
        return discountPoliciesByOrder.fold(originalPrice) { currentPrice, policy ->
            policy.apply(currentPrice)
        }
    }
}

class MovieDayDiscountPolicy(
    private val localDateTime: LocalDateTime
) : DiscountPolicy {

    private val movieDays = setOf(10, 20, 30)

    override fun apply(originalPrice: Long): Long {
        if (isMovieDay())
            return (originalPrice * (1 - DISCOUNT_RATE)).toLong()

        return originalPrice
    }

    private fun isMovieDay(): Boolean {
        return localDateTime.dayOfMonth in movieDays
    }

    companion object {
        private const val DISCOUNT_RATE = .1
    }
}

class TimeDiscountPolicy(
    private val localTime: LocalTime
) : DiscountPolicy {

    override fun apply(originalPrice: Long): Long {
        if (isDiscountTimeNow())
            return maxOf(0, originalPrice - DISCOUNT_VALUE)

        return originalPrice
    }

    private fun isDiscountTimeNow(): Boolean {
        return localTime.isBefore(LocalTime.of(11, 0))
                || localTime.isAfter(LocalTime.of(20, 0))
    }

    companion object {
        private const val DISCOUNT_VALUE = 2000
    }
}

class CreditCardDiscountPolicy() : DiscountPolicy {

    override fun apply(originalPrice: Long): Long {
        return (originalPrice * (1 - DISCOUNT_RATE)).toLong()
    }

    companion object {
        private const val DISCOUNT_RATE = .5
    }
}

class CashDiscountPolicy() : DiscountPolicy {

    override fun apply(originalPrice: Long): Long {
        return (originalPrice * (1 - DISCOUNT_RATE)).toLong()
    }

    companion object {
        private const val DISCOUNT_RATE = .2
    }
}

object NoDiscountPolicy : DiscountPolicy {

    override fun apply(originalPrice: Long): Long {
        return originalPrice
    }
}