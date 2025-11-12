abstract class Seat {
    abstract val id: String
    abstract val price: Long
}

class SSeat(
    override val id: String,
    override val price: Long
) : Seat()

class ASeat(
    override val id: String,
    override val price: Long
) : Seat()

class BSeat(
    override val id: String,
    override val price: Long
) : Seat()