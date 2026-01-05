package oop.casa_inteligente.modelo.utilizadores;

import oop.casa_inteligente.enums.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe que representa o perfil personalizado de um utilizador.
 * Armazena configurações específicas e rotinas personalizadas.
 * @author Luis Matos
 */
public class PerfilUtilizador
{
    private final String utilizadorId;
    private Map<String, Object> configuracoes;
    private Map<DivisaoCasa, ConfiguracaoDivisao> configuracoesDivisao;
    private Map<ModoCasa, RotinaDiaria> rotinas;
    
    public PerfilUtilizador(String utilizadorId)
    {
        this.utilizadorId = utilizadorId;
        this.configuracoes = new HashMap<>();
        this.configuracoesDivisao = new HashMap<>();
        this.rotinas = new HashMap<>();
        
        inicializarConfiguracoesPadrao();
    }
    
    /**
     * Inicializa as configurações padrão do perfil.
     */
    private void inicializarConfiguracoesPadrao()
    {
        configuracoes.put("temperatura_preferida", 21.5);
        configuracoes.put("iluminacao_intensidade", 70);
        configuracoes.put("notificacoes_sonoras", true);
        configuracoes.put("notificacoes_push", true);
        configuracoes.put("idioma", "pt_PT");
        configuracoes.put("modo_escuro", false);
        configuracoes.put("poupanca_energetica", true);
    }
    
    /**
     * Define uma configuração específica.
     * @param chave Chave da configuração
     * @param valor Valor da configuração
     */
    public void definirConfiguracao(String chave, Object valor)
    {
        configuracoes.put(chave, valor);
    }
    
    /**
     * Obtém uma configuração específica.
     * @param chave Chave da configuração
     * @return Valor da configuração ou null se não existir
     */
    public Object obterConfiguracao(String chave)
    {
        return configuracoes.get(chave);
    }
    
    /**
     * Define a configuração para uma divisão específica.
     * @param divisao Divisão a configurar
     * @param config Configuração da divisão
     */
    public void definirConfiguracaoDivisao(DivisaoCasa divisao, ConfiguracaoDivisao config)
    {
        configuracoesDivisao.put(divisao, config);
    }
    
    /**
     * Obtém a configuração de uma divisão.
     * @param divisao Divisão a obter
     * @return Configuração da divisão
     */
    public ConfiguracaoDivisao obterConfiguracaoDivisao(DivisaoCasa divisao)
    {
        return configuracoesDivisao.getOrDefault(divisao, new ConfiguracaoDivisao());
    }
    
    /**
     * Adiciona uma rotina diária para um modo específico.
     * @param modo Modo da casa
     * @param rotina Rotina diária
     */
    public void adicionarRotina(ModoCasa modo, RotinaDiaria rotina)
    {
        rotinas.put(modo, rotina);
    }
    
    /**
     * Obtém a rotina para um modo específico.
     * @param modo Modo da casa
     * @return Rotina diária ou null se não existir
     */
    public RotinaDiaria obterRotina(ModoCasa modo)
    {
        return rotinas.get(modo);
    }
    
    // Classe interna para configuração de divisão
    public static class ConfiguracaoDivisao
    {
        private double temperatura;
        private int iluminacao;
        private boolean ventilacaoAtiva;
        
        public ConfiguracaoDivisao()
        {
            this.temperatura = 21.0;
            this.iluminacao = 70;
            this.ventilacaoAtiva = false;
        }
        
        // Getters e Setters
        public double getTemperatura()
        {
            return temperatura;
        }

        public void setTemperatura(double temperatura)
        {
            this.temperatura = temperatura;
        }

        public int getIluminacao()
        {
            return iluminacao;
        }

        public void setIluminacao(int iluminacao)
        {
            this.iluminacao = iluminacao;
        }

        public boolean isVentilacaoAtiva()
        {
            return ventilacaoAtiva;
        }

        public void setVentilacaoAtiva(boolean ventilacaoAtiva)
        {
            this.ventilacaoAtiva = ventilacaoAtiva;
        }
    }
    
    // Classe interna para rotina diária
    public static class RotinaDiaria
    {
        private Map<String, String> horarios;
        private Map<String, Boolean> dispositivosAutomaticos;
        
        public RotinaDiaria()
        {
            horarios = new HashMap<>();
            dispositivosAutomaticos = new HashMap<>();
        }
        
        public void definirHorario(String acao, String horario)
        {
            horarios.put(acao, horario);
        }
        
        public void definirDispositivosAutomaticos(String dispositivo, boolean automatico)
        {
            dispositivosAutomaticos.put(dispositivo, automatico);
        }
        
        public Map<String, String> getHorarios()
        {
            return new HashMap<>(horarios);
        }
        
        public Map<String, Boolean> getDispositivosAutomaticos()
        {
            return new HashMap<>(dispositivosAutomaticos);
        }
    }
}
