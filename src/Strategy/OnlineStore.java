package Strategy;

public class OnlineStore {

    private PaymentStrategy paymentStrategy;

    public OnlineStore(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) { // добавили сеттер
        this.paymentStrategy = paymentStrategy;
    }

    public void methodPayment() {
        paymentStrategy.pay();
    }
}
