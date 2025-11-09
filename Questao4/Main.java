package Questao4;

public class Main {
    public static void main(String[] args) {
        NFeDocumento nfe = new NFeDocumento("<xml>NFe</xml>");

        ValidadorNFe xml = new ValidadorXML();
        ValidadorNFe cert = xml.vincular(new ValidadorCertificado());
        ValidadorNFe fiscal = cert.vincular(new ValidadorFiscal());
        ValidadorNFe banco = fiscal.vincular(new ValidadorBancoDados());
        banco.vincular(new ValidadorSEFAZ());

        xml.validar(nfe);
    }
}
