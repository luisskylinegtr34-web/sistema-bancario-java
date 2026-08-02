public class Dados {
   private String titular;
   private String cpf;
   private String senha;
   private int saldo;

    public Dados() {
    }

    public String getTitular(){
        return titular;
    }
    public String getCpf() {
        return cpf;
    }
    public String getSenha(){
        return senha;
    }
    public int getSaldo(){
        return saldo;
    }
    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    Dados(String titular, String cpf, String senha, int saldo) {
        this.titular = titular;
        this.cpf = cpf;
        this.senha = senha;
        this.saldo = saldo;
    }

    public void mostrarIfon() {
        System.out.println("titular: " + titular);
        System.out.println("cpf: " + cpf);
        System.out.println("senha: " + senha);
        System.out.println("saldo: " + saldo);
    }

    public void depositar(int valor) {
        if(valor > 0) {
            throw new IllegalArgumentException("Valor inválido!");
        }
        this.saldo += valor;
    }

    public void sacar(int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido!");
        }
        if (saldo < valor) {
            throw new IllegalArgumentException("Saldo insuficiente!");
        }
        this.saldo -= valor;
    }
    }



