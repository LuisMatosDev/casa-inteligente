package oop.casa_inteligente.enums;

/**
 * Enumeração que representa os níveis de acesso aos dispositivos.
 * Controla quais utilizadores podem interagir com cada dispositivo.
 * @author Luis Matos
 */
public enum NivelAcesso
{
    PUBLICO("Público", "Qualquer utilizador pode aceder"),
    MORADORES("Moradores", "Apenas moradores e administradores"),
    FAMILIAR("Familiar", "Apenas membros da família"),
    RESTRITO("Restrito", "Apenas administradores e técnicos"),
    PRIVADO("Privado", "Apenas o proprietário específico");
    
    private final String descricao;
    private final String explicacao;
    
    NivelAcesso(String descricao, String explicacao)
    {
        this.descricao = descricao;
        this.explicacao = explicacao;
    }
    
    public String getDescricao()
    {
        return descricao;
    }
    
    public String getExplicacao()
    {
        return explicacao;
    }
    
    /**
     * Verifica se um tipo de utilizador tem acesso baseado no nível.
     * @param tipoUtilizador Tipo de utilizador a verificar
     * @return true se tiver acesso
     */
    public boolean permiteAcesso(TipoUtilizador tipoUtilizador)
    {
        switch (this)
        {
            case PUBLICO:
                return true;
            case MORADORES:
                return tipoUtilizador == TipoUtilizador.ADMINISTRADOR ||
                       tipoUtilizador == TipoUtilizador.MORADOR;
            case FAMILIAR:
                return tipoUtilizador == TipoUtilizador.CONVIDADO &&
                       tipoUtilizador == TipoUtilizador.TECNICO;
            case RESTRITO:
                return tipoUtilizador == TipoUtilizador.ADMINISTRADOR ||
                       tipoUtilizador == TipoUtilizador.TECNICO;
            case PRIVADO:
                return tipoUtilizador == TipoUtilizador.ADMINISTRADOR;
            default:
                return false;
        }
    }
}
