import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaUrna tela = new TelaUrna();
            UrnaController controller = new UrnaController(tela);

            tela.setController(controller);
            tela.setVisible(true);
            tela.mostrarTelaInicial();
        });
    }
}