package controller;

import model.Pessoa;
import model.CPF;

public class PessoaController {

    public Pessoa criarPessoa(String nome, String numCpf){

        CPF cpf = new CPF(numCpf);

        Pessoa pessoa = new Pessoa(nome, cpf);

        return pessoa;

    }

}