package Questao4;

public class ValidadorSEFAZ extends ValidadorNFe {
    protected void validarInterno(NFeDocumento doc) throws Exception {
        timeout(() -> System.out.println("✅ Consulta SEFAZ bem-sucedida"), 2);
    }
}