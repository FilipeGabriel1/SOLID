package methods;
import interfac.IPaymentMethod;

/**
 * POLIMORFISMO substituindo IF/ELSE:
 * 
 * Antes: else if (paymentType.equals("pix")) { System.out.println(...) }
 * Depois: Implementação isolada e extensível
 */
public class PixPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Pagando com PIX: " + amount);
    }

}
