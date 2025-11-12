interface PaymentMethod {
    fun pay(price: Long)
    fun getBalance(): Long
}

class CreditCard(
    private val limit: Long,
    private var usage: Long,
    private val discountPolicy: DiscountPolicy
) : PaymentMethod {

    private val available
        get() = limit - usage

    override fun pay(price: Long) {
        if (price < 0)
            error("잘못된 가격 [${price}원]")

        val finalPrice = discountPolicy.apply(price)
        if (finalPrice > available)
            error("이용한도 초과")

        usage += finalPrice
        println("신용카드 결제 성공 [${finalPrice}원]")
    }

    override fun getBalance(): Long {
        return available
    }
}

class Cash(
    private var balance: Long,
    private val discountPolicy: DiscountPolicy
) : PaymentMethod {

    override fun pay(price: Long) {
        if (price < 0)
            error("잘못된 가격 [${price}원]")

        val finalPrice = discountPolicy.apply(price)
        if (finalPrice > balance)
            error("현금 부족")

        balance -= finalPrice
        println("현금 결제 성공[${finalPrice}원]")
    }

    override fun getBalance(): Long {
        return balance
    }
}

class Point(
    private var balance: Long,
    private val discountPolicy: DiscountPolicy
) : PaymentMethod {

    override fun pay(price: Long) {
        if (price < 0)
            error("잘못된 가격 [${price}원]")

        val finalPrice = discountPolicy.apply(price)
        if (finalPrice > balance)
            error("포인트 부족")

        balance -= finalPrice
        println("포인트 사용 [${finalPrice}포인트]")
    }

    override fun getBalance(): Long {
        return balance
    }
}