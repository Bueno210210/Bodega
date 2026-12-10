package model;

public abstract class Pessoa {
    public int id;
    private Endereco endereco;

    public Pessoa(Endereco endereco) {
        this.endereco = endereco;
    }
    
    public Pessoa()
    {
        this.endereco = null;
    }   

    public int getId() {
        return id;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
