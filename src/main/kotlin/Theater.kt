import java.time.LocalDateTime

abstract class Theater() : OnDateTimeReachedListener {

    abstract val name: String
    abstract val operatingPeriod: TimePeriod
    abstract val schedule: Map<LocalDateTime, Movie>
    abstract val projectable: Projectable
    abstract val seats: List<Seat>

    override fun onDateTimeReached(time: LocalDateTime) {
        schedule[time]?.let { movie ->
            play(movie)
        }
    }

    private fun play(movie: Movie) {
        projectable.project(movie)
    }
}

class GeneralTheater(
    override val name: String,
    override val operatingPeriod: TimePeriod,
    override val schedule: Map<LocalDateTime, Movie>,
    override val projectable: Projectable,
) : Theater() {

    override val seats: List<Seat> = listOf()
}