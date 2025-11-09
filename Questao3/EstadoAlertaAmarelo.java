package Questao3;

public class EstadoAlertaAmarelo implements EstadoUsina {
    private long tempoInicio = System.currentTimeMillis();
    public void handle(UsinaContexto ctx) {
        if (ctx.temperatura > 400 && System.currentTimeMillis() - tempoInicio > 30000)
            ctx.setEstado(new EstadoAlertaVermelho());
    }
    public String getNome() { return "ALERTA_AMARELO"; }
}