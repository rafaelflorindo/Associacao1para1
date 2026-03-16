package model;

public class CPF {
    private String numCPF;

    private Pessoa pessoa;

    public CPF(String numCPF) {
        this.numCPF = numCPF;
    }

    public String getNumCPF() {
        return numCPF;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    @Override
    public String toString() {
        return "CPF{" +
                "numCPF='" + numCPF + '\'' +
                ", pessoa=" + pessoa +
                '}';
    }
}
