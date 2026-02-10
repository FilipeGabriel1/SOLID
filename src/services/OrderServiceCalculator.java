package services;

import java.util.List;

/**
 * SRP - RESPONSABILIDADE ÚNICA:
 * 
 * Antes: Cálculo misturado com pagamento, email e persistência
 * Depois: Classe dedicada APENAS ao cálculo de totais
 * 
 * Facilita: Testes unitários, reutilização e manutenção
 */
public class OrderServiceCalculator {

    public double calculate(List<String> items){
        return items.size() * 10.0;
    }

}
