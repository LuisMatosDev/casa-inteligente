package oop.casa_inteligente.enums;

/**
 * Enumeração que representa as divisões da casa
 * @author Luis Matos
 */
public enum DivisaoCasa
{
    SALA("Sala"),
    COZINHA("Cozinha"),
    QUARTO("Quarto"),
    CASA_DE_BANHO("Casa de Banho"),
    GARAGEM("Garagem"),
    JARDIM("Jardim"),
    ESCRITORIO("Escritório");
    //CORREDOR_ENTRADA("Corredor");
    
    private final String nome;
    
    DivisaoCasa(String nome)
    {
        this.nome = nome;
    }
    
    public String getNome()
    {
        return nome;
    }
}
