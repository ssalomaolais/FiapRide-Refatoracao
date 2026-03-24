package br.com.fiapride.main;
 
import br.com.fiapride.model.Veiculo;
 
public class Principal {
 
    public static void main(String[] args) {
        
        Veiculo v1 = new Veiculo();
    
        v1.setProprietario("Carlos");
        v1.setPlaca("ABC-1234");
      
        System.out.println("--- Iniciando testes de abastecimento ---");
        
        v1.abastecer(50);
      
        v1.consumir(100);
        
        v1.consumir(20);
 
        System.out.println("\n--- Resumo do Veículo ---");
        System.out.println("Dono: " + v1.getProprietario() +
                           " | Placa: " + v1.getPlaca() +
                           " | Gasolina Restante: " + v1.getNivelCombustivel() + " litros");
    }
}
