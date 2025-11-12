import kotlin.time.Duration

data class Movie(
    val id: Int,
    override val name: String,
    override val playTime: Duration,
    override val bytes: List<Byte>
) : Video()