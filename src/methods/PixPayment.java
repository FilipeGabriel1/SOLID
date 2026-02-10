package methods;
import interfac.IPaymentMethod;

public class PixPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Pagando com PIX: " + amount);
    }

}
