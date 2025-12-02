import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos produtos deseja cadastrar? ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // limpar buffer

        Produto[] produtos = new Produto[quantidade];

        // Cadastro dos produtos
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Produto " + (i + 1) + ": ");

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine(); // limpar buffer

            produtos[i] = new Produto(nome, preco);
        }

        // Exibindo todos os produtos
        System.out.println("\nProdutos Cadastrados:");
        for (Produto p : produtos) {
            p.imprimirInformacoes();
        }

        // Encontrando o produto mais caro
        Produto maisCaro = produtos[0];
        for (int i = 1; i < produtos.length; i++) {
            if (produtos[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = produtos[i];
            }
        }

        System.out.println("\nProduto mais caro: " + maisCaro.getNome() +
                " | Preço: " + maisCaro.getPreco());
    }
}
