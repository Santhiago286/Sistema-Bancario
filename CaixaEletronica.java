public class CaixaEletronica {

    private double saldo = 3000;

    public void saque(double valorSaque) {
        if (valorSaque <= saldo) {
            saldo -= valorSaque;
            System.out.println("Saque realizado com sucesso! Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Erro. Saldo insuficiente! Saldo atual: R$ " + saldo);
        }
    }

    public void depositar(double valorDeposito) {
        if (valorDeposito > 0) {
            saldo += valorDeposito;
            System.out.println("Saldo realizado com sucesso! Saldo atual: R$ " + saldo);
        } else {
            System.out.println(" Erro. O valor precisa ser maior que R$ 0.00");
        }
    }

    public void versaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public double getSaldo() {
        return saldo;
    }

}