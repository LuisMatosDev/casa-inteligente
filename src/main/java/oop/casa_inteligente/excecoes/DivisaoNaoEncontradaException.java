package oop.casa_inteligente.excecoes;

/**
 * Exceção personalizada para divisões não encontradas.
 * @author Luis Matos
 */
public class DivisaoNaoEncontradaException extends Exception
{
    
    private final String nomeDivisao;
    
    public DivisaoNaoEncontradaException(String nomeDivisao)
    {
        super("Divisão " + nomeDivisao + " não encontrada.");
        this.nomeDivisao = nomeDivisao;
    }
    
    public String getNomeDivisao()
    {
        return nomeDivisao;
    }
}
