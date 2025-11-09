package Questao2;

public class Main {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorSistemaBancario(legado);

        boolean aprovado = processador.autorizar("5555-4444-3333-2222", 500.0, "BRL");
        System.out.println("\nTransação aprovada? " + aprovado);
    }
}
