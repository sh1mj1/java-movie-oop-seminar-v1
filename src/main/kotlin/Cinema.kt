import java.time.LocalDateTime

data class Cinema(
    val name: String,
    val operatingPeriod: TimePeriod,
    val movies: Set<Movie>,
    val theaters: List<Theater>,
) {

    fun sellTicket(customer: Customer, startDateTime: LocalDateTime, payStrategy: PayStrategy, vararg seats: Seat) {
        val totalPrice = seats.sumOf { seat -> seat.price }
        val cinemaDiscountPolicy = CinemaCompositeDiscountPolicy(
            listOf(
                MovieDayDiscountPolicy(startDateTime),
                TimeDiscountPolicy(startDateTime.toLocalTime())
            )
        )
        val cinemaDiscountedPrice = cinemaDiscountPolicy.apply(totalPrice)

        payStrategy.pay(cinemaDiscountedPrice)
    }
}