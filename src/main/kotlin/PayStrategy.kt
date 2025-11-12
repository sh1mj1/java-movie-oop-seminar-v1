interface PayStrategy {
    fun pay(price: Long)
}

class UsePointPayStrategy(
    private val pointPaymentMethod: Point,
    private val realPaymentMethod: PaymentMethod
) : PayStrategy {

    override fun pay(price: Long) {
        val pointBalance = pointPaymentMethod.getBalance()
        val pointToUse = minOf(price, pointBalance)
        val remainPriceToPay = price - pointToUse
        if (remainPriceToPay > realPaymentMethod.getBalance())
            error("결제 잔액 부족")

        pointPaymentMethod.pay(pointToUse)
        realPaymentMethod.pay(remainPriceToPay)
    }
}

class NotUsePointPayStrategy(
    private val paymentMethod: PaymentMethod
) : PayStrategy {

    override fun pay(price: Long) {
        paymentMethod.pay(price)
    }
}