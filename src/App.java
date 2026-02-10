import java.util.List;
import methods.BoletoPayment;
import methods.CreditCardPayment;
import methods.PayPalPayment;
import methods.PixPayment;
import models.OrderProcessor;
import repository.OrderRepository;
import services.EmailService;
import services.OrderServiceCalculator;

/**
 * ANTES (Código Problemático):
 * class OrderService {
 *     processOrder(...) {
 *         // Cálculo inline
 *         // IF/ELSE gigante para pagamentos
 *         // Persistência acoplada
 *         // Email acoplado
 *     }
 * }
 * 
 * DEPOIS (Código SOLID):
 * - Separação de responsabilidades (SRP)
 * - Injeção de dependências (DIP)
 * - Polimorfismo ao invés de IF/ELSE (OCP)
 * - Fácil de testar, manter e estender
 */
public class App {
    public static void main(String[] args) {
     
        // Criação das dependências (em um app real, usaria Spring/CDI)
        CreditCardPayment creditCardPayment = new CreditCardPayment();
        PayPalPayment payPalPayment = new PayPalPayment();
        PixPayment pixPayment = new PixPayment();
        BoletoPayment boletoPayment = new BoletoPayment();
        OrderServiceCalculator orderServiceCalculator = new OrderServiceCalculator();
        OrderRepository orderRepository = new OrderRepository();
        EmailService emailService = new EmailService();

        // Injeção de dependências: escolhe o método de pagamento em tempo de execução
        OrderProcessor orderProcessor = new OrderProcessor(creditCardPayment, orderServiceCalculator, orderRepository, emailService);

        // Processa pedido de forma limpa e desacoplada
        orderProcessor.processOrder(List.of("Item1", "Item2"), "creditCard");
    }
    
}