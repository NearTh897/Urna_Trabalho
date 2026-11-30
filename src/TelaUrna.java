import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaUrna extends JFrame {
    private CardLayout cardLayout;
    private JPanel painelPrincipal;
    private UrnaController controller;

    // Componentes da tela de votação
    private JLabel lblCargo;
    private JTextField txtNumero;
    private JLabel lblNomeCandidato;
    private JLabel lblPartido;
    private JLabel lblFoto;

    // Fonte padrão da urna (sem serifa, limpa e legível)
    private final Font FONTE_TITULO = new Font("Arial", Font.BOLD, 24);
    private final Font FONTE_TEXTO = new Font("Arial", Font.PLAIN, 18);
    private final Font FONTE_NUMERO = new Font("Courier New", Font.BOLD, 40);

    public TelaUrna() {
        setTitle("Urna Cidadã - Simulador");
        setSize(500, 650); // Aumentei um pouco para caber as fotos e ficar mais imponente
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);

        painelPrincipal.add(criarPainelInicial(), "TELA_INICIAL");
        painelPrincipal.add(criarPainelVotacao(), "TELA_VOTACAO");
        painelPrincipal.add(criarPainelFim(), "TELA_FIM");

        setContentPane(painelPrincipal);
    }

    public void setController(UrnaController controller) {
        this.controller = controller;
    }

    public void mostrarTelaInicial() { cardLayout.show(painelPrincipal, "TELA_INICIAL"); }
    public void mostrarTelaFim() { cardLayout.show(painelPrincipal, "TELA_FIM"); }

    public void mostrarTelaVotacao(String cargo) {
        lblCargo.setText("SEU VOTO PARA " + cargo.toUpperCase());
        txtNumero.setText("");
        lblNomeCandidato.setText("");
        lblPartido.setText("");
        lblFoto.setIcon(null); // Limpa a foto do candidato anterior
        cardLayout.show(painelPrincipal, "TELA_VOTACAO");
        txtNumero.requestFocus(); // Foca no campo de digitar
    }

    // --- CONSTRUÇÃO DAS TELAS ---

    private JPanel criarPainelInicial() {
        JPanel painel = new JPanel(new GridLayout(4, 1, 10, 10));
        painel.setBorder(new EmptyBorder(80, 50, 80, 50));
        painel.setBackground(new Color(240, 240, 240)); // Fundo cinza claro de urna

        JLabel titulo = new JLabel("URNA CIDADÃ", SwingConstants.CENTER);
        titulo.setFont(FONTE_TITULO);
        titulo.setForeground(new Color(0, 50, 150)); // Azul escuro

        JButton btnIniciar = new JButton("INICIAR VOTAÇÃO");
        btnIniciar.setFont(FONTE_TEXTO);
        btnIniciar.addActionListener(e -> controller.iniciarVotacao());

        JButton btnSobre = new JButton("SOBRE A URNA");
        btnSobre.setFont(FONTE_TEXTO);
        btnSobre.addActionListener(e -> mostrarSobre());

        painel.add(titulo);
        painel.add(btnIniciar);
        painel.add(btnSobre);
        return painel;
    }

    private JPanel criarPainelVotacao() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(new Color(240, 240, 240));
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Topo: Cargo
        lblCargo = new JLabel("", SwingConstants.CENTER);
        lblCargo.setFont(FONTE_TITULO);
        painel.add(lblCargo, BorderLayout.NORTH);

        // Centro: Número, Foto e Nome
        JPanel centro = new JPanel(new GridLayout(1, 2, 20, 0));
        centro.setBackground(new Color(240, 240, 240));

        // Esquerda: Campo de número e instruções
        JPanel esquerda = new JPanel(new BorderLayout());
        esquerda.setBackground(new Color(240, 240, 240));

        JLabel lblInstrucao = new JLabel("Digite o número:", SwingConstants.CENTER);
        lblInstrucao.setFont(FONTE_TEXTO);

        txtNumero = new JTextField();
        txtNumero.setHorizontalAlignment(JTextField.CENTER);
        txtNumero.setFont(FONTE_NUMERO);

        esquerda.add(lblInstrucao, BorderLayout.NORTH);
        esquerda.add(txtNumero, BorderLayout.CENTER);

        // Direita: Foto e informações do candidato
        JPanel direita = new JPanel(new GridLayout(3, 1));
        direita.setBackground(new Color(240, 240, 240));

        lblFoto = new JLabel("", SwingConstants.CENTER);
        lblNomeCandidato = new JLabel("", SwingConstants.CENTER);
        lblNomeCandidato.setFont(FONTE_TEXTO);
        lblPartido = new JLabel("", SwingConstants.CENTER);
        lblPartido.setFont(FONTE_TEXTO);

        direita.add(lblFoto);
        direita.add(lblNomeCandidato);
        direita.add(lblPartido);

        centro.add(esquerda);
        centro.add(direita);
        painel.add(centro, BorderLayout.CENTER);

        // Rodapé: Teclado e Confirmar
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.setBackground(new Color(240, 240, 240));

        JButton btnConfirmar = new JButton("CONFIRMA");
        btnConfirmar.setFont(FONTE_TEXTO);
        btnConfirmar.setBackground(new Color(50, 200, 50)); // Verde de urna
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.addActionListener(e -> validarEConfirmar());

        rodape.add(btnConfirmar, BorderLayout.CENTER);
        painel.add(rodape, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelFim() {
        JPanel painel = new JPanel(new GridLayout(4, 1, 10, 10));
        painel.setBackground(new Color(240, 240, 240));
        painel.setBorder(new EmptyBorder(100, 50, 100, 50));

        JLabel lblFim = new JLabel("FIM", SwingConstants.CENTER);
        lblFim.setFont(new Font("Arial", Font.BOLD, 60));

        JLabel lblObrigado = new JLabel("OBRIGADO POR EXERCER SEU DIREITO!", SwingConstants.CENTER);
        lblObrigado.setFont(FONTE_TEXTO);

        JButton btnSobre = new JButton("SOBRE A URNA");
        btnSobre.setFont(FONTE_TEXTO);
        btnSobre.addActionListener(e -> mostrarSobre());

        JButton btnProximo = new JButton("PRÓXIMO ELEITOR");
        btnProximo.setFont(FONTE_TEXTO);
        btnProximo.addActionListener(e -> controller.proximoEleitor());

        painel.add(lblFim);
        painel.add(lblObrigado);
        painel.add(btnSobre);
        painel.add(btnProximo);
        return painel;
    }

    // --- LÓGICA DA TELA ---

    private void validarEConfirmar() {
        String texto = txtNumero.getText().trim();
        if (texto.isEmpty()) return;

        try {
            int num = Integer.parseInt(texto);

            // Pergunta ao controller se o candidato existe para esse cargo
            Candidato c = controller.buscarCandidato(num);

            if (c != null) {
                // Se achou, mostra as informações e manda confirmar
                lblNomeCandidato.setText("Nome: " + c.nome);
                lblPartido.setText("Cargo: " + c.cargo);
                // Exemplo simples de imagem. Se tiver fotos, mude o caminho.
                // lblFoto.setIcon(new ImageIcon("src/fotos/" + c.numero + ".jpg"));

                // Pausa dramática de 1.5 segundos antes de avançar (Simula o processamento da urna)
                new Thread(() -> {
                    try { Thread.sleep(1500); } catch (InterruptedException ex) {}
                    SwingUtilities.invokeLater(() -> controller.confirmarVoto(num));
                }).start();

            } else {
                lblNomeCandidato.setText("VOTO NULO");
                lblPartido.setText("");
                // Também dá a pausa e avança
                new Thread(() -> {
                    try { Thread.sleep(1500); } catch (InterruptedException ex) {}
                    SwingUtilities.invokeLater(() -> controller.confirmarVoto(num));
                }).start();
            }
        } catch (NumberFormatException ex) {
            lblNomeCandidato.setText("Digite apenas números!");
        }
    }

    private void mostrarSobre() {
        String mensagem = "URNA CIDADÃ - SIMULADOR\n\n" +
                "Este é um projeto de extensão universitária desenvolvido em Java.\n\n" +
                "O objetivo é simular o funcionamento da urna eletrônica brasileira para fins educativos, " +
                "promovendo a literacia digital e eleitoral.\n\n" +
                "Desenvolvido por: Theo Argolo, Rafael Dantas e Guilherme Costa.";

        JOptionPane.showMessageDialog(this, mensagem, "Sobre a Urna", JOptionPane.INFORMATION_MESSAGE);
    }
}