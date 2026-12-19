public class Usuario {

    private int senha = 838383;

    public boolean validarSenha(int senhaDigitada) {
          return this.senha == senhaDigitada;
    }
}