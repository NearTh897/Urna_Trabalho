import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class Painel {
    private JPanel tela;
    private JTextField OLÁTextField;
    private JButton botãoButton;

    public JPanel getTela() {
        return tela;
    }

    public Painel() {
        tela.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                super.focusLost(e);
            }
        });
    }
}
