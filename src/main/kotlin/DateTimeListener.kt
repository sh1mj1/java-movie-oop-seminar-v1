import java.time.LocalDateTime

interface OnDateTimeReachedListener {
    fun onDateTimeReached(time: LocalDateTime)
}

interface DateTimeMonitor {
    fun registerOnDateTimeReachedListener(listener: OnDateTimeReachedListener)
    fun unregisterOnDateTimeReachedListener(listener: OnDateTimeReachedListener)
    fun notifyDateTimeChanged()
}

class DateTimeStation(
    private var dateTime: LocalDateTime
) : DateTimeMonitor {

    private val listeners = mutableListOf<OnDateTimeReachedListener>()

    fun setCurrentDateTime(time: LocalDateTime) {
        this.dateTime = time

        notifyDateTimeChanged()
    }

    override fun registerOnDateTimeReachedListener(listener: OnDateTimeReachedListener) {
        listeners.add(listener)
    }

    override fun unregisterOnDateTimeReachedListener(listener: OnDateTimeReachedListener) {
        listeners.remove(listener)
    }

    override fun notifyDateTimeChanged() {
        listeners.forEach {
            it.onDateTimeReached(dateTime)
        }
    }
}