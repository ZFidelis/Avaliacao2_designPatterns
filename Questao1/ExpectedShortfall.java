package Questao1;

public class ExpectedShortfall implements IRiscoStrategy {
    public void calcularRisco(ContextoFinanceiro contexto) {
        System.out.println("Calculando Expected Shortfall com taxa de juros: " + contexto.taxaJuros);
    }
}
