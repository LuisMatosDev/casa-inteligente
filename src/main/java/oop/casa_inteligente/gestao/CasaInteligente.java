package oop.casa_inteligente.gestao;

import oop.casa_inteligente.enums.*;
import oop.casa_inteligente.excecoes.*;
import oop.casa_inteligente.modelo.DispositivoInteligente;
import oop.casa_inteligente.modelo.RegistoAcao;
import oop.casa_inteligente.modelo.utilizadores.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe que representa uma casa inteligente com gestão de utilizadores.
 * Gere divisões, dispositivos, utilizadores e modos de operação.
 * @author Luis Matos
 */
public class CasaInteligente
{
    private final String morada;
    private final List<Divisao> divisoes;
    private ModoCasa modoAtual;
    private final List<RegistoAcao> registosGlobais;
    private final Map<String, Utilizador> utilizadores;
    private final Map<String, PerfilUtilizador> perfisUtilizadores;
    private double consumoTotalAcumulado;
    private Utilizador utilizadorAtual;
    
    public CasaInteligente(String morada)
    {
        this.morada = morada;
        this.divisoes = new ArrayList<>();
        this.modoAtual = ModoCasa.NORMAL;
        this.registosGlobais = new ArrayList<>();
        this.utilizadores = new HashMap<>();
        this.perfisUtilizadores = new HashMap<>();
        this.consumoTotalAcumulado = 0.0;
        this.utilizadorAtual = null;
        
        inicializarDivisoesPadrao();
        criarAdministradorPadrao();
    }
    
    private void inicializarDivisoesPadrao()
    {
        Map<DivisaoCasa, Double> divisoesPadrao = new HashMap<>();
        divisoesPadrao.put(DivisaoCasa.SALA, 25.0);
        divisoesPadrao.put(DivisaoCasa.COZINHA, 15.0);
        divisoesPadrao.put(DivisaoCasa.QUARTO, 18.0);
        divisoesPadrao.put(DivisaoCasa.CASA_DE_BANHO, 8.0);
        divisoesPadrao.put(DivisaoCasa.GARAGEM, 30.0);
        divisoesPadrao.put(DivisaoCasa.JARDIM, 50.0);
        
        for (Map.Entry<DivisaoCasa, Double> entrada : divisoesPadrao.entrySet())
        {
            divisoes.add(new Divisao(entrada.getKey(), entrada.getValue()));
        }
    }
    
    private void criarAdministradorPadrao()
    {
        Utilizador admin = new Utilizador("Administrador", "admin@casa.inteligente",
                                      TipoUtilizador.ADMINISTRADOR);
        utilizadores.put(admin.getId(), admin);
        perfisUtilizadores.put(admin.getId(), new PerfilUtilizador(admin.getId()));
        
        // Definir configurações padrão do administrador
        PerfilUtilizador perfilAdmin = perfisUtilizadores.get(admin.getId());
        perfilAdmin.definirConfiguracao("notificacoes_todas", true);
        perfilAdmin.definirConfiguracao("acesso_total", true);
    }
    
    // ========== GESTÃO DE UTILIZADORES =============
    
    /**
     * Regista um novo utilizador na casa.
     */
    public Utilizador registarUtilizador(String nome, String email, TipoUtilizador tipo)
            throws IllegalArgumentException
    {
        // Verificar se email já existe
        boolean emailExiste = utilizadores.values().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
        
        if (emailExiste)
        {
            throw new IllegalArgumentException("Email já registado: " + email);
        }
        
        Utilizador novoUtilizador = new Utilizador(nome, email, tipo);
        utilizadores.put(novoUtilizador.getId(), novoUtilizador);
        perfisUtilizadores.put(novoUtilizador.getId(),
                new PerfilUtilizador(novoUtilizador.getId()));
        
        
        registarAcaoGlobal(TipoAcao.ADICIONAR_UTILIZADOR,
                          "Novo utilizador registado: " + nome,
                           null, novoUtilizador.getId(), null);
        
        return novoUtilizador;
    }
    
    /**
     * Remove o utilizador pelo ID.
     */
    public void removerUtilizador(String utilizadorId)
            throws UtilizadorNaoEncontradoException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        
        // Não permitir remover o último administrador
        if (utilizador.getTipo() == TipoUtilizador.ADMINISTRADOR)
        {
            long numAdministradores = utilizadores.values().stream()
                    .filter(u -> u.getTipo() == TipoUtilizador.ADMINISTRADOR)
                    .count();
            
            if (numAdministradores <= 1)
            {
                throw new IllegalStateException("Não é possível remover o único administrador.");
            }
        }
        
        utilizadores.remove(utilizadorId);
        perfisUtilizadores.remove(utilizadorId);
        
        registarAcaoGlobal(TipoAcao.REMOVER_UTILIZADOR,
                           "Utilizador removido: " + utilizador.getNome(),
                           null, utilizadorId, null);
    }
    
    /**
     * Autentica um utilizador pelo email.
     */
    public Utilizador autenticarUtilizador(String email)
            throws UtilizadorNaoEncontradoException
    {
        Optional<Utilizador> utilizadorOpt = utilizadores.values().stream()
           .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.isAtivo())
           .findFirst();
        
        if (utilizadorOpt.isPresent())
        {
            Utilizador utilizador = utilizadorOpt.get();
            utilizador.atualizarUltimoAcesso();
            this.utilizadorAtual = utilizador;
            
            registarAcaoGlobal(TipoAcao.ACESSO_PERMITIDO,
                               "Utilizador autenticado: " + utilizador.getNome(),
                               null, utilizador.getId(), null);
            
            
            return utilizador;
        }
        
        registarAcaoGlobal(TipoAcao.ACESSO_NEGADO,
                           "Tentativa de autenticação falhada para email: " + email,
                           null, null, null);
        
        throw new UtilizadorNaoEncontradoException(null,
            "Utilizador com email " + email + " nao encontrado ou inativo.");
    }
    
    
    /**
     * Termina a sessão do utilizador atual.
     */
    public void terminarSessao()
    {
        if (utilizadorAtual != null)
        {
            registarAcaoGlobal(null,
                               "Sessão terminada para: " + utilizadorAtual.getNome(),
                               null, utilizadorAtual.getId(), null);
            utilizadorAtual = null;
        }
    }
    
    /**
     * Obtém o perfil de um utilizador.
     */
    public PerfilUtilizador obterPerfilUtilizador(String utilizadorId)
            throws UtilizadorNaoEncontradoException
    {
        encontrarUtilizador(utilizadorId); // Verifica se existe
        return perfisUtilizadores.get(utilizadorId);
    }
    
    /**
     * Atualiza as preferências de um utilizador.
     */
    public void atualizarPreferenciasUtilizador(String utilizadorId, List<String> novasPreferencias)
            throws UtilizadorNaoEncontradoException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        
        // Limpar preferências antigas
        List<String> preferenciasAtuais = utilizador.getPreferencias();
        for (String pref : preferenciasAtuais)
        {
            if (!novasPreferencias.contains(pref))
            {
                utilizador.removerPreferencia(pref);
            }
        }
        
        // Adicionar novas preferências
        for (String pref : novasPreferencias)
        {
            utilizador.adicionarPreferencia(pref);
        }
        
        registarAcaoGlobal(TipoAcao.ATUALIZAR_PERFIL,
                          "Preferências atualizadas para: " + utilizador.getNome(),
                          null, utilizadorId, null);
    }
    
    
    // =========== GESTÃO DE DISPOSITIVOS COM CONTROLO DE ACESSO ===============
    
    /**
     * Adiciona um dispositivo com verificação de permissões.
     */
    public void adicionarDispositivo(DispositivoInteligente dispositivo,
                                     DivisaoCasa tipoDivisao, String utilizadorId)
            throws DivisaoNaoEncontradaException, UtilizadorNaoEncontradoException,
                   PermissaoNegadaException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        
        // Verificar permissões
        if (!utilizador.temPermissoes("adicionar_dispositivo"))
        {
            throw new PermissaoNegadaException(utilizador.getTipo(),
                                        "adicionar_dispositivo", dispositivo.getNome());
        }
        
        Divisao divisao = encontrarDivisao(tipoDivisao);
        divisao.adicionarDispositivo(dispositivo);
        
        registarAcaoComUtilizador(TipoAcao.ADICIONAR_DISPOSITIVO,
                String.format("Dispositivo %s adicionado à %s",
                        dispositivo.getNome(), tipoDivisao.getNome()),
                dispositivo.getId(), utilizador.getId(), tipoDivisao.getNome());
    }
    
    /**
     * Remove um dispositivo com verificações de permissões.
     */
    public DispositivoInteligente removerDispositivo(String idDispositivo, String utilizadorId)
            throws DispositivoNaoEncontradoException, UtilizadorNaoEncontradoException,
                   PermissaoNegadaException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        DispositivoInteligente dispositivo = encontrarDispositivo(idDispositivo);
        
        // Verificar permissões
        if (!utilizador.temPermissoes("remover_dispositivo"))
        {
            throw new PermissaoNegadaException(utilizador.getTipo(),
                                               "remover_dispositivo", dispositivo.getNome());
        }
        
        for (Divisao divisao : divisoes)
        {
            try
            {
                DispositivoInteligente dispositivoRemovido = divisao.removerDispositivo(idDispositivo);
                
                registarAcaoComUtilizador(TipoAcao.REMOVER_DISPOSITIVO,
                        "Dispositivo " + dispositivoRemovido.getNome() + " removido",
                        idDispositivo, utilizadorId,
                        dispositivoRemovido.getDivisao().getNome());
                
                return dispositivoRemovido;
            }
            catch (DispositivoNaoEncontradoException e)
            {
                // Continuar a procurar
            }
        }
        
        throw new DispositivoNaoEncontradoException(idDispositivo);
    }
    
    /**
     * Liga um dispositivo com verificação de permissões.
     */
    public void ligarDispositivo(String idDispositivo, String utilizadorId)
            throws DispositivoNaoEncontradoException, UtilizadorNaoEncontradoException,
                  PermissaoNegadaException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        DispositivoInteligente dispositivo = encontrarDispositivo(idDispositivo);
        
        // Verificar permissões
        if (!utilizador.temPermissoes("ligar_dispositivo"))
        {
            throw new PermissaoNegadaException(utilizador.getTipo(),
                                        "ligar_dispositivo", dispositivo.getNome());
        }
        
        dispositivo.ligarRemotamente();
        
        registarAcaoComUtilizador(TipoAcao.LIGAR_DISPOSITIVO,
                        "Dispositivo " + dispositivo.getNome() + " ligado",
                        idDispositivo, utilizadorId,
                        dispositivo.getDivisao().getNome());
    }                          
    
    /**
     * Ativa um modo especial com verificação de permissões.
     */
    public void ativarModo(ModoCasa modo, String utilizadorId)
            throws UtilizadorNaoEncontradoException, PermissaoNegadaException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        
        // Verificar permissões
        if (!utilizador.temPermissoes("ativar_modo"))
        {
            throw new PermissaoNegadaException(utilizador.getTipo(),
                                        "ativar_modo");
        }
        
        this.modoAtual = modo;
        
        // Ajustar todos os dispositivos para o novo modo
        for (Divisao divisao : divisoes)
        {
            for (DispositivoInteligente dispositivo : divisao.getDispositivos())
            {
                dispositivo.ajustarParaModoCasa(modo);
            }
        }        
        
        registarAcaoComUtilizador(TipoAcao.ATIVAR_MODO,
                        "Modo " + modo.getDescricao() + " ativado",
                        null, utilizadorId, null);
    }
    
    /**
     * Simula funcionamento com registo de utilizador.
     */
    public void simularFuncionamento(double horas, String utilizadorId)
            throws UtilizadorNaoEncontradoException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        
        System.out.println("\n=== Simulação de funcionamento (" + horas + " horas) ===");
        System.out.println("Solicitado por: " + utilizador.getNome());
        
        for (Divisao divisao : divisoes)
        {
            for (DispositivoInteligente dispositivo : divisao.getDispositivos())
            {
                dispositivo.executarAcao();
                dispositivo.atualizarParametros();
                dispositivo.ajustarParaModoCasa(modoAtual);
                
                double consumo = dispositivo.calcularConsumo(horas);
                consumoTotalAcumulado += consumo;
               
                System.out.printf("%s - Consumo: %.3f kWh%n", dispositivo.getNome(), consumo);
            }
        }
        
        registarAcaoComUtilizador(TipoAcao.SIMULAR_FUNCIONAMENTO,
            String.format("Simulação de %.1f horas completada", horas),
            null, utilizadorId, null);
    }
    
    
    // ========= MÉTODOS AUXILIARES ===========
    
    private Divisao encontrarDivisao(DivisaoCasa tipoDivisao)
            throws DivisaoNaoEncontradaException
    {
        return divisoes.stream()
              .filter(d -> d.getTipoDivisao() == tipoDivisao)
              .findFirst()
              .orElseThrow(() -> new DivisaoNaoEncontradaException(tipoDivisao.getNome()));
    }
    
    private Utilizador encontrarUtilizador(String utilizadorId)
            throws UtilizadorNaoEncontradoException
    {
        Utilizador utilizador = utilizadores.get(utilizadorId);
        if (utilizador == null || !utilizador.isAtivo())
        {
            throw new UtilizadorNaoEncontradoException(utilizadorId);
        }
        return utilizador;
    }
    
    private DispositivoInteligente encontrarDispositivo(String idDispositivo)
            throws DispositivoNaoEncontradoException
    {
        for (Divisao divisao : divisoes)
        {
            for (DispositivoInteligente dispositivo : divisao.getDispositivos())
            {
                if (dispositivo.getId().equals(idDispositivo))
                {
                    return dispositivo;
                }
            }
        }
        
        throw new DispositivoNaoEncontradoException(idDispositivo);
    }
    
    private void registarAcaoComUtilizador(TipoAcao tipo, String descricao,
                                          String dispositivoId, String utilizadorId,
                                          String divisao)
    {
        try
        {
            Utilizador utilizador = encontrarUtilizador(utilizadorId);
            
            // Registar na ação global
            registarAcaoGlobal(tipo, descricao, dispositivoId, utilizadorId, divisao);
            
            // Registar no histórico do utilizador
            utilizador.registarAcao(tipo.name(), descricao, dispositivoId);
        }
        catch (UtilizadorNaoEncontradoException e)
        {
            // Registar ação sem utilizador
            registarAcaoGlobal(tipo, descricao + " (utilizador não encontrado)",
                               dispositivoId, null, divisao);
        }
    }        
    
    private void registarAcaoGlobal(TipoAcao tipo, String descricao,
                                   String dispositivoId, String utilizadorId,
                                   String divisao)
    {
        RegistoAcao registo = new RegistoAcao(tipo, descricao, dispositivoId,
                                              utilizadorId, divisao);
        
        registosGlobais.add(registo);
        
        // Limitar histórico global
        if (registosGlobais.size() > 5000)
        {
            registosGlobais.remove(0);
        }
    }
    
    // ======= MÉTODOS PÚBLICOS (sem utilizador, para compatibilidade) =========
    
    public void adicionarDispositivo(DispositivoInteligente dispositivo, DivisaoCasa tipoDivisao)
            throws DivisaoNaoEncontradaException
    {
        try
        {
            // Usa o primeiro administrador encontrado
            String adminId = utilizadores.values().stream()
                .filter(u -> u.getTipo() == TipoUtilizador.ADMINISTRADOR)
                .findFirst()
                .map(Utilizador::getId)
                .orElseThrow(() -> new IllegalStateException("Nenhum administrador encontrado"));
            
            adicionarDispositivo(dispositivo, tipoDivisao, adminId);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }
    
    public DispositivoInteligente removerDispositivo(String idDispositivo)
            throws DispositivoNaoEncontradoException
    {
        try
        {
            String adminId = utilizadores.values().stream()
                .filter(u -> u.getTipo() == TipoUtilizador.ADMINISTRADOR)
                .findFirst()
                .map(Utilizador::getId)
                .orElseThrow(() -> new IllegalStateException("Nenhum administrador encontrado"));
            
            return removerDispositivo(idDispositivo, adminId);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }
    
    public void ativarModo(ModoCasa modo)
    {
        try
        {
            String adminId = utilizadores.values().stream()
                .filter(u -> u.getTipo() == TipoUtilizador.ADMINISTRADOR)
                .findFirst()
                .map(Utilizador::getId)
                .orElseThrow(() -> new IllegalStateException("Nenhum administrador encontrado"));
            
            ativarModo(modo, adminId);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }
    
    public void simularFuncionamento(double horas)
    {
        try
        {
            String adminId = utilizadores.values().stream()
                .filter(u -> u.getTipo() == TipoUtilizador.ADMINISTRADOR)
                .findFirst()
                .map(Utilizador::getId)
                .orElseThrow(() -> new IllegalStateException("Nenhum administrador encontrado"));
            
            simularFuncionamento(horas, adminId);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }
    
    // =========== MÉTODOS DE CONSULTA ==============
    
    /**
     * Obtém estatísticas de uso por utilizador.
     */
    public String obterEstatisticasUtilizadores()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ESTATÍSTICAS DE UTILIZADORES ===\n");
        
        for (Utilizador utilizador : utilizadores.values())
        {
            sb.append("\n").append(utilizador.obterEstatisticas()).append("\n");
        }
        
        return sb.toString();
    }
    
    /**
     * Obtém o histórico de ações de um utilizador específico.
     */
    public List<RegistoAcao> obterHistoricoUtilizador(String utilizadorId)
            throws UtilizadorNaoEncontradoException
    {
        Utilizador utilizador = encontrarUtilizador(utilizadorId);
        return utilizador.getHistoricoAcoes();
    }
    
    /**
     * Obtém as últimas ações globais.
     */
    public List<RegistoAcao> obterUltimasAcoesGlobais(int quantidade)
    {
        int inicio = Math.max(0, registosGlobais.size() - quantidade);
        return new ArrayList<>(registosGlobais.subList(inicio, registosGlobais.size())); 
    }
    
    /**
     * Procura ações por tipo e período.
     */
    public List<RegistoAcao> procurarAcoes(TipoAcao tipo, java.time.LocalDate dataInicio,
                                           java.time.LocalDate dataFim)
    {
        return registosGlobais.stream()
            .filter(a -> a.getTipoAcao() == tipo)
            .filter(a -> {
                java.time.LocalDate dataAcao = a.getDataHora().toLocalDate();
                return !dataAcao.isBefore(dataInicio) && !dataAcao.isAfter(dataFim);
            })
            .collect(Collectors.toList());
    }
    
    // ======= MÉTODOS HERDADOS ========
    
    public void adicionarDivisao(Divisao divisao)
    {
        divisoes.add(divisao);
    }
    
    
    public Divisao removerDivisao(DivisaoCasa tipoDivisao)
            throws DivisaoNaoEncontradaException
    {
        for (Divisao divisao : divisoes)
        {
            if (divisao.getTipoDivisao() == tipoDivisao)
            {
               divisoes.remove(divisao);
               return divisao;
            }
        }
        throw new DivisaoNaoEncontradaException(tipoDivisao.getNome());
    }
    
    public List<DispositivoInteligente> procurarDispositivosPorTipo(TipoDispositivo tipo)
    {
        return divisoes.stream()
            .flatMap(d -> d.getDispositivos().stream())
            .filter(d -> d.getTipo() == tipo)
            .collect(Collectors.toList());
    }
    
    public List<DispositivoInteligente> procurarDispositivosPorConsumo(double consumoMinimo)
    {
        return divisoes.stream()
            .flatMap(d -> d.getDispositivos().stream())
            .filter(d -> d.getConsumoAcumulado() == consumoMinimo)
            .collect(Collectors.toList());
    }
    
    public List<DispositivoInteligente> procurarDispositivosPorEstado(EstadoDispositivo estado)
    {
        return divisoes.stream()
            .flatMap(d -> d.getDispositivos().stream())
            .filter(d -> d.getEstado() == estado)
            .collect(Collectors.toList());
    }
    
    public List<DispositivoInteligente> procurarDispositivosPorDivisao(DivisaoCasa tipoDivisao)
    {
        return divisoes.stream()
            .filter(d -> d.getTipoDivisao() == tipoDivisao)
            .flatMap(d -> d.getDispositivos().stream())
            .collect(Collectors.toList());
    }
    
    public double calcularConsumoTotal()
    {
        return divisoes.stream()
           .mapToDouble(Divisao::getConsumoAcumulado)
           .sum();     
    }
    
    public String obterDetalhesDispositivos()
    {
        StringBuilder sb = new StringBuilder();
        
        sb.append("=== DETALHES DA CASA INTELIGENTE ===\n");
        
        sb.append("Morada: ").append(morada).append("\n");
        
        sb.append("Modo atual: ").append(modoAtual.getDescricao()).append("\n");
        
        sb.append("Utilizadores registados: ").append(utilizadores.size()).append("\n");
        
        sb.append("Utilizador atual: ").append(
            utilizadorAtual != null ? utilizadorAtual.getNome() : "Nenhum").append("\n");
        
        sb.append("Consumo total acumulado: ").append(String.format("%.3f", consumoTotalAcumulado))
          .append(" kWh\n\n");
        
        for (Divisao divisao : divisoes)
        {
            sb.append(divisao.toString()).append(":\n");
            for (DispositivoInteligente dispositivo : divisao.getDispositivos())
            {
                sb.append("  • ").append(dispositivo.obterEstado()).append("\n");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    
    // ============== GETTERS =============

    public String getMorada()
    {
        return morada;
    }

    public List<Divisao> getDivisoes()
    {
        return new ArrayList<>(divisoes);
    }

    public ModoCasa getModoAtual()
    {
        return modoAtual;
    }

    public List<RegistoAcao> getRegistosGlobais()
    {
        return new ArrayList<>(registosGlobais);
    }

    public Map<String, Utilizador> getUtilizadores()
    {
        return new HashMap<>(utilizadores);
    }

    public Map<String, PerfilUtilizador> getPerfisUtilizadores()
    {
        return new HashMap<>(perfisUtilizadores);
    }

    public double getConsumoTotalAcumulado()
    {
        return consumoTotalAcumulado;
    }

    public Utilizador getUtilizadorAtual()
    {
        return utilizadorAtual;
    }
    
    public int getNumeroDispositivos()
    {
        return divisoes.stream().mapToInt(d -> d.getDispositivos().size()).sum();
    }
    
}