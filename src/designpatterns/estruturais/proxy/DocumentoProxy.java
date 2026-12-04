package designpatterns.estruturais.proxy;

public class DocumentoProxy implements Documento {

    private DocumentoReal documentoReal;
    private String senha = "1234";

    public DocumentoProxy(DocumentoReal documentoReal) {
        this.documentoReal = documentoReal;
    }

    public void abrirComSenha(String senhaDigitada) {
        if(senhaDigitada.equals(senha)) {
            documentoReal.abrir();
        } else {
            System.out.println("Acesso negado!");
        }
    }

    // quando alguém chamar abrir() pelo contrato da interface, o Proxy também fará a verificação.
    @Override
    public void abrir(){
        abrirComSenha("1234");
    }
}
