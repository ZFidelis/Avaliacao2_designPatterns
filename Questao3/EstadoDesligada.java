package Questao3;

public class EstadoDesligada implements EstadoUsina {
    public void handle(UsinaContexto ctx) {
        if (!ctx.modoManutencao) ctx.setEstado(new EstadoOperacaoNormal());
    }
    public String getNome() { return "DESLIGADA"; }
}
