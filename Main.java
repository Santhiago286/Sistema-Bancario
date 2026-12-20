import java.util.Scanner;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Usuario user = new Usuario();
        CaixaEletronica ce = new CaixaEletronica();
        Scanner scanner = new Scanner(System.in);


        System.out.println("Senha: ");
        int senhaDigitada = scanner.nextInt();

        if (user.validarSenha(senhaDigitada)) {
            int opcao = 0;

            while (opcao != 4) {
                System.out.println("===Conta Bancaria===");
                System.out.println("1- ver Saldo");
                System.out.println("2- fazer despósito");
                System.out.println("3- fazer saque");
                System.out.println("4 - sair");
                opcao = scanner.nextInt();

                if (opcao == 1) {
                    ce.versaldo();
                } else if (opcao == 2) {
                    System.out.println("Depositar: ");
                    BigDecimal valorDeposito = scanner.nextBigDecimal();
                    ce.depositar(valorDeposito);
                } else if (opcao == 3) {
                    System.out.println("Depositar: ");
                    BigDecimal valorSaque = scanner.nextBigDecimal();
                    ce.saque(valorSaque);
                } else if (opcao == 4) {
                    System.out.println("Encerrando...");
                } else {
                    System.out.println("Opção inválida! Tente novamente.");
                }
            }

        } else {
            System.out.println("Senha incorreta! Tente novamente.");
        }

        scanner.close();
    }

}