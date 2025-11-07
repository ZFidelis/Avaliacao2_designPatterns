package Questao2;

import java.util.HashMap;
import java.util.Map;

public class AdaptadorSistemaBancario implements ProcessadorTransacoes {
    private SistemaBancarioLegado sistemaLegado;

    public AdaptadorSistemaBancario(SistemaBancarioLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public boolean autorizar(String cartao, double valor, String moeda) {
        int codigoMoeda = converterMoeda(moeda);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("cartao", cartao);
        parametros.put("valor", valor);
        parametros.put("moeda_codigo", codigoMoeda);
        parametros.put("banco_origem", "BANK-123");

        Map<String, Object> resposta = sistemaLegado.processarTransacao(parametros);
        return converterResposta(resposta);
    }

    private int converterMoeda(String moeda) {
        return switch (moeda) {
            case "USD" -> 1;
            case "EUR" -> 2;
            case "BRL" -> 3;
            default -> throw new IllegalArgumentException("Moeda não suportada");
        };
    }

    private boolean converterResposta(Map<String, Object> resposta) {
        return resposta.get("status").equals("aprovado");
    }
}
