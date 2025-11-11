import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos produtos deseja cadastrar?");
        int quantidade = sc.nextInt();

        Produto[] produtos = new Produto[quantidade];

        // Consumir o caractere de nova linha após o nextInt()
        sc.nextLine();

        for (int i = 0; i < produtos.length; i++) {
            System.out.println("Produto " + (i + 1) + ": ");
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            // Consumir a quebra de linha restante após o nextDouble()
            sc.nextLine();

            produtos[i] = new Produto(nome, preco);
        }

        System.out.println("--- Produtos Cadastrados ---");
        for (Produto produto : produtos) {
            produto.imprimirInformacoes();
        }

        Produto maisCaro = produtos[0];
        for(int j = 0; j < produtos.length; j++){
            if (produtos[j].getPreco() > maisCaro.getPreco()){
                maisCaro = produtos[j];
            }
        }


        System.out.println("Produto mais caro:");
        maisCaro.imprimirInformacoes();

        sc.close();
    }
}