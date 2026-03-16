
import view.PessoaView;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        PessoaView view = new PessoaView();

        view.cadastrarPessoa();
    }
}