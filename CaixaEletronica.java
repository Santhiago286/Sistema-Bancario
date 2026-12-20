import java.math.BigDecimal;

public class CaixaEletronica {

    
    private BigDecimal saldo = new BigDecimal("3000.00");

    public void saque(BigDecimal valorSaque) {
        if (valorSaque.compareTo(BigDecimal.ZERO) > 0 && valorSaque.compareTo(saldo) <= 0) {
            saldo = saldo.subtract(valorSaque);
            System.out.println("Saque realizado com sucesso! Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Erro. Saldo insuficiente! Saldo atual: R$ " + saldo);
        }
    }

    public void depositar(BigDecimal valorDeposito) {
        if (valorDeposito.compareTo(BigDecimal.ZERO) > 0) {
            saldo = saldo.add(valorDeposito);
            System.out.println("Saldo realizado com sucesso! Saldo atual: R$ " + saldo);
        } else {
            System.out.println(" Erro. O valor precisa ser maior que R$ 0.00");
        }
    }

    public void versaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

}