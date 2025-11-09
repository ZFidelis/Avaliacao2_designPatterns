package Questao1;

public class CalculadoraRisco {
    private IRiscoStrategy estrategia;

    public void setEstrategia(IRiscoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void executar(ContextoFinanceiro contexto) {
        estrategia.calcularRisco(contexto);
    }
}
