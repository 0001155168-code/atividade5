public class Produto {


        private String nome;
        private double preco;

        // Construtor
        public Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }

        // Método para imprimir as informações do produto
        public void imprimirInformacoes() {
            System.out.println("Produto: " + nome + " | Preço: " + preco);
        }

        // Getters
        public String getNome() {
            return nome;
        }

        public double getPreco() {
            return preco;
        }
    }


