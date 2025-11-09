package Questao1;

public class StressTesting implements IRiscoStrategy {
    public void calcularRisco(ContextoFinanceiro contexto) {
        System.out.println("Executando Stress Testing com capital: " + contexto.capital);
    }
}

