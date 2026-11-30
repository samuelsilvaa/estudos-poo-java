package designpatterns.estruturais.composite;

public class TesteComposite {
    public static void main(String[] args) {

        // 1. Cria os arquivos:
        Arquivo arquivo = new Arquivo("foto.png");
        Arquivo arquivo2 = new Arquivo("documento.txt");

        // 2. cria as pastas:
        Pasta pasta = new Pasta("Documentos");

        // 3. coloca os arquivos dentro da pasta
        pasta.adicionar(arquivo);
        pasta.adicionar(arquivo2);

        // 4. mostra o que tem dentro da pasta:
        // pasta.mostrar();


        // cria a segunda pasta:
        Pasta subPasta = new Pasta("Imagens");

        Arquivo arquivo3 = new Arquivo("perfil.png");
        subPasta.adicionar(arquivo3);

        // adiciona a subPasta na pasta principal:
        pasta.adicionar(subPasta);

        pasta.mostrar();



        /*

            Documentos
            ├── foto.png
            ├── documento.txt
            └── Imagens
                └── perfil.png

         */

    }
}
