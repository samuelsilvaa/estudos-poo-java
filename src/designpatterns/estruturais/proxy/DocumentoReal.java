package designpatterns.estruturais.proxy;

public class DocumentoReal implements Documento {

    @Override
    public void abrir(){
        System.out.println("Abrindo...");
    }

}
