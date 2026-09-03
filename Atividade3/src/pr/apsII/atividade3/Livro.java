package pr.apsII.atividade3;

public class Livro extends Produto implements InfoGerais {

    private String autor;

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public void exibeInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco());
        System.out.println("Autor: " + autor);
    }
}