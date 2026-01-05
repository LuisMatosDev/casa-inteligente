package oop.casa_inteligente.excecoes;

import oop.casa_inteligente.enums.TipoUtilizador;

/**
 * Exceção lançada quando o utilizador não tem permissão para realizar uma operação.
 * @author Luis Matos
 */
public class PermissaoNegadaException extends RuntimeException
{
    private final TipoUtilizador tipoUtilizador;
    private final String operacao;
    private final String dispositivo;
    
    public PermissaoNegadaException(TipoUtilizador tipoUtilizador, String operacao, String dispositivo)
    {
        super(String.format("Utilizador do tipo %s não tem permissão para %s no dispositivo %s",
                tipoUtilizador.getDescricao(), operacao, dispositivo));
        this.tipoUtilizador = tipoUtilizador;
        this.operacao = operacao;
        this.dispositivo = dispositivo;
    }

    public PermissaoNegadaException(TipoUtilizador tipoUtilizador, String operacao)
    {
        super(String.format("Utilizador do tipo %s não tem permissão para %s",
                tipoUtilizador.getDescricao(), operacao));
        this.tipoUtilizador = tipoUtilizador;
        this.operacao = operacao;
        this.dispositivo = null;
    }
    
    public TipoUtilizador getTipoUtilizador()
    {
        return tipoUtilizador;
    }
    
    public String getOperacao()
    {
        return operacao;
    }
    
    public String getDispositivo()
    {
        return dispositivo;
    }
}
