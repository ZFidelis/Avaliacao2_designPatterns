package Questao3;

public class EstadoAlertaVermelho implements EstadoUsina {
    public void handle(UsinaContexto ctx) {
        if (!ctx.sistemaResfriamentoAtivo)
            ctx.setEstado(new EstadoEmergencia());
    }
    public String getNome() { return "ALERTA_VERMELHO"; }
}
