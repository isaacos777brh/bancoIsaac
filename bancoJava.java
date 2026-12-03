import java.util.Scanner;

public class bancoJava {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double saldoAtual = 0.00;
        int opcaoBanco;

        do {
            System.out.println("=========BANCO DO ISAAC=========");
            System.out.println("1 - Ver Saldo");
            System.out.println("2 - Depositar Dinheiro");
            System.out.println("3 - Sacar Dinheiro");
            System.out.println("4 - Sair");
            System.out.println("=========================");
            System.out.print("Digite um número: ");
            opcaoBanco = scanner.nextInt();

            if (opcaoBanco == 1) {
                System.out.println("Seu Saldo atual é esse: " + saldoAtual);
            } else if (opcaoBanco == 2) {
                System.out.println("Digite o valor que você quer depositar: ");
                double depositarDinheiro = scanner.nextDouble();
                System.out.println("Você depositou: " + depositarDinheiro);
                saldoAtual += depositarDinheiro;
            } else if (opcaoBanco == 3) {
                System.out.println("Digite o valor que você quer sacar: ");
                double sacarDinheiro = scanner.nextDouble();
                System.out.println("Você sacou: " + sacarDinheiro);
                saldoAtual -= sacarDinheiro;
            } else if (opcaoBanco == 4) {
                System.out.println("Saindo...");
            } else {
                System.out.println("Opção inválida.");
            }
        } while (opcaoBanco != 4);

        scanner.close();
    }
}
