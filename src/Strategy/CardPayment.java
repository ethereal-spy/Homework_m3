package Strategy;

public class CardPayment implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("Оплата картой");
    }
}

//class CashPayment implements PaymentStrategy{
//    @Override
//    public void pay() {
//        System.out.println("Оплата наличными");
//    }
//}
