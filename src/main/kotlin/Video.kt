import kotlin.time.Duration

abstract class Video() {
    abstract val name: String
    abstract val playTime: Duration
    abstract val bytes: List<Byte>
}