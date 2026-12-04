package designpatterns.estruturais.proxy;

public class TesteProxy {
    public static void main(String[] args){

        DocumentoReal documento = new DocumentoReal();

        DocumentoProxy proxy = new DocumentoProxy(documento);

        // teste com a senha correta e incorreta
        proxy.abrirComSenha("1234");
        proxy.abrirComSenha("1111");

    }
}
