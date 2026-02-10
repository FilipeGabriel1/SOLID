package models;

import interfac.IPaymentMethod;
import java.util.List;
import repository.OrderRepository;
import services.EmailService;
import services.OrderServiceCalculator;

/**
 * REFATORAÇÃO DO CÓDIGO ORIGINAL (OrderService):
 * 
 * 1. SINGLE RESPONSIBILITY PRINCIPLE (SRP):
 *    - Antes: Uma classe fazia TUDO (cálculo, pagamento, persistência, email)
 *    - Depois: Cada classe tem UMA responsabilidade específica
 * 
 * 2. DEPENDENCY INVERSION PRINCIPLE (DIP):
 *    - Antes: Dependia de implementações concretas (if/else para tipos de pagamento)
 *    - Depois: Depende de abstrações (interface IPaymentMethod)
 * 
 * 3. OPEN/CLOSED PRINCIPLE (OCP):
 *    - Antes: Para adicionar novo pagamento, modificava a classe (if/else)
 *    - Depois: Extensível via novas implementações sem modificar esta classe
 * 
 * 4. DEPENDENCY INJECTION:
 *    - Antes: Criava dependências internamente
 *    - Depois: Recebe dependências via construtor (facilita testes e manutenção)
 */
public class OrderProcessor {

    // Inversão de dependência: depende de interface, não de classes concretas
    private final IPaymentMethod payment;
    
    // Separação de responsabilidades: cada serviço tem sua função específica
    private final OrderServiceCalculator calculator;
    private final OrderRepository repository;
    private final EmailService emailService;

    // Injeção de dependências: recebe tudo pelo construtor (testável e flexível)
    public OrderProcessor(IPaymentMethod payment, OrderServiceCalculator calculator, OrderRepository repository, EmailService emailService) {
        this.payment = payment;
        this.calculator = calculator;
        this.repository = repository;
        this.emailService = emailService;
    }

    // Orquestra o processo delegando para serviços especializados
    public void processOrder(List<String> items, String email) {
        double total = calculator.calculate(items);  // Cálculo delegado
        payment.pay(total);                           // Pagamento via polimorfismo
        repository.saveOrder();                       // Persistência separada
        emailService.sendEmail(email);                // Notificação separada
    }

}
