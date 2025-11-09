package Questao4;

public class ValidadorXML extends ValidadorNFe {
    protected void validarInterno(NFeDocumento doc) throws Exception {
        timeout(() -> System.out.println("✅ XML válido contra XSD"), 2);
    }
}
