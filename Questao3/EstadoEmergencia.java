package Questao3;

public class EstadoEmergencia implements EstadoUsina {
    public void handle(UsinaContexto ctx) {
        System.out.println("⚠️ EMERGÊNCIA ATIVADA! Sistema travado.");
    }
    public String getNome() { return "EMERGENCIA"; }
}
