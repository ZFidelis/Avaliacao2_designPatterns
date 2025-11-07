package Questao2;

import java.util.HashMap;
import java.util.Map;

public class SistemaBancarioLegado {
    public Map<String, Object> processarTransacao(Map<String, Object> parametros) {
        if (!parametros.containsKey("banco_origem")) {
            throw new IllegalArgumentException("Campo obrigatório 'banco_origem' ausente");
        }

        System.out.println("Sistema Bancário Legado");
        System.out.println("Cartão: " + parametros.get("cartao"));
        System.out.println("Valor: " + parametros.get("valor"));
        System.out.println("Moeda: " + parametros.get("moeda_codigo"));
        System.out.println("Banco Origem: " + parametros.get("banco_origem"));

        Map<String, Object> resposta = new HashMap<>();
        resposta.put("status", "aprovado");
        resposta.put("codigo", 200);
        return resposta;
    }
}
