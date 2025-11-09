package Questao3;

public class UsinaContexto {
    private EstadoUsina estadoAtual;
    double temperatura;
    boolean sistemaResfriamentoAtivo = true;
    boolean modoManutencao = false;

    public void setEstado(EstadoUsina novoEstado) {
        System.out.println("Transição para: " + novoEstado.getNome());
        this.estadoAtual = novoEstado;
    }

    public void setModoManutencao(boolean ativo) {
        this.modoManutencao = ativo;
    }

    public void atualizar() {
        estadoAtual.handle(this);
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public void setResfriamentoAtivo(boolean ativo) {
        this.sistemaResfriamentoAtivo = ativo;
    }
}
