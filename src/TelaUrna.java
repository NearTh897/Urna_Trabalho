import javax.swing.*;
import java.awt.*;

public class TelaUrna extends JFrame {
    private CardLayout cardLayout;
    private JPanel painelPrincipal;
    private UrnaController controller;

    // Componentes da tela de votação
    private JLabel lblCargo;
    private JTextField txtNumero;
    private JLabel lblNomeCandidato;

    public TelaUrna() {
        setTitle("Urna Cidadã");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);

        // Cria os painéis e adiciona no CardLayout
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
        lblCargo.setText("CARGO: " + cargo.toUpperCase());
        txtNumero.setText("");
        lblNomeCandidato.setText("Digite o número...");
        cardLayout.show(painelPrincipal, "TELA_VOTACAO");
    }

    // --- CONSTRUÇÃO DAS TELAS ---

    private JPanel criarPainelInicial() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JButton btnIniciar = new JButton("INICIAR VOTAÇÃO");
        btnIniciar.addActionListener(e -> controller.iniciarVotacao());

        painel.add(new JLabel("URNA CIDADÃ", SwingConstants.CENTER));
        painel.add(btnIniciar);
        return painel;
    }

    private JPanel criarPainelVotacao() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        lblCargo = new JLabel("", SwingConstants.CENTER);
        painel.add(lblCargo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(3, 1));
        txtNumero = new JTextField();
        txtNumero.setHorizontalAlignment(JTextField.CENTER);
        lblNomeCandidato = new JLabel("", SwingConstants.CENTER);

        centro.add(txtNumero);
        centro.add(lblNomeCandidato);
        painel.add(centro, BorderLayout.CENTER);

        JButton btnConfirmar = new JButton("CONFIRMA");
        btnConfirmar.addActionListener(e -> {
            try {
                int num = Integer.parseInt(txtNumero.getText());
                Candidato c = controller.buscarCandidato(num);
                if (c != null) {
                    // Se achou o candidato, confirma o voto
                    controller.confirmarVoto(num);
                } else {
                    lblNomeCandidato.setText("VOTO NULO");
                }
            } catch (NumberFormatException ex) {
                lblNomeCandidato.setText("Digite apenas números!");
            }
        });
        painel.add(btnConfirmar, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarPainelFim() {
        JPanel painel = new JPanel(new GridLayout(3, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(100, 50, 100, 50));

        JButton btnProximo = new JButton("PRÓXIMO ELEITOR");
        btnProximo.addActionListener(e -> controller.proximoEleitor());

        painel.add(new JLabel("FIM", SwingConstants.CENTER));
        painel.add(new JLabel("OBRIGADO!", SwingConstants.CENTER));
        painel.add(btnProximo);
        return painel;
    }
}