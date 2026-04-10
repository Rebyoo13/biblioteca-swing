package main;

import gui.LoginDialog;
import logic.UserService;

import javax.swing.*;

/**
 * Clasa principala a aplicatiei care lanseaza fereastra de login.
 */
public class BibliotecaApp {

    /**
     * Functia principala care lanseaza aplicatia.
     * Creeaza o instanta a UserService si afiseaza fereastra de login.
     * 
     * @param args Argumentele liniei de comanda (neutilizate in acest caz).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { // ne asiguram ca blocul care creeaza si afiseaza fereastra de login va fi
                                           // executat pe thread-ul principal al aplicatiei
            UserService userService = new UserService();
            new LoginDialog(userService).setVisible(true);
        });
    }
}
