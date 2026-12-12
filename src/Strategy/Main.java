package Strategy;

public class Main {
    public static void main(String[] args) {

        PaymentStrategy card = new CardPayment();
        PaymentStrategy cash = new CashPayment();

        OnlineStore onlineStore = new OnlineStore(card);

        onlineStore.methodPayment();
        onlineStore.setPaymentStrategy(cash);
        onlineStore.methodPayment();
    }
}

