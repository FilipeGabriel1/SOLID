package interfac;

/**
 * SUBSTITUIÇÃO DOS IF/ELSE POR POLIMORFISMO:
 * 
 * Antes: if (paymentType.equals("credit")) { ... } else if ...
 * Depois: Cada método de pagamento implementa esta interface
 * 
 * Benefícios:
 * - Open/Closed: Adiciona novos métodos SEM modificar código existente
 * - Polimorfismo: Comportamento definido em tempo de execução
 * - Manutenibilidade: Cada método isolado em sua própria classe
 */
public interface IPaymentMethod {

    void pay(double amount);

}
