package pr.apsII.atividade3;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Livro livro = new Livro();
        CD cd = new CD();

        // Dados do livro
        System.out.println("Digite o nome do livro:");
        livro.setNome(scanner.nextLine());

        System.out.println("Digite o preço do livro:");
        livro.setPreco(scanner.nextDouble());
        scanner.nextLine();

        System.out.println("Digite o autor do livro:");
        livro.setAutor(scanner.nextLine());

        // Dados do CD
        System.out.println("Digite o nome do CD:");
        cd.setNome(scanner.nextLine());

        System.out.println("Digite o preço do CD:");
        cd.setPreco(scanner.nextDouble());

        System.out.println("Digite o número de faixas do CD:");
        cd.setNumFaixas(scanner.nextInt());

        // Exibindo informações do CD
        System.out.println("\n--- Informações do CD ---");
        cd.exibeInformacoes();

        scanner.close();
    }
}