package model;

public class Pessoa {
    private String nome;
    private CPF cpf;

    public Pessoa(String nome, CPF cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.cpf.setPessoa(this);//bilateral
    }

    public String getNome() {
        return nome;
    }

    public CPF getCpf() {
        return cpf;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", cpf=" + cpf.getNumCPF() +
                '}';
    }
}
