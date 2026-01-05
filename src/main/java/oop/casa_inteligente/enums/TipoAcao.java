package oop.casa_inteligente.enums;

/**
 * Enumeração que representa os tipos de ações que podem ser realizadas no sistema.
 * @author Luis Matos
 */
public enum TipoAcao
{
    // Ações de dispositivos
    LIGAR_DISPOSITIVO("Ligar Dispositivo"),
    DESLIGAR_DISPOSITIVO("Desligar Dispositivo"),
    AJUSTAR_DISPOSITIVO("Ajustar Dispositivo"),
    PROGRAMAR_DISPOSITIVO("Programar Dispositivo"),
    
    // Ações de sistema
    ATIVAR_MODO("Ativar Modo"),
    DESATIVAR_MODO("Desativar Modo"),
    SIMULAR_FUNCIONAMENTO("Simular Funcionamento"),
    
    // Ações de gestão
    ADICIONAR_DISPOSITIVO("Adicionar Dispositivo"),
    REMOVER_DISPOSITIVO("Remover Dispositivo"),
    ADICIONAR_UTILIZADOR("Adicionar Utilizador"),
    REMOVER_UTILIZADOR("Remover Utilizador"),
    ATUALIZAR_PERFIL("Atualizar Perfil"),
    
    // Ações de segurança
    ACESSO_PERMITIDO("Acesso Permitido"),
    ACESSO_NEGADO("Acesso Negado"),
    ALERTA_SEGURANCA("Alerta de Segurança"),
    
    // Ações automáticas
    AUTO_AJUSTE("Ajuste Automático"),
    NOTIFICACAO("Notificação"),
    ALERTA_CONSUMO("Alerta de Consumo");
    
    private final String descricao;
    
    TipoAcao(String descricao)
    {
        this.descricao = descricao;
    }
    
    public String getDescricao()
    {
        return descricao;
    }
}
