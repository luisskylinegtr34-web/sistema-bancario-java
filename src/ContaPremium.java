public class ContaPremium  extends Dados {
    private int limiteExpecial;

    public ContaPremium(String titular, String cpf, String senha, int saldo, int limiteExpecial) {
        super(titular, cpf, senha, saldo);
        this.limiteExpecial = limiteExpecial;
    }
    @Override
    public void sacar(int valor){
        if(valor > 0 && getSaldo() + limiteExpecial >= valor){
             setSaldo(getSaldo() - valor);
        }else{
            System.out.println("nao foi possivel relizar o saque");
        }

    }


    }



