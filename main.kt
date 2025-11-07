data class PaymentDataType(
	val cardNumber: String,
    val amount: Double
)

interface IPayment {
    fun paymentProcess(paymentData: PaymentDataType)
}


class GooglePay: IPayment {
    override fun paymentProcess(paymentData: PaymentDataType) {
        println("Proceso de pago: Google")
        println(paymentData)
    }
}


class PayPal: IPayment { 
	override fun paymentProcess(paymentData: PaymentDataType) {
        println("Proceso de pago: Paypal")
        println(paymentData)
    }
}

class StripeThirdPartyLibrary {
	fun processPayment(cardNumber: String, amount: Float) {
        println("Proceso en ejecución")
        println("$cardNumber, $amount")
    }      
}


class StripeThirdPartyLibraryAdapter(
	val stripePaymentService: StripeThirdPartyLibrary
): IPayment{
    override fun paymentProcess(paymentData: PaymentDataType) {
  		println("Proceso de pago: Stripe")
        println(paymentData)
        stripePaymentService.processPayment(paymentData.cardNumber, paymentData.amount.toFloat())
    } 
}

fun main() {
    val paymentData: PaymentDataType = PaymentDataType(cardNumber = "1234-1234-1234-1234", amount = 1000.0)
    
    var paymentGateway: IPayment = GooglePay()    
    paymentGateway.paymentProcess(paymentData)
    
    paymentGateway = PayPal()
    paymentGateway.paymentProcess(paymentData)
    
    //Esto daria error porque el codigo de terceros para la pasarela de pago de Stripe no implementa nuestra interfaz
    //El nombre de la funcion es distinta e incluso sus parametros no siguen las reglas puestas en nuestro codigo del negocio
    //paymentGateway = StripeThirdPartyLibrary()
    
    //Lo que hacemos es usar el adaptador para cumplir las reglas de nuestro negocio y no modificar el código existente
    paymentGateway = StripeThirdPartyLibraryAdapter(StripeThirdPartyLibrary())
    paymentGateway.paymentProcess(paymentData)
}