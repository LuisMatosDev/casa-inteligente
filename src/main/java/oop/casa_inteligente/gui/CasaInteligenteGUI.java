package oop.casa_inteligente.gui;

import oop.casa_inteligente.gestao.CasaInteligente;
import oop.casa_inteligente.modelo.utilizadores.Utilizador;
import oop.casa_inteligente.enums.*;
import oop.casa_inteligente.excecoes.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Classe principal da interface gráfica.
 * Esta classe não está completamente implementada nem otimizada, existe apenas para efeito
 * de demonstração de uma possível interface gráfica de utilizador.
 * @author Luis Matos
 */
public class CasaInteligenteGUI extends JFrame
{
    private CasaInteligente casa;
    private JTabbedPane tabbedPane;
    
    // Painéis
    private JPanel painelLogin;
    private JPanel painelPrincipal;
    private JPanel painelDispositivos;
    private JPanel painelUtilizadores;
    private JPanel painelEstatisticas;
            
    // Componentes de login
    private JTextField campoEmail;
    private JPasswordField campoSenha;
    private JButton botaoLogin;
    private JLabel labelEstadoLogin;
    
    // Componentes principais
    private JLabel labelMorada;
    private JLabel labelModoAtual;
    private JComboBox<ModoCasa> comboModos;
    private JLabel labelUtilizadorAtual;
    
    public CasaInteligenteGUI()
    {
        inicializarInterface();
    }
    
    private void inicializarInterface()
    {
        setTitle("Sistema de Gestão de Casa Inteligente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Inicializar painéis
        criarPainelLogin();
        criarPainelPrincipal();
        
        // Mostrar painel de login inicialmente
        add(painelLogin, BorderLayout.CENTER);
        
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
    
    private void criarPainelLogin()
    {
        painelLogin = new JPanel(new GridLayout());
        painelLogin.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel titulo = new JLabel("Casa Inteligente - Login");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        painelLogin.add(titulo, gbc);
        
        // Email
        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        painelLogin.add(labelEmail, gbc);
        
        campoEmail = new JTextField(5);
        campoEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 1;
        painelLogin.add(campoEmail, gbc);
        
        // Senha
        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        painelLogin.add(labelSenha, gbc);
        
        campoSenha = new JPasswordField(5);
        campoSenha.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridx = 1;
        gbc.gridy = 2;
        painelLogin.add(campoSenha, gbc);
        
        // Botão de login
        botaoLogin = new JButton("Entrar");
        botaoLogin.setFont(new Font("Arial", Font.BOLD, 14));
        botaoLogin.addActionListener(this::efetuarLogin);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        painelLogin.add(botaoLogin, gbc);
        
         // Estado do login
        labelEstadoLogin = new JLabel(" ");
        labelEstadoLogin.setForeground(Color.RED);
        labelEstadoLogin.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 4;
        painelLogin.add(labelEstadoLogin, gbc);
        
        // Botão para criar casa demo
        JButton botaoDemo = new JButton("Usar Casa de Demonstração");
        botaoDemo.setFont(new Font("Arial", Font.PLAIN, 12));
        botaoDemo.addActionListener(e -> criarCasaDemonstracao());
        gbc.gridx = 0;
        gbc.gridy = 5;
        painelLogin.add(botaoDemo, gbc);
    }
    
    private void criarPainelPrincipal()
    {
        painelPrincipal = new JPanel(new BorderLayout());
        
        // Barra superior com informações
        JPanel barraSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barraSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        barraSuperior.setBackground(new Color(240, 240, 240));
        
        labelMorada = new JLabel("Morada: ");
        labelMorada.setFont(new Font("Arial", Font.BOLD, 14));
        barraSuperior.add(labelMorada);
        
        barraSuperior.add(Box.createHorizontalStrut(20));
        
        labelModoAtual = new JLabel("Modo: ");
        labelModoAtual.setFont(new Font("Arial", Font.PLAIN, 14));
        barraSuperior.add(labelModoAtual);
        
        comboModos = new JComboBox<>(ModoCasa.values());
        comboModos.addActionListener(e -> alterarModoCasa());
        barraSuperior.add(comboModos);
        
        barraSuperior.add(Box.createHorizontalStrut(20));
        
        labelUtilizadorAtual = new JLabel("Utilizador: ");
        labelUtilizadorAtual.setFont(new Font("Arial", Font.PLAIN, 14));
        barraSuperior.add(labelUtilizadorAtual);
        
        JButton botaoLogout = new JButton("Sair");
        botaoLogout.addActionListener(e -> fazerLogout());
        barraSuperior.add(botaoLogout);
        
        painelPrincipal.add(barraSuperior, BorderLayout.NORTH);
        
        // Painel com abas
        tabbedPane = new JTabbedPane();
        
        // Criar painéis das abas
        painelDispositivos = criarPainelDispositivos();
        painelUtilizadores = criarPainelUtilizadores();
        painelEstatisticas = criarPainelEstatisticas();
        
        tabbedPane.addTab("Dispositivos", painelDispositivos);
        tabbedPane.addTab("Utilizadores", painelUtilizadores);
        tabbedPane.addTab("Estatísticas", painelEstatisticas);
        
        painelPrincipal.add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel criarPainelDispositivos()
    {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Tabela de dispositivos
        String[] colunas = {"Nome", "Tipo", "Divisão", "Estado", "Consumo (kWh)"};
        Object[][] dados = {}; // Será preenchido dinamicamente
        
        JTable tabelaDispositivos = new JTable(dados, colunas);
        JScrollPane scrollPane = new JScrollPane(tabelaDispositivos);
        
        painel.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de ações
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton botaoAdicionar = new JButton("Adicionar Dispositivo");
        botaoAdicionar.addActionListener(this::adicionarDispositivo);
        
        JButton botaoRemover = new JButton("Remover Dispositivo");
        botaoRemover.addActionListener(this::removerDispositivo);
        
        JButton botaoLigar = new JButton("Ligar");
        botaoLigar.addActionListener(e -> controlarDispositivo(true));
        
        JButton botaoDesligar = new JButton("Desligar");
        botaoDesligar.addActionListener(e -> controlarDispositivo(false));
        
        JButton botaoSimular = new JButton("Simular 24h");
        botaoSimular.addActionListener(e -> simularFuncionamento(24));
        
        painelAcoes.add(botaoAdicionar);
        painelAcoes.add(botaoRemover);
        painelAcoes.add(botaoLigar);
        painelAcoes.add(botaoDesligar);
        painelAcoes.add(botaoSimular);
        
        painel.add(painelAcoes, BorderLayout.SOUTH);
        
        return painel;
    }
    
    private JPanel criarPainelUtilizadores()
    {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Tabela de utilizadores
        String[] colunas = {"Nome", "Email", "Tipo", "Último Acesso", "Estado"};
        Object[][] dados = {}; // Será preenchido dinamicamente
        
        JTable tabelaUtilizadores = new JTable(dados, colunas);
        JScrollPane scrollPane = new JScrollPane(tabelaUtilizadores);
        
        painel.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de ações
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton botaoAdicionar = new JButton("Adicionar Utilizador");
        botaoAdicionar.addActionListener(this::adicionarUtilizador);
        
        JButton botaoRemover = new JButton("Remover Utilizador");
        botaoRemover.addActionListener(this::removerUtilizador);
        
        JButton botaoEditar = new JButton("Editar Perfil");
        botaoEditar.addActionListener(this::editarPerfil);
        
        painelAcoes.add(botaoAdicionar);
        painelAcoes.add(botaoRemover);
        painelAcoes.add(botaoEditar);
        
        painel.add(painelAcoes, BorderLayout.SOUTH);
        
        return painel;
    }
    
    private JPanel criarPainelEstatisticas()
    {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Área de texto para estatísticas
        JTextArea areaEstatisticas = new JTextArea();
        areaEstatisticas.setEditable(false);
        areaEstatisticas.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(areaEstatisticas);
        
        painel.add(scrollPane, BorderLayout.CENTER);
        
        // Painel de atualização
        JPanel painelAtualizacao = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton botaoAtualizar = new JButton("Atualizar Estatísticas");
        botaoAtualizar.addActionListener(e -> atualizarEstatisticas(areaEstatisticas));
        
        JButton botaoRelatorio = new JButton("Gerar Relatório");
        botaoRelatorio.addActionListener(this::gerarRelatorio);
        
        painelAtualizacao.add(botaoAtualizar);
        painelAtualizacao.add(botaoRelatorio);
        
        painel.add(painelAtualizacao, BorderLayout.SOUTH);
        
        return painel;
    }
    
    private void efetuarLogin(ActionEvent e)
    {
        String email = campoEmail.getText().trim();
        String senha = new String(campoSenha.getPassword());
        
        if (email.isEmpty() || senha.isEmpty())
        {
            labelEstadoLogin.setText("Preencha todos os campos!");
            return;
        }
        
        try
        {
            if (casa == null)
            {
                // Criar nova casa se não existir
                casa = new CasaInteligente("Casa Nova - " + email);
                casa.registarUtilizador("Administrador", email, TipoUtilizador.ADMINISTRADOR);
            }
            
            Utilizador utilizador = casa.autenticarUtilizador(email);
            
            // Login bem sucedido
            labelEstadoLogin.setText("Login bem sucedido!");
            labelEstadoLogin.setForeground(Color.GREEN);
            
            // Atualizar interface
            atualizarInterfacePosLogin(utilizador);
            
        }
        catch (Exception ex)
        {
            labelEstadoLogin.setText("Erro: " + ex.getMessage());
            labelEstadoLogin.setForeground(Color.RED);
        }
    }
    
    private void criarCasaDemonstracao()
    {
        try 
        {
            casa = new CasaInteligente("Rua das Demonstrações, 123, Porto");
            
            // Criar utilizadores de demonstração
            casa.registarUtilizador("Administrador", "admin@demo.pt", TipoUtilizador.ADMINISTRADOR);
            casa.registarUtilizador("Maria Silva", "maria@demo.pt", TipoUtilizador.MORADOR);
            
            // Autenticar automaticamente
            Utilizador utilizador = casa.autenticarUtilizador("admin@demo.pt");
            
            // Preencher campos de login
            campoEmail.setText("admin@demo.pt");
            campoSenha.setText("demo123");
            
            labelEstadoLogin.setText("Casa de demonstração criada!");
            labelEstadoLogin.setForeground(Color.GREEN);
            
            // Atualizar interface
            atualizarInterfacePosLogin(utilizador);
            
        }
        catch (Exception ex)
        {
            labelEstadoLogin.setText("Erro ao criar demo: " + ex.getMessage());
            labelEstadoLogin.setForeground(Color.RED);
        }
    }
    
    private void atualizarInterfacePosLogin(Utilizador utilizador)
    {
        // Remover painel de login
        remove(painelLogin);
        
        // Adicionar painel principal
        add(painelPrincipal, BorderLayout.CENTER);
        
        // Atualizar informações
        labelMorada.setText("Morada: " + casa.getMorada());
        labelModoAtual.setText("Modo: " + casa.getModoAtual().getDescricao());
        labelUtilizadorAtual.setText("Utilizador: " + utilizador.getNome());
        
        // Atualizar combo box
        comboModos.setSelectedItem(casa.getModoAtual());
        
        // Atualizar a interface
        revalidate();
        repaint();
        
        // Mostrar mensagem de boas-vindas
        JOptionPane.showMessageDialog(this,
            "Bem-vindo, " + utilizador.getNome() + "!\n" +
            "Modo atual: " + casa.getModoAtual().getDescricao(),
            "Login Bem Sucedido",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void fazerLogout()
    {
        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem a certeza que deseja terminar a sessão?",
            "Confirmar Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION)
        {
            casa.terminarSessao();
            
            // Voltar ao painel de login
            remove(painelPrincipal);
            add(painelLogin, BorderLayout.CENTER);
            
            // Limpar campos
            campoEmail.setText("");
            campoSenha.setText("");
            labelEstadoLogin.setText(" ");
            
            revalidate();
            repaint();
        }
    }
    
    private void alterarModoCasa()
    {
        if (casa != null && casa.getUtilizadorAtual() != null)
        {
            try
            {
                ModoCasa modo = (ModoCasa) comboModos.getSelectedItem();
                casa.ativarModo(modo, casa.getUtilizadorAtual().getId());
                
                labelModoAtual.setText("Modo: " + modo.getDescricao());
                
                JOptionPane.showMessageDialog(this,
                    "Modo alterado para: " + modo.getDescricao(),
                    "Modo Alterado",
                    JOptionPane.INFORMATION_MESSAGE);
                
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                    "Erro ao alterar modo: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void adicionarDispositivo(ActionEvent e)
    {
        // Implementação simplificada
        JOptionPane.showMessageDialog(this,
            "Funcionalidade de adicionar dispositivo\n" +
            "seria implementada aqui com um formulário.",
            "Em Desenvolvimento",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void removerDispositivo(ActionEvent e)
    {
        // Implementação simplificada
        JOptionPane.showMessageDialog(this,
            "Funcionalidade de remover dispositivo\n" +
            "seria implementada aqui.",
            "Em Desenvolvimento",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void controlarDispositivo(boolean ligar)
    {
        // Implementação simplificada
        String acao = ligar ? "ligar" : "desligar";
        JOptionPane.showMessageDialog(this,
            "Funcionalidade para " + acao + " dispositivo\n" +
            "seria implementada aqui.",
            "Em Desenvolvimento",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void simularFuncionamento(int horas)
    {
        if (casa != null && casa.getUtilizadorAtual() != null)
        {
            try
            {
                casa.simularFuncionamento(horas, casa.getUtilizadorAtual().getId());
                
                double consumoTotal = casa.calcularConsumoTotal();
                
                JOptionPane.showMessageDialog(this,
                    String.format("Simulação de %d horas completada!\n" +
                                "Consumo total: %.3f kWh", horas, consumoTotal),
                    "Simulação Concluída",
                    JOptionPane.INFORMATION_MESSAGE);
                
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                    "Erro na simulação: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void adicionarUtilizador(ActionEvent e)
    {
        // Diálogo para adicionar utilizador
        JDialog dialog = new JDialog(this, "Adicionar Utilizador", true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(400, 250);
        
        JTextField campoNome = new JTextField();
        JTextField campoEmail = new JTextField();
        JComboBox<TipoUtilizador> comboTipo = new JComboBox<>(TipoUtilizador.values());
        
        dialog.add(new JLabel("Nome:"));
        dialog.add(campoNome);
        dialog.add(new JLabel("Email:"));
        dialog.add(campoEmail);
        dialog.add(new JLabel("Tipo:"));
        dialog.add(comboTipo);
        
        JButton botaoOK = new JButton("Adicionar");
        JButton botaoCancelar = new JButton("Cancelar");
        
        botaoOK.addActionListener(ev ->
        {
            try
            {
                String nome = campoNome.getText().trim();
                String email = campoEmail.getText().trim();
                TipoUtilizador tipo = (TipoUtilizador) comboTipo.getSelectedItem();
                
                if (nome.isEmpty() || email.isEmpty())
                {
                    JOptionPane.showMessageDialog(dialog,
                        "Preencha todos os campos!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                casa.registarUtilizador(nome, email, tipo);
                
                JOptionPane.showMessageDialog(dialog,
                    "Utilizador adicionado com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
                
                dialog.dispose();
                
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(dialog,
                    "Erro: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        botaoCancelar.addActionListener(ev -> dialog.dispose());
        
        JPanel painelBotoes = new JPanel();
        painelBotoes.add(botaoOK);
        painelBotoes.add(botaoCancelar);
        
        dialog.add(new JLabel()); // Espaçador
        dialog.add(painelBotoes);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void removerUtilizador(ActionEvent e)
    {
        // Implementação simplificada
        JOptionPane.showMessageDialog(this,
            "Funcionalidade de remover utilizador\n" +
            "seria implementada aqui.",
            "Em Desenvolvimento",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void editarPerfil(ActionEvent e)
    {
        // Implementação simplificada
        JOptionPane.showMessageDialog(this,
            "Funcionalidade de editar perfil\n" +
            "seria implementada aqui.",
            "Em Desenvolvimento",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void atualizarEstatisticas(JTextArea areaEstatisticas)
    {
        if (casa != null)
        {
            try
            {
                StringBuilder sb = new StringBuilder();
                sb.append("=== ESTATÍSTICAS DA CASA INTELIGENTE ===\n\n");
                sb.append("Morada: ").append(casa.getMorada()).append("\n");
                sb.append("Modo atual: ").append(casa.getModoAtual().getDescricao()).append("\n");
                sb.append("Utilizadores registados: ").append(casa.getUtilizadores().size()).append("\n");
                sb.append("Dispositivos instalados: ").append(casa.getNumeroDispositivos()).append("\n");
                sb.append("Divisões: ").append(casa.getDivisoes().size()).append("\n");
                sb.append(String.format("Consumo total acumulado: %.3f kWh%n%n", 
                    casa.getConsumoTotalAcumulado()));
                
                sb.append(casa.obterEstatisticasUtilizadores());
                
                areaEstatisticas.setText(sb.toString());
                
            }
            catch (Exception ex)
            {
                areaEstatisticas.setText("Erro ao carregar estatísticas: " + ex.getMessage());
            }
        }
    }
    
    private void gerarRelatorio(ActionEvent e)
    {
        if (casa != null)
        {
            try
            {
                String relatorio = casa.obterDetalhesDispositivos();
                
                JTextArea areaRelatorio = new JTextArea(relatorio, 20, 60);
                areaRelatorio.setEditable(false);
                areaRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 12));
                
                JScrollPane scrollRelatorio = new JScrollPane(areaRelatorio);
                
                JOptionPane.showMessageDialog(this, scrollRelatorio,
                    "Relatório da Casa",
                    JOptionPane.INFORMATION_MESSAGE);
                
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                    "Erro ao gerar relatório: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            try
            {
                // Configurar look and feel do sistema
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                
                CasaInteligenteGUI gui = new CasaInteligenteGUI();
                gui.setVisible(true);        
            }
            catch (Exception e)
            {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Erro ao inicializar a interface gráfica: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }

}
