package series;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class ScreenCreate extends JDialog {

    private static final Color COR_FUNDO = new Color(5, 18, 32);
    private static final Color COR_CARD = new Color(10, 25, 43);
    private static final Color COR_BORDA = new Color(22, 53, 84);
    private static final Color COR_TEXTO = new Color(240, 247, 255);
    private static final Color COR_TEXTO_SUAVE = new Color(145, 182, 220);
    private static final Color COR_PRIMARIA = new Color(0, 168, 225);
    private static final Color COR_PRIMARIA_HOVER = new Color(31, 193, 247);
    private static final Color COR_SECUNDARIA = new Color(19, 39, 64);
    private static final Color COR_SECUNDARIA_HOVER = new Color(28, 52, 82);
    private static final Color COR_ERRO = new Color(194, 74, 105);

    private final ScreenHome screenHome;

    private JTextField campoNome;
    private JTextField campoGenero;

    public ScreenCreate(ScreenHome parent) {
        super(parent, "Nova serie", true);
        this.screenHome = parent;
        inicializarTela();
        construirInterface();
        setVisible(true);
    }

    private void inicializarTela() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(460, 560);
        setResizable(false);
        setLocationRelativeTo(screenHome);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout());
    }

    private void construirInterface() {
        add(criarCabecalho(), BorderLayout.NORTH);
        add(criarConteudo(), BorderLayout.CENTER);
        add(criarRodape(), BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel painel = new JPanel();
        painel.setBackground(COR_CARD);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, COR_BORDA),
            new EmptyBorder(22, 26, 22, 26)
        ));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        JLabel lblTitulo = new JLabel("Cadastrar nova serie");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 26));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblSubtitulo = new JLabel("Preencha os dados principais para incluir a serie no catalogo.");
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubtitulo.setForeground(COR_TEXTO_SUAVE);
        lblSubtitulo.setBorder(new EmptyBorder(8, 0, 0, 0));

        painel.add(lblTitulo);
        painel.add(lblSubtitulo);
        return painel;
    }

    private JPanel criarConteudo() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(22, 24, 22, 24));
        painel.add(criarPainelFormulario());
        return painel;
    }

    private JPanel criarPainelFormulario() {
        JPanel painel = new JPanel();
        painel.setBackground(COR_CARD);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(22, 22, 22, 22)
        ));
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        painel.add(criarLabel("Nome da serie"));
        campoNome = criarCampo("Ex: The Boys");
        painel.add(campoNome);
        painel.add(Box.createVerticalStrut(14));

        painel.add(criarLabel("Genero"));
        campoGenero = criarCampo("Ex: Acao, Drama, Ficcao cientifica");
        painel.add(campoGenero);
        painel.add(Box.createVerticalStrut(10));

        JLabel dica = new JLabel("Informe o genero principal ou uma combinacao curta de generos.");
        dica.setForeground(COR_TEXTO_SUAVE);
        dica.setFont(new Font("SansSerif", Font.PLAIN, 12));
        painel.add(dica);
        painel.add(Box.createVerticalGlue());
        return painel;
    }

    private JPanel criarRodape() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        painel.setBackground(COR_CARD);
        painel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, COR_BORDA),
            new EmptyBorder(14, 24, 14, 24)
        ));

        JButton btnCancelar = criarBotao("Cancelar", COR_SECUNDARIA, COR_SECUNDARIA_HOVER, COR_TEXTO);
        JButton btnSalvar = criarBotao("Salvar serie", COR_PRIMARIA, COR_PRIMARIA_HOVER, Color.WHITE);

        btnCancelar.addActionListener(e -> dispose());
        btnSalvar.addActionListener(e -> salvar());
        getRootPane().setDefaultButton(btnSalvar);

        painel.add(btnCancelar);
        painel.add(btnSalvar);
        return painel;
    }

    private void salvar() {
        resetarBordas();

        String nome = campoNome.getText().trim();
        String genero = campoGenero.getText().trim();

        boolean valido = true;
        if (nome.isEmpty()) {
            marcarErro(campoNome);
            valido = false;
        }
        if (genero.isEmpty()) {
            marcarErro(campoGenero);
            valido = false;
        }

        if (!valido) {
            JOptionPane.showMessageDialog(
                this,
                "Preencha os campos destacados antes de salvar.",
                "Cadastro incompleto",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Serie serie = new Serie();
        boolean sucesso = serie.criar(nome, genero);

        if (!sucesso) {
            JOptionPane.showMessageDialog(
                this,
                "Nao foi possivel salvar a serie. Verifique a conexao com o banco.",
                "Erro ao salvar",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Serie \"" + nome + "\" cadastrada com sucesso.",
            "Cadastro concluido",
            JOptionPane.INFORMATION_MESSAGE
        );

        screenHome.carregarSeries();
        dispose();
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(COR_TEXTO_SUAVE);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setBorder(new EmptyBorder(0, 0, 6, 0));
        return label;
    }

    private JTextField criarCampo(String placeholder) {
        JTextField campo = new JTextField();
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        campo.setPreferredSize(new Dimension(0, 42));
        campo.setBackground(COR_CARD);
        campo.setForeground(COR_TEXTO);
        campo.setCaretColor(COR_TEXTO);
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.setToolTipText(placeholder);
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        return campo;
    }

    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corTexto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? corHover : corFundo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setForeground(corTexto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 18, 10, 18));
        return btn;
    }

    private void marcarErro(JTextField campo) {
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_ERRO, 2),
            new EmptyBorder(9, 11, 9, 11)
        ));
    }

    private void resetarBordas() {
        JTextField[] campos = {campoNome, campoGenero};
        for (JTextField campo : campos) {
            campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_BORDA, 1),
                new EmptyBorder(10, 12, 10, 12)
            ));
        }
    }
}
