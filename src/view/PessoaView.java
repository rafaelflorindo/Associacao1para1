package view;

import controller.PessoaController;
import model.Pessoa;

import java.util.Scanner;

public class PessoaView {

    private Scanner sc = new Scanner(System.in);
    private PessoaController controller = new PessoaController();

    public void cadastrarPessoa(){

        System.out.print("Informe o nome: ");
        String nome = sc.nextLine();

        System.out.print("Informe o CPF: ");
        String cpf = sc.nextLine();

        Pessoa pessoa = controller.criarPessoa(nome, cpf);

        System.out.println("\nPessoa cadastrada:");
     //   System.out.println(pessoa);
    }

    public void imprimirPessoa(Pessoa pessoa){
        System.out.println("Dados da pessoa:");
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("CPF: " + pessoa.getCpf().getNumCPF());
    }

}