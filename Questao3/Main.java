package Questao3;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        UsinaContexto usina = new UsinaContexto();
        usina.setEstado(new EstadoDesligada());
        usina.atualizar();

        usina.setTemperatura(350);
        usina.atualizar();

        usina.setTemperatura(410);
        Thread.sleep(31000);
        usina.atualizar();

        usina.setResfriamentoAtivo(false);
        usina.atualizar();
    }
}
