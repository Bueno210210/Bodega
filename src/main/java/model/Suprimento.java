package model;

import java.time.LocalDate;
import model.enums.EUnidadeMedida;

public class Suprimento extends Produto {
    
    public Suprimento(String descricao, double preco, String marca, LocalDate validade, short tamanho, EUnidadeMedida unidadeMedida) {
        super(descricao, preco, marca, validade, tamanho, unidadeMedida);
    }    
}
