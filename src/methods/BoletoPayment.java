package methods;

import interfac.IPaymentMethod;

public class BoletoPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Pagando com boleto: " + amount);
    }

}
