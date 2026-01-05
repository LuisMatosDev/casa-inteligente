package oop.casa_inteligente.enums;

/**
 * Enumeração que representa os tipos de utilizador da casa inteligente.
 * Cada tipo tem diferentes permissões e níveis de acesso.
 * @author Luis Matos
 */
public enum TipoUtilizador
{
    ADMINISTRADOR("Administrador", "Controlo total sobre todos os dispositivos"),
    MORADOR("Morador", "Controlo sobre dispositivos pessoais e áreas comuns"),
    CONVIDADO("Convidado", "Acesso limitado a dispositivos específicos"),
    TECNICO("Técnico", "Acesso apenas para manutenção e diagnóstico"),
    CRIANCA("Crainça", "Acesso restrito a dispositivos seguros");
    
    private final String descricao;
    private final String permissoes;
    
    TipoUtilizador(String descricao, String permissoes)
    {
        this.descricao = descricao;
        this.permissoes = permissoes;
    }
    
    public String getDescricao()
    {
        return descricao;
    }
    
    public String getPermissoes()
    {
        return permissoes;
    }
    
    
    /**
     * Verifica se o tipo de utilizador tem permissão para realizar uma operação.
     * @param operacao Operação a verificar
     * @return true se tiver permissão
     */
    public boolean temPermissao(String operacao)
    {
        switch (this)
        {
            case ADMINISTRADOR:
                return true; // Administrador tem todas as permissões
            case MORADOR:    
                return !operacao.equals("gerir_utilizadores");
            case CONVIDADO:
                return operacao.equals("ligar_dispositivo") ||
                       operacao.equals("desligar_dispositivo");
            case TECNICO:
                return operacao.equals("diagnostico") ||
                       operacao.equals("manutencao");
            case CRIANCA:
                return operacao.equals("usar_dispositivo_seguro");
            default:
                return false;
        }
    }
}
