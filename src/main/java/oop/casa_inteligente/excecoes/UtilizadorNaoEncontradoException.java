package oop.casa_inteligente.excecoes;

/**
 * Exceção lançada quando um utilizador não é encontrado no sistema.
 * @author Luis Matos
 */
public class UtilizadorNaoEncontradoException extends Exception
{
    
    private final String idUtilizador;
    private final String email;
    
    public UtilizadorNaoEncontradoException(String idUtilizador)
    {
        super("Utilizador com ID: " + idUtilizador + " não encontrado.");
        this.idUtilizador = idUtilizador;
        this.email = null;
    }

    public UtilizadorNaoEncontradoException(String idUtilizador, String mensagem)
    {
        super(mensagem);
        this.idUtilizador = idUtilizador;
        this.email = null;
    }
    
    public UtilizadorNaoEncontradoException porEmail(String email)
    {
        return new UtilizadorNaoEncontradoException(null,
                "Utilizador com o email: " + email + " não encontrado.");
    }
    
    public String getIdUtilizador()
    {
        return idUtilizador;
    }
    
    public String getEmail()
    {
        return email;
    }
}
