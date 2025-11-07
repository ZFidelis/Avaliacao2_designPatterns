// Contexto: Sua empresa está integrando com um legado bancário que possui uma interface complexa para processamento de transações. 
// A interface legada SistemaBancarioLegado possui métodos com assinaturas incompatíveis e usa tipos de dados obsoletos. 
// Problema: 
// - Converter a interface atualizada ProcessadorTransacoes (com métodos autorizar(String cartao, double valor, String moeda)) para a interface legada 
// - O sistema legado usa: processarTransacao(HashMap<String, Object> parametros) 
// - Implemente de forma que o funcionamento seja bidirecional, ou seja, que também permita converter respostas do legado para o formato atualizado 
// - Adicione tratamento para campos obrigatórios do legado que não existem na interface moderna (ao menos um) 
// Restrições: 
// - O legado exige codificação específica para moedas (USD=1, EUR=2, BRL=3)
package Questao2;

public class Main {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorSistemaBancario(legado);

        boolean aprovado = processador.autorizar("5555-4444-3333-2222", 500.0, "BRL");
        System.out.println("\nTransação aprovada? " + aprovado);
    }
}
