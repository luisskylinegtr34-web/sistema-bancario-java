import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Dados> contas = new ArrayList<>();
        contas.add(new Dados("Ana", "111", "senha1", 500));
        contas.add(new ContaPremium("Bruno", "222", "senha2", 500, 200));
        contas.add(new Dados("carlo", "2223", "senha3", 1000));

        for (Dados c : contas) {
            try {
                c.sacar(600);
                System.out.println("Saque realizado!");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            c.mostrarIfon();
        }

        try {
            FileWriter escritor = new FileWriter("contas.txt");
            for (Dados c : contas) {
                escritor.write(c.getTitular() + " - saldo: " + c.getSaldo() + "\n");
            }
            escritor.close();
            System.out.println("Arquivo salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}