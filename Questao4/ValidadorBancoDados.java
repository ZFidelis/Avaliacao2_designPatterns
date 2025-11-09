package Questao4;

public class ValidadorBancoDados extends ValidadorNFe {
    protected void validarInterno(NFeDocumento doc) throws Exception {
        timeout(() -> System.out.println("✅ NF-e inserida sem duplicidade"), 2);
    }
}