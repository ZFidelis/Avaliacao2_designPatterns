package Questao3;

public class EstadoOperacaoNormal implements EstadoUsina {
    public void handle(UsinaContexto ctx) {
        if (ctx.temperatura > 300) ctx.setEstado(new EstadoAlertaAmarelo());
    }
    public String getNome() { return "OPERACAO_NORMAL"; }
}
