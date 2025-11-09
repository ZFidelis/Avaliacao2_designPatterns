package Questao1;

public class ValueAtRisk implements IRiscoStrategy {
    public void calcularRisco(ContextoFinanceiro contexto) {
        System.out.println("Calculando Value at Risk com volatilidade: " + contexto.volatilidade);
    }
}
