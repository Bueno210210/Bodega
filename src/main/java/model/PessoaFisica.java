package model;

import java.time.LocalDate;

public abstract class PessoaFisica extends Pessoa {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public PessoaFisica(String nome, String cpf, LocalDate dataNascimento, Endereco endereco) {               
        super(endereco);
        
        validarNome(nome);
        validarCpf(cpf);
        validarDataNascimento(dataNascimento);
        
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }   
    
    private void validarNome(String nome)
    {
        if(nome.isBlank() || nome.isEmpty() || nome == null)
            throw new IllegalArgumentException("O nome é obrigatório");
        
        if(nome.length() < 3)
            throw new IllegalArgumentException("O nome deve conter pelo menos 3 caracteres.");
    }
    
    private void validarCpf(String cpf)
    {
        if(cpf.isBlank() || cpf.isEmpty() || cpf == null)
            throw new IllegalArgumentException("O CPF é obrigatório");
        
        if(cpf.length() != 11)
            throw new IllegalArgumentException("O CPF deve conter 11 caracteres");
        
        for( char c : cpf.toCharArray())
            if (!Character.isDigit(c))
                throw new IllegalArgumentException("O CPF deve conter apenas números");
    }
    
    private void validarDataNascimento(LocalDate data)
    {
        if(data == null)
            throw new IllegalArgumentException("A data de nascimento é obrigatória");
        
        if(data.isAfter(LocalDate.now()))            
            throw new IllegalArgumentException("A data de nascimento não pode ser futura.");
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        validarCpf(cpf);
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        validarDataNascimento(dataNascimento);
        this.dataNascimento = dataNascimento;
    }   
}
