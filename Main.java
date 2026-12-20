import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Usuario user = new Usuario();
        CaixaEletronica ce = new CaixaEletronica();
        Scanner scanner = new Scanner(System.in);

        int opcao1 = 0;

        while (opcao1 != 1) {
            System.out.println("\n=== Bem-vindo ===");
            System.out.println("2 -> Acessar conta");
            System.out.println("1 -> Sair");
            System.out.print("Escolha: ");
            opcao1 = scanner.nextInt();

            if (opcao1 == 2) {
                System.out.print("Senha: ");
                int senhaDigitada = scanner.nextInt(); 
                if (user.validarSenha(senhaDigitada)) {
                    int opcao2 = 0;

                    while (opcao2 != 4) {
                        System.out.println("\n=== Conta Bancária ===");
                        System.out.println("1 - Ver Saldo");
                        System.out.println("2 - Fazer Depósito");
                        System.out.println("3 - Fazer Saque");
                        System.out.println("4 - Sair da conta");
                        System.out.print("Escolha: ");
                        opcao2 = scanner.nextInt();

                        if (opcao2 == 1) {
                            ce.versaldo();
                        } else if (opcao2 == 2) {
                            System.out.print("Valor para depositar: ");
                            BigDecimal valorDeposito = scanner.nextBigDecimal();
                            ce.depositar(valorDeposito);
                        } else if (opcao2 == 3) {
                            System.out.print("Valor para sacar: ");
                            BigDecimal valorSaque = scanner.nextBigDecimal();
                            ce.saque(valorSaque);
                        } else if (opcao2 == 4) {
                            System.out.println("Saindo da conta...");
                        } else {
                            System.out.println("Opção inválida! Tente novamente.");
                        }
                    }

                } else {
                    System.out.println("Senha incorreta! Tente novamente.");
                }

            } else if (opcao1 == 1) {
                System.out.println("Encerrando o sistema...");
            } else {
                System.out.println("Esta opção não existe!");
            }
        }

        scanner.close();
    }
}
