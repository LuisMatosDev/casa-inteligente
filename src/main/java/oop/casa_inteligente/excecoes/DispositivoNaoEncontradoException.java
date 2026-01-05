package oop.casa_inteligente.excecoes;

/**
 * Exceção personalizada para dispositivos não encontrados.
 * @author Luis Matos
 */
public class DispositivoNaoEncontradoException extends Exception
{
    
    private final String idDispositivo;
    
    public DispositivoNaoEncontradoException(String idDispositivo)
    {
        super("Dispositivo com o ID " + idDispositivo + " não encontrado.");
        this.idDispositivo = idDispositivo;
    }

    public DispositivoNaoEncontradoException(String idDispositivo, String mensagem)
    {
        super(mensagem);
        this.idDispositivo = idDispositivo;
    }
    
    public String getIdDispositivo()
    {
        return idDispositivo;
    }
}
