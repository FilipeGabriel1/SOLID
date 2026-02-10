import interfac.IPaymentMethod;
import java.util.*;
import methods.BoletoPayment;
import methods.CreditCardPayment;
import methods.PixPayment;

public class App {
    public static void main(String[] args) {
        OrderService service = new OrderService(buildPaymentProviders());
        List<String> items = Arrays.asList("item1", "item2", "item3");
        service.processOrder("cliente@exemplo.com", items, "pix");
    }

    private static Map<String, IPaymentMethod> buildPaymentProviders() {
        Map<String, IPaymentMethod> map = new HashMap<>();
        map.put("credit", new CreditCardPayment());
        map.put("pix", new PixPayment());
        map.put("boleto", new BoletoPayment());
        return map;
    }
}

class OrderService {

    private final Map<String, IPaymentMethod> paymentProviders;

    OrderService(Map<String, IPaymentMethod> paymentProviders) {
        this.paymentProviders = paymentProviders;
    }

    public void processOrder(String customerEmail, List<String> items, String paymentType) {
        double total = items.size() * 10.0;

        IPaymentMethod method = paymentProviders.get(paymentType);
        if (method == null) {
            System.out.println("Metodo de pagamento desconhecido: " + paymentType);
            return;
        }

        method.pay(total);

        System.out.println("Salvando pedido no banco");
        System.out.println("Enviando email para " + customerEmail);
    }
}