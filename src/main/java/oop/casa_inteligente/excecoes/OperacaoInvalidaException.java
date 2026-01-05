package oop.casa_inteligente.excecoes;

/**
 * Exceção personalizada para operações inválidas em dispositivos.
 * @author Luis Matos
 */
public class OperacaoInvalidaException extends RuntimeException {

    private final String operacao;

    public OperacaoInvalidaException(String operacao, String mensagem)
    {
        super("Operação inválida: " + operacao + ". " + mensagem);
        this.operacao = operacao;
    }
    
    public String getOperacao()
    {
        return operacao;
    }
}
