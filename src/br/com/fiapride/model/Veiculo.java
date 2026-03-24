package br.com.fiapride.model;
 
public class Veiculo {
    
    
    private String proprietario;
    private String placa;
    private double nivelCombustivel;

    public String getProprietario() {
        return proprietario;
    }
 
    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }
 
    public String getPlaca() {
        return placa;
    }
 
    public void setPlaca(String placa) {
        this.placa = placa;
    }
 
    public double getNivelCombustivel() {
        return nivelCombustivel;
    }
 
    public void abastecer(double quantidade) {
        if (quantidade > 0) {
            this.nivelCombustivel += quantidade;
            System.out.println("Sucesso: Foram abastecidos " + quantidade + " litros.");
        } else {
            System.out.println("Erro: A quantidade de abastecimento deve ser maior que zero.");
        }
    }
 
    public void consumir(double quantidade) {
        if (quantidade > 0 && this.nivelCombustivel >= quantidade) {
            this.nivelCombustivel -= quantidade;
            System.out.println("Sucesso: O veículo consumiu " + quantidade + " litros.");
        } else if (quantidade <= 0) {
            System.out.println("Erro: A quantidade a consumir deve ser maior que zero.");
        } else {
            System.out.println("Erro: Combustível insuficiente para esta viagem!");
        }
    }
}
