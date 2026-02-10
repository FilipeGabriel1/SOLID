package methods;
import interfac.IPaymentMethod;

public class CreditCardPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Pagando com cartão de crédito: " + amount);
    }
}

    