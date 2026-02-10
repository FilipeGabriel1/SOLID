# 📚 Estudo de Princípios SOLID em Java

Projeto demonstrando a refatoração de código procedural para código orientado a objetos seguindo os princípios SOLID.

## 🎯 Objetivo

Transformar um código monolítico e acoplado em uma arquitetura limpa, testável e extensível aplicando os **5 princípios SOLID**.

---

## 📋 Código Original (Antes)

```java
import java.util.*;

class OrderService {
    public void processOrder(String customerEmail, List<String> items, String paymentType) {
        double total = 0;
        for (String item: items) {
            total += 10.0;
        }
        
        // Pagamento
        if (paymentType.equals("credit")) {
            System.out.println("Pagando com cartão de crédito: " + total);
        } else if (paymentType.equals("pix")) {
            System.out.println("Pagando com PIX: " + total);
        } else if (paymentType.equals("boleto")) {
            System.out.println("Pagando com boleto: " + total);
        }
        
        // Persistência fake
        System.out.println("Salvando pedido no banco");
        
        // Envio de email
        System.out.println("Enviando email para " + customerEmail);
    }
}
```

### ❌ Problemas do Código Original

1. **Violação do SRP**: Uma única classe faz múltiplas coisas (cálculo, pagamento, persistência, email)
2. **Violação do OCP**: Para adicionar novo método de pagamento, precisa modificar a classe
3. **Violação do DIP**: Depende de implementações concretas (if/else)
4. **Alto Acoplamento**: Dificulta testes unitários
5. **Baixa Coesão**: Mudanças em uma responsabilidade afetam outras

---

## ✅ Código Refatorado (Depois)

### Estrutura do Projeto

```
src/
├── App.java                          # Classe principal
├── interfac/
│   └── IPaymentMethod.java          # Interface para pagamentos
├── methods/
│   ├── BoletoPayment.java           # Implementação Boleto
│   ├── CreditCardPayment.java       # Implementação Cartão
│   ├── PixPayment.java              # Implementação PIX
│   └── PayPalPayment.java           # Implementação PayPal
├── models/
│   └── OrderProcessor.java          # Orquestrador do processo
├── repository/
│   └── OrderRepository.java         # Persistência de dados
└── services/
    ├── EmailService.java            # Envio de emails
    └── OrderServiceCalculator.java  # Cálculo de totais
```

---

## 🔧 Princípios SOLID Aplicados

### 1️⃣ **S** - Single Responsibility Principle (SRP)

**Antes**: Uma classe fazia tudo  
**Depois**: Cada classe tem uma única responsabilidade

- `OrderServiceCalculator` → Cálculo de totais
- `OrderRepository` → Persistência de dados
- `EmailService` → Envio de notificações
- `OrderProcessor` → Orquestração do processo

### 2️⃣ **O** - Open/Closed Principle (OCP)

**Antes**: Modificar classe para adicionar novo pagamento (if/else)  
**Depois**: Criar nova classe implementando `IPaymentMethod`

```java
// Adicionar PayPal foi só criar a classe, sem modificar OrderProcessor
public class PayPalPayment implements IPaymentMethod { ... }
```

### 3️⃣ **L** - Liskov Substitution Principle (LSP)

Todas as implementações de `IPaymentMethod` podem substituir a interface sem quebrar o código:

```java
IPaymentMethod payment = new CreditCardPayment(); // ✅
IPaymentMethod payment = new PixPayment();        // ✅
IPaymentMethod payment = new BoletoPayment();     // ✅
```

### 4️⃣ **I** - Interface Segregation Principle (ISP)

Interface `IPaymentMethod` contém apenas o método essencial:

```java
public interface IPaymentMethod {
    void pay(double amount);
}
```

### 5️⃣ **D** - Dependency Inversion Principle (DIP)

**Antes**: Dependia de implementações concretas (if/else)  
**Depois**: Depende de abstração (`IPaymentMethod`)

```java
public class OrderProcessor {
    private final IPaymentMethod payment; // Interface, não classe concreta
    
    public OrderProcessor(IPaymentMethod payment, ...) {
        this.payment = payment;
    }
}
```

---

## 🚀 Como Executar

### Pré-requisitos

- Java 8 ou superior
- VS Code com extensão Java

### Executar o Projeto

```bash
# Compilar
javac -d bin src/**/*.java

# Executar
java -cp bin App
```

### Saída Esperada

```
Pagando com cartão de crédito: 20.0
Salvando pedido no banco de dados
Enviando email para: creditCard
```

---

## 📖 Benefícios da Refatoração

| Aspecto | Antes | Depois |
|---------|-------|--------|
| **Testabilidade** | Difícil testar isoladamente | Fácil mockar dependências |
| **Manutenção** | Mudança em uma parte afeta outras | Mudanças isoladas |
| **Extensibilidade** | Modificar classe existente | Criar novas classes |
| **Coesão** | Baixa (múltiplas responsabilidades) | Alta (responsabilidade única) |
| **Acoplamento** | Alto (if/else hardcoded) | Baixo (injeção de dependências) |

---

## 🧪 Exemplo de Uso

```java
// Criar dependências
IPaymentMethod payment = new PixPayment();
OrderServiceCalculator calculator = new OrderServiceCalculator();
OrderRepository repository = new OrderRepository();
EmailService emailService = new EmailService();

// Injetar dependências
OrderProcessor processor = new OrderProcessor(
    payment, calculator, repository, emailService
);

// Processar pedido
processor.processOrder(
    List.of("Item1", "Item2", "Item3"), 
    "cliente@email.com"
);
```

---

## 🎓 Conceitos Demonstrados

- ✅ Injeção de Dependências (Constructor Injection)
- ✅ Polimorfismo
- ✅ Separação de Responsabilidades
- ✅ Inversão de Dependência
- ✅ Interface-Based Programming
- ✅ Código Testável e Extensível

---

## 📝 Próximos Passos

- [ ] Adicionar testes unitários (JUnit)
- [ ] Implementar Factory Pattern para criação de pagamentos
- [ ] Adicionar validações de negócio
- [ ] Integrar com framework de injeção de dependências (Spring)
- [ ] Adicionar tratamento de exceções

---

## 📚 Referências

- [SOLID Principles - Uncle Bob](https://blog.cleancoder.com/uncle-bob/2020/10/18/Solid-Relevance.html)
- [Clean Code - Robert C. Martin](https://www.amazon.com/Clean-Code-Handbook-Software-Craftsmanship/dp/0132350882)
- [Refactoring - Martin Fowler](https://refactoring.com/)

---

**Autor**: Filipe  
**Data**: Fevereiro 2026  
**Finalidade**: Estudo de Princípios SOLID
