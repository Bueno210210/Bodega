package model;

import java.time.LocalDate;

public class Funcionario extends PessoaFisica {
    public final int SALARIO_MINIMO = 1621;
    public final int CARGA_MAXIMA = 200;
    
    private float salario;
    private short cargaMensal;
    
    public Funcionario(float salario, short cargaMensal, String nome, String cpf, LocalDate dataNascimento, Endereco endereco) {
        super(nome, cpf, dataNascimento, endereco);
        
        validarSalario(salario);
        validarCargaMensal(cargaMensal);
        
        this.salario = salario;
        this.cargaMensal = cargaMensal;
    }
    
    private void validarSalario(float salario)
    {
        if(salario < SALARIO_MINIMO)
            throw new IllegalArgumentException("O salário não pode ser inferior a um salário mínimo (" + SALARIO_MINIMO + ").");
    }
    
    private void validarCargaMensal(short carga)
    {
        if(carga > CARGA_MAXIMA)
            throw new IllegalArgumentException("Não é permitido trabalhar mais de " + CARGA_MAXIMA + " horas mensais.");
        
        if(carga < 10)
            throw new IllegalArgumentException("Um funcionário deve trabalhar ao menos 10 horas mensais.");
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        validarSalario(salario);
        this.salario = salario;
    }

    public short getCargaMensal() {
        return cargaMensal;
    }

    public void setCargaMensal(short cargaMensal) {
        validarCargaMensal(cargaMensal);
        this.cargaMensal = cargaMensal;
    }
    
   public void setId(int id)
   {
       this.id = id;
   }
    
}


