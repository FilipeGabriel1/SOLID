package methods;

import interfac.IPaymentMethod;

/**
 * NOVA FUNCIONALIDADE - EXEMPLO DE EXTENSIBILIDADE:
 * 
 * Antes: Não existia PayPal, precisaria MODIFICAR classe OrderService (violaria OCP)
 * Depois: Basta criar nova classe implementando IPaymentMethod (OCP respeitado)
 */
public class PayPalPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Pagando com PayPal: " + amount);
    }

}
