package methods;
import interfac.IPaymentMethod;

/**
 * POLIMORFISMO substituindo IF/ELSE:
 * 
 * Antes: if (paymentType.equals("credit")) { System.out.println(...) }
 * Depois: Implementação isolada e extensível
 */
public class CreditCardPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Pagando com cartão de crédito: " + amount);
    }
}

    