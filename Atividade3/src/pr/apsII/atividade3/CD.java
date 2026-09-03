package pr.apsII.atividade3;
public class CD extends Produto {

    private int numFaixas;

    public int getNumFaixas() {
        return numFaixas;
    }

    public void setNumFaixas(int num) {
        this.numFaixas = num;
    }

    public void exibeInformacoes() {
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco());
        System.out.println("Número de faixas: " + numFaixas);
    }
}