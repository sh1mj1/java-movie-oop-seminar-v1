data class Customer(
    val name: String,
) {

    private val paymentMethods = mutableSetOf<PaymentMethod>()

    fun addPaymentMethod(paymentMethod: PaymentMethod) {
        paymentMethods.add(paymentMethod)
    }

    fun removePaymentMethod(paymentMethod: PaymentMethod) {
        paymentMethods.remove(paymentMethod)
    }

    fun getPaymentMethods() = paymentMethods
}