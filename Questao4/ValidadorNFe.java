package Questao4;

import java.util.concurrent.*;

public abstract class ValidadorNFe {
    private ValidadorNFe proximo;
    private static int falhas = 0;

    public ValidadorNFe vincular(ValidadorNFe proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(NFeDocumento doc) {
        if (falhas >= 3) {
            System.out.println("⚠️ Circuit Breaker: Interrompendo validações.");
            return;
        }

        try {
            validarInterno(doc);
        } catch (Exception e) {
            falhas++;
            System.out.println("Falha no validador: " + getClass().getSimpleName());
        }

        if (doc.valido && proximo != null) proximo.validar(doc);
        else if (!doc.valido && this instanceof ValidadorBancoDados) rollback(doc);
    }

    protected abstract void validarInterno(NFeDocumento doc) throws Exception;

    protected void rollback(NFeDocumento doc) {
        System.out.println("🔄 Rollback no banco de dados.");
    }

    protected void timeout(Runnable tarefa, int segundos) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<?> futuro = executor.submit(tarefa);
        try {
            futuro.get(segundos, TimeUnit.SECONDS);
        } finally {
            executor.shutdown();
        }
    }
}