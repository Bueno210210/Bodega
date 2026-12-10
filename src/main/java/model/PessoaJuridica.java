package model;

public abstract class PessoaJuridica extends Pessoa {
    private String cnpj;
    private String razaoSocial;
    private String nomeFantasia;

    public PessoaJuridica(String cnpj, String razaoSocial, String nomeFantasia, Endereco endereco) {        
        super(endereco);  

        validarPessoaJuridica();
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
        this.nomeFantasia = nomeFantasia;
    }

    private void validarPessoaJuridica() {
        validarCnpj();
        validarRazaoSocial();
        validarNomeFantasia();
    }

    private void validarCnpj() {
        if(cnpj == null || cnpj.isEmpty())
            throw new IllegalArgumentException("O CNPJ nao pode ser nulo ou vazio");

        if(cnpj.length() != 14)
            throw new IllegalArgumentException("O CNPJ deve ter 14 digitos");

        if(!cnpj.matches("\\d+"))
            throw new IllegalArgumentException("O CNPJ deve conter apenas numeros");
    }

    private void validarRazaoSocial() {
        if(razaoSocial == null || razaoSocial.isEmpty())
            throw new IllegalArgumentException("A razao social nao pode ser nula ou vazia");
    }

    private void validarNomeFantasia() {
        if(nomeFantasia == null || nomeFantasia.isEmpty())
            throw new IllegalArgumentException("O nome fantasia nao pode ser nulo ou vazio");
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        validarCnpj();
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        validarRazaoSocial();
        this.razaoSocial = razaoSocial;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        validarNomeFantasia();
        this.nomeFantasia = nomeFantasia;
    }
    
    
}
