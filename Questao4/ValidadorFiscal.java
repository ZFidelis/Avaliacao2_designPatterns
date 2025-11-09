package Questao4;

public class ValidadorFiscal extends ValidadorNFe {
    protected void validarInterno(NFeDocumento doc) throws Exception {
        timeout(() -> System.out.println("✅ Regras fiscais OK"), 2);
    }
}
