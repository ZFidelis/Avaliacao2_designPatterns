package Questao1;

public class Main {
    public static void main(String[] args) {
        ContextoFinanceiro contexto = new ContextoFinanceiro(1000000, 0.25, 0.05);
        CalculadoraRisco calculadora = new CalculadoraRisco();

        calculadora.setEstrategia(new ValueAtRisk());
        calculadora.executar(contexto);

        calculadora.setEstrategia(new ExpectedShortfall());
        calculadora.executar(contexto);

        calculadora.setEstrategia(new StressTesting());
        calculadora.executar(contexto);
    }
}