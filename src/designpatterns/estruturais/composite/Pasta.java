package designpatterns.estruturais.composite;

import java.util.ArrayList;
import java.util.List;

public class Pasta implements Componente {

    private String nome;
    private List<Componente> componentes; // declara uma lista privada que armazena objetos do tipo Componentes

    public Pasta(String nome) {
        this.nome = nome;
        this.componentes = new ArrayList<>();
    }

    public void adicionar(Componente componente) {
        componentes.add(componente); // adiciona o componente à lista
    }

    public void mostrar() {
        System.out.println(nome);

        for(Componente componente : componentes) {
            componente.mostrar(); // "Para cada componente da lista, eu quero chamar o mostrar() dele."
        }
    }

}
