package oop.casa_inteligente.modelo.utilizadores;

import oop.casa_inteligente.enums.TipoUtilizador;
import oop.casa_inteligente.modelo.RegistoAcao;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Classe que representa um utilizador do sistema de casa inteligente.
 * Armazena informações pessoais, preferências e histórico de ações.
 * @author Luis Matos
 */
public class Utilizador
{
    private final String id;
    private String nome;
    private String email;
    private String telefone;
    private TipoUtilizador tipo;
    private LocalDate dataRegisto;
    private LocalDateTime ultimoAcesso;
    private List<String> preferencias;
    private List<RegistoAcao> historicoAcoes;
    private boolean ativo;
    private String fotoPerfil;
    private int numeroAcessos;
    
    /**
     * Construtor principal para criar um novo utilizador.
     * @param nome Nome completo do utilizador
     * @param email Email único do utilizador
     * @param tipo Tipo de utilizador (determina permissões)
     */
    public Utilizador(String nome, String email, TipoUtilizador tipo)
    {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.email = email;
        this.tipo = tipo;
        this.dataRegisto = LocalDate.now();
        this.ultimoAcesso = LocalDateTime.now();
        this.preferencias = new ArrayList<>();
        this.historicoAcoes = new ArrayList<>();
        this.ativo = true;
        this.numeroAcessos = 1;
        
        // Inicializar preferências padrão baseadas no tipo
        inicializarPreferenciasPadrao();
    }
    
    /**
     * Inicializa as preferências padrão baseadas no tipo de utilizador.
     */
    private void inicializarPreferenciasPadrao()
    {
        switch (tipo)
        {
            case ADMINISTRADOR:
                preferencias.add("notificacoes_todas");
                preferencias.add("modo_seguranca_maximo");
                break;
            case MORADOR:
                preferencias.add("notificacoes_importantes");
                preferencias.add("conforto_personalizado");
                preferencias.add("poupanca_energetica");
                break;
            case CONVIDADO:
                preferencias.add("acesso_limitado");
                preferencias.add("notificacoes_basicas");
                break;
            case TECNICO:
                preferencias.add("alertas_tecnicos");
                preferencias.add("acesso_diagnostico");
                break;
            case CRIANCA:
                preferencias.add("modo_infantil");
                preferencias.add("restricoes_seguranca");
                break;
        }
    }
    
    /**
     * Regista uma ação realizada pelo utilizador.
     * @param tipoAcao Tipo de ação realizada
     * @param descricao Descrição detalhada da ação
     * @param dispositivoId ID do dispositivo envolvido (pode ser null)
     */
    public void registarAcao(String tipoAcao, String descricao, String dispositivoId)
    {
        RegistoAcao registo = new RegistoAcao(tipoAcao, descricao, dispositivoId, this.id);
        historicoAcoes.add(registo);
        
        // Limitar o histórico a 1000 registos para evitar o consumo excessivo de memória
        if (historicoAcoes.size() > 1000)
        {
            historicoAcoes.remove(0);
        }
    }
    
    /**
     * Adiciona uma preferência ao utilizador.
     * @param preferencia Preferência a adicionar
     */
    public void adicionarPreferencia(String preferencia)
    {
        if (!preferencias.contains(preferencia))
        {
            preferencias.add(preferencia);
        }
    }
    
    /**
     * Remove uma preferência do utilizador.
     * @param preferencia Preferência a remover
     * @return true se a preferência foi removida
     */
    public boolean removerPreferencia(String preferencia)
    {
        return preferencias.remove(preferencia);
    }
    
    /**
     * Verifica se o utilizador tem uma preferência específica.
     * @param preferencia Preferência a verificar
     * @return true se tiver a preferência
     */
    public boolean temPreferencia(String preferencia)
    {
        return preferencias.contains(preferencia);
    }
    
    /**
     * Atualiza o último acesso do utilizador.
     */
    public void atualizarUltimoAcesso()
    {
        this.ultimoAcesso = LocalDateTime.now();
        this.numeroAcessos++;
    }
    
    /**
     * Obtém as últimas ações do utilizador.
     * @param quantidade Número de ações a retornar
     * @return Lista das últimas ações
     */
    public List<RegistoAcao> getUltimasAcoes(int quantidade)
    {
        int inicio = Math.max(0, historicoAcoes.size() - quantidade);
        return new ArrayList<>(historicoAcoes.subList(inicio, historicoAcoes.size()));
    }
    
    /**
     * Obtém as estatísticas de uso do utilizador.
     * @return String com estatísticas formatadas
     */
    public String obterEstatisticas()
    {
        long acoesHoje = historicoAcoes.stream()
                .filter(a -> a.getDataHora().toLocalDate().equals(LocalDate.now()))
                .count();
        
        return String.format(
                "Estatísticas de %s:%n" + 
                "• Número total de ações: %d%n" + 
                "• Ações hoje: %d%n" + 
                "• Número de acessos: %d%n" +
                "• Último acesso: %s",
                nome, historicoAcoes.size(), acoesHoje, numeroAcessos,
                    ultimoAcesso.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
    }
    
    // Getters e Setters específicos

    public String getId()
    {
        return id;
    }

    public String getNome()
    {
        return nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public String getTelefone()
    {
        return telefone;
    }

    public void setTelefone(String telefone)
    {
        this.telefone = telefone;
    }

    public TipoUtilizador getTipo()
    {
        return tipo;
    }

    public void setTipo(TipoUtilizador tipo)
    {
        this.tipo = tipo;
        inicializarPreferenciasPadrao();
    }

    public LocalDate getDataRegisto()
    {
        return dataRegisto;
    }

    public LocalDateTime getUltimoAcesso()
    {
        return ultimoAcesso;
    }

    public List<String> getPreferencias()
    {
        return new ArrayList<>(preferencias);
    }

    public List<RegistoAcao> getHistoricoAcoes()
    {
        return new ArrayList<>(historicoAcoes);
    }

    public boolean isAtivo()
    {
        return ativo;
    }

    public void setAtivo(boolean ativo)
    {
        this.ativo = ativo;
    }

    public String getFotoPerfil()
    {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil)
    {
        this.fotoPerfil = fotoPerfil;
    }

    public int getNumeroAcessos()
    {
        return numeroAcessos;
    }
    
    @Override
    public String toString()
    {
        return String.format("%s (%s) - %s", nome, email, tipo.getDescricao());
    }
    
    /**
     * Verifica se o utilizador tem permissão para uma operação específica.
     * @param operacao Operação a verificar
     * @return true se tiver permissão
     */
    public boolean temPermissoes(String operacao)
    {
        return tipo.temPermissao(operacao);
    }
}
