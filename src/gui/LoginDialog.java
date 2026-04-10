package gui;

import logic.UserService;
import logic.BibliotecaService;
import javax.swing.*;
import java.awt.*;

/**
 * Fereastra de autentificare a utilizatorului.
 * Aceasta fereastra permite utilizatorului sa introduca un nume de utilizator
 * si o parola,
 * sa vada parola introdusa daca activeaza optiunea, si sa se autentifice pentru
 * a accesa aplicatia.
 */
public class LoginDialog extends JDialog {

    /**
     * Constructorul clasei LoginDialog.
     * Initializeaza fereastra de login, cu campurile pentru username, parola,
     * butonul de autentificare si checkbox-ul pentru vizualizarea parolei.
     * 
     * @param userService Obiect de tip UserService, folosit pentru autentificarea
     *                    utilizatorilor.
     */
    public LoginDialog(UserService userService) {
        setTitle("Autentificare");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setModal(true);

        // Crearea elementelor grafice: etichete, casete de text, butoane
        ImageIcon backgroundIcon = new ImageIcon(
                "C:/Users/Personal Computer/Desktop/Java Project/Carti/Book-Clip-Art-PNG-Free-File-Download.png");
        JLabel backgroundLabel = new JLabel(
                new ImageIcon(backgroundIcon.getImage().getScaledInstance(180, 210, Image.SCALE_SMOOTH)));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.setOpaque(false);

        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);
        usernameField.setMaximumSize(new Dimension(250, 25));
        passwordField.setMaximumSize(new Dimension(250, 25));

        JButton loginButton = new JButton("Autentificare");
        loginButton.setPreferredSize(new Dimension(150, 30));

        JCheckBox showPasswordCheckBox = new JCheckBox("Vezi parola");

        panel.add(Box.createVerticalGlue());
        panel.add(new JLabel("Utilizator:"));
        panel.add(usernameField);
        panel.add(new JLabel("Parola:"));
        panel.add(passwordField);
        panel.add(showPasswordCheckBox);
        panel.add(loginButton);
        panel.add(Box.createVerticalGlue());

        showPasswordCheckBox.addActionListener(e -> {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
        });

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (userService.autentifica(username, password) != null) {
                dispose();
                new MainFrame(new BibliotecaService()).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Date incorecte!");
            }
        });

        JPanel mainPanel = new JPanel(new BorderLayout(20, 0));
        mainPanel.add(panel, BorderLayout.WEST);
        mainPanel.add(backgroundLabel, BorderLayout.EAST);
        mainPanel.setOpaque(false);

        setContentPane(mainPanel);
    }
}
