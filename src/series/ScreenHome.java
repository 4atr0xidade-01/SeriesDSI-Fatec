package series;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;

public class ScreenHome extends JFrame {

    private static final Color COR_FUNDO = new Color(5, 18, 32);
    private static final Color COR_PAINEL = new Color(10, 25, 43);
    private static final Color COR_BORDA = new Color(22, 53, 84);
    private static final Color COR_TEXTO = new Color(0, 168, 225);
    private static final Color COR_TEXTO_SUAVE = new Color(145, 182, 220);
    private static final Color COR_DESTAQUE = new Color(0, 168, 225);
    private static final Color COR_PRIMARIA = new Color(0, 168, 225);
    private static final Color COR_PRIMARIA_HOVER = new Color(31, 193, 247);
    private static final Color COR_ALERTA = new Color(194, 74, 105);
    private static final Color COR_ALERTA_HOVER = new Color(214, 91, 123);
    private static final Color COR_SECUNDARIA = new Color(19, 39, 64);
    private static final Color COR_SECUNDARIA_HOVER = new Color(28, 52, 82);
    private static final Color COR_LINHA_PAR = new Color(10, 25, 43);
    private static final Color COR_LINHA_IMPAR = new Color(13, 31, 53);
    private static final Color COR_SELECAO = new Color(18, 69, 104);
    private static final String[] COLUNAS = {"ID", "Nome", "Genero"};

    private final ArrayList<Serie> series = new ArrayList<>();

    private JTable tabelaSeries;
    private DefaultTableModel modeloTabela;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField campoBusca;
    private JLabel lblResumo;
    private JLabel lblRodape;

    public ScreenHome() {
        inicializarTela();
        construirInterface();
        carregarSeries();
        setVisible(true);
    }

    private void inicializarTela() {
        setTitle("Catalogo de Series");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 620);
        setMinimumSize(new Dimension(820, 520));
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout());
    }

    private void construirInterface() {
        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarPainelTabela(), BorderLayout.CENTER);
        add(criarRodape(), BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel();
        painel.setBackground(COR_PAINEL);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, COR_BORDA),
            new EmptyBorder(24, 24, 20, 24)
        ));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Catalogo de series");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblSubtitulo = new JLabel("Visualize, cadastre e exclua series");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubtitulo.setForeground(COR_TEXTO_SUAVE);
        lblSubtitulo.setBorder(new EmptyBorder(6, 0, 16, 0));

        JPanel linhaSuperior = new JPanel(new BorderLayout(12, 0));
        linhaSuperior.setOpaque(false);

        JLabel lblBusca = new JLabel("Buscar");
        lblBusca.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblBusca.setForeground(COR_DESTAQUE);
        lblBusca.setPreferredSize(new Dimension(60, 40));

        campoBusca = new JTextField();
        campoBusca.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campoBusca.setForeground(COR_TEXTO);
        campoBusca.setCaretColor(COR_TEXTO);
        campoBusca.setBackground(COR_PAINEL);
        campoBusca.setToolTipText("Buscar por nome ou genero");
        campoBusca.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        campoBusca.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrarTabela();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarTabela();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filtrarTabela();
            }
        });

        JPanel painelBusca = new JPanel(new BorderLayout(12, 0));
        painelBusca.setOpaque(false);
        painelBusca.add(lblBusca, BorderLayout.WEST);
        painelBusca.add(campoBusca, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acoes.setOpaque(false);

        JButton btnNovo = criarBotao("Nova serie", COR_PRIMARIA, COR_PRIMARIA_HOVER, Color.WHITE);
        JButton btnAtualizar = criarBotao("Atualizar", COR_SECUNDARIA, COR_SECUNDARIA_HOVER, COR_TEXTO);
        btnNovo.addActionListener(e -> abrirCadastro());
        btnAtualizar.addActionListener(e -> carregarSeries());

        acoes.add(btnAtualizar);
        acoes.add(btnNovo);

        linhaSuperior.add(painelBusca, BorderLayout.CENTER);
        linhaSuperior.add(acoes, BorderLayout.EAST);

        lblResumo = new JLabel("Carregando series...");
        lblResumo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblResumo.setForeground(COR_TEXTO_SUAVE);
        lblResumo.setBorder(new EmptyBorder(14, 0, 0, 0));

        painel.add(lblTitulo);
        painel.add(lblSubtitulo);
        painel.add(linhaSuperior);
        painel.add(lblResumo);
        return painel;
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(20, 24, 20, 24));

        modeloTabela = new DefaultTableModel(COLUNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaSeries = new JTable(modeloTabela);
        sorter = new TableRowSorter<>(modeloTabela);
        tabelaSeries.setRowSorter(sorter);
        estilizarTabela();

        JScrollPane scroll = new JScrollPane(tabelaSeries);
        scroll.setBorder(BorderFactory.createLineBorder(COR_BORDA, 1));
        scroll.getViewport().setBackground(COR_PAINEL);

        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    private void estilizarTabela() {
        JTableHeader header = tabelaSeries.getTableHeader();
        header.setReorderingAllowed(false);
        header.setBackground(new Color(8, 34, 58));
        header.setForeground(COR_TEXTO);
        header.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getWidth(), 36));

        tabelaSeries.setRowHeight(34);
        tabelaSeries.setShowVerticalLines(false);
        tabelaSeries.setGridColor(COR_BORDA);
        tabelaSeries.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaSeries.setForeground(COR_TEXTO);
        tabelaSeries.setBackground(COR_PAINEL);
        tabelaSeries.setSelectionBackground(COR_SELECAO);
        tabelaSeries.setSelectionForeground(COR_TEXTO);
        tabelaSeries.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaSeries.setFillsViewportHeight(true);

        tabelaSeries.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(column == 0 ? SwingConstants.CENTER : SwingConstants.LEFT);

                if (isSelected) {
                    setBackground(COR_SELECAO);
                    setForeground(COR_TEXTO);
                } else {
                    setBackground(row % 2 == 0 ? COR_LINHA_PAR : COR_LINHA_IMPAR);
                    setForeground(COR_TEXTO);
                }
                return this;
            }
        });

        int[] larguras = {80, 420, 420};
        for (int i = 0; i < larguras.length; i++) {
            tabelaSeries.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }
    }

    private JPanel criarRodape() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_PAINEL);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, COR_BORDA),
            new EmptyBorder(12, 24, 12, 24)
        ));

        lblRodape = new JLabel("Selecione uma serie para excluir.");
        lblRodape.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblRodape.setForeground(COR_TEXTO_SUAVE);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        acoes.setOpaque(false);

        JButton btnExcluir = criarBotao("Excluir selecionado", COR_ALERTA, COR_ALERTA_HOVER, Color.WHITE);
        btnExcluir.addActionListener(e -> excluirSelecionado());
        acoes.add(btnExcluir);

        painel.add(lblRodape, BorderLayout.WEST);
        painel.add(acoes, BorderLayout.EAST);
        return painel;
    }

    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corTexto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? corHover : corFundo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setForeground(corTexto);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 16, 10, 16));
        return btn;
    }

    public void carregarSeries() {
        series.clear();
        series.addAll(new Serie().listarSeries());

        modeloTabela.setRowCount(0);
        for (Serie serie : series) {
            modeloTabela.addRow(new Object[] {
                serie.getId(),
                serie.getNome(),
                serie.getGenero()
            });
        }

        filtrarTabela();
    }

    private void filtrarTabela() {
        String termo = campoBusca.getText().trim();

        if (termo.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(termo)));
        }

        int total = series.size();
        int exibidos = tabelaSeries.getRowCount();

        lblResumo.setText(total + " series cadastradas | " + exibidos + " em exibicao");
        lblRodape.setText("Selecione uma serie para excluir.");
        setTitle("Catalogo de Series | " + exibidos + " resultados");
    }

    private void abrirCadastro() {
        new ScreenCreate(this);
    }

    private void excluirSelecionado() {
        int linhaSelecionada = tabelaSeries.getSelectedRow();
        if (linhaSelecionada < 0) {
            JOptionPane.showMessageDialog(
                this,
                "Selecione uma serie antes de excluir.",
                "Nenhum item selecionado",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int linhaModelo = tabelaSeries.convertRowIndexToModel(linhaSelecionada);
        int id = (int) modeloTabela.getValueAt(linhaModelo, 0);
        String nome = (String) modeloTabela.getValueAt(linhaModelo, 1);

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Deseja excluir a serie \"" + nome + "\"?",
            "Confirmar exclusao",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        boolean sucesso = new Serie().excluir(id);
        if (!sucesso) {
            JOptionPane.showMessageDialog(
                this,
                "Nao foi possivel excluir a serie.",
                "Erro ao excluir",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Serie excluida com sucesso.",
            "Exclusao concluida",
            JOptionPane.INFORMATION_MESSAGE
        );
        carregarSeries();
    }
}
