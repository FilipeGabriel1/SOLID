package repository;

/**
 * SRP - RESPONSABILIDADE ÚNICA:
 * 
 * Antes: Persistência acoplada no método processOrder
 * Depois: Classe dedicada APENAS à persistência de dados
 * 
 * Facilita: Trocar banco de dados, adicionar transações, etc sem afetar lógica de negócio
 */
public class OrderRepository {

    public void saveOrder(){
        System.out.println("Salvando pedido no banco de dados");
    }

}
