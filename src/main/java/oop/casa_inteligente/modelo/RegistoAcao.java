package oop.casa_inteligente.modelo;


import oop.casa_inteligente.enums.TipoAcao;
import java.time.LocalDateTime;
import java.util.UUID;


/**
 * Classe que representa um registo de uma ação realizada no sistema.
 * Inclui informações sobre quem realizou a ação, quando e em que dispositivo.
 * @author Luis Matos
 */
public class RegistoAcao
{
    private final String id;
    private final TipoAcao tipoAcao;
    private final String descricao;
    private final LocalDateTime dataHora;
    private final String dispositivoId;
    private final String utilizadorId;
    private final String divisao;
    private final boolean sucesso;
    private final String mensagemErro;
    
    /**
     * Construtor para ações bem sucedidas.
     */
    public RegistoAcao(TipoAcao tipoAcao, String descricao,
                       String dispositivoId, String utilizadorId, String divisao)
    {
        this.id = UUID.randomUUID().toString();
        this.tipoAcao = tipoAcao;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();
        this.dispositivoId = dispositivoId;
        this.utilizadorId = utilizadorId;
        this.divisao = divisao;
        this.sucesso = true;
        this.mensagemErro = null;
    }
    
    /**
     * Construtor para ações que falharam.
     */
    public RegistoAcao(TipoAcao tipoAcao, String descricao,
                       String dispositivoId, String utilizadorId,
                       String divisao, String mensagemErro)
    {
        this.id = UUID.randomUUID().toString();
        this.tipoAcao = tipoAcao;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();
        this.dispositivoId = dispositivoId;
        this.utilizadorId = utilizadorId;
        this.divisao = divisao;
        this.sucesso = false;
        this.mensagemErro = mensagemErro;
    }
    
    /**
     * Construtor simplificado para compatibilidade.
     */
    public RegistoAcao(String tipoAcao, String descricao,
                       String dispositivoId, String utilizadorId)
    {
        this.id = UUID.randomUUID().toString();
        this.tipoAcao = TipoAcao.valueOf(tipoAcao.toUpperCase());
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();
        this.dispositivoId = dispositivoId;
        this.utilizadorId = utilizadorId;
        this.divisao = null;
        this.sucesso = true;
        this.mensagemErro = null;
    }
    
    // Getters

    public String getId()
    {
        return id;
    }

    public TipoAcao getTipoAcao()
    {
        return tipoAcao;
    }

    public String getDescricao()
    {
        return descricao;
    }

    public LocalDateTime getDataHora()
    {
        return dataHora;
    }

    public String getDispositivoId()
    {
        return dispositivoId;
    }

    public String getUtilizadorId()
    {
        return utilizadorId;
    }

    public String getDivisao()
    {
        return divisao;
    }

    public boolean isSucesso()
    {
        return sucesso;
    }

    public String getMensagemErro()
    {
        return mensagemErro;
    }
    
    /**
     * Obtém uma representação formatada do registo.
     */
    public String obterResumo()
    {
        String status = sucesso ? "✓" : "✗";
        String dataFormatada = dataHora.format(
       java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        
        if(mensagemErro != null)
        {
            return String.format("[%s] %s %s - %s (ERRO: %s)",
                    dataFormatada, status,
                    tipoAcao.getDescricao(),
                    descricao, mensagemErro);
        }
        else
        {
            return String.format("[%s] %s %s - %s",
                    dataFormatada, status, tipoAcao.getDescricao(), descricao);
        }
    }
    
    @Override
    public String toString()
    {
        return obterResumo();
    }
}
