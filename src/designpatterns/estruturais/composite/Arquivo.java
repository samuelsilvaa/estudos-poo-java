package designpatterns.estruturais.composite;

public class Arquivo implements Componente {
    private String nome;

    public Arquivo(String nome) {
        this.nome = nome;
    }

    // imprime o nome do arquivo:
    @Override
    public void mostrar() {
        System.out.println(nome);
    }
}
