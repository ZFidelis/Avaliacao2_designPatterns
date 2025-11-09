package Questao4;

public class ValidadorCertificado extends ValidadorNFe {
    protected void validarInterno(NFeDocumento doc) throws Exception {
        timeout(() -> System.out.println("✅ Certificado digital válido"), 2);
    }
}