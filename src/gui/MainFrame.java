package gui;

import logic.BibliotecaService;
import model.Carte;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Fereastra principala a aplicatiei, care afiseaza cartile din biblioteca si
 * permite
 * cautarea, vizualizarea detaliilor si imprumutarea acestora.
 */
public class MainFrame extends JFrame {
    private BibliotecaService bibliotecaService;
    private DefaultListModel<Carte> carteListModel;
    private JTextField searchFieldTitlu, searchFieldAutor, searchFieldAn, searchFieldEditura; // campuri pentru cautare

    /**
     * Constructorul clasei MainFrame.
     * Initializeaza fereastra principala si adauga componentele grafice: lista de
     * carti,
     * butoanele pentru detalii si imprumut, precum si panoul pentru cautare.
     * 
     * @param bibliotecaService Obiect de tip BibliotecaService, care gestioneaza
     *                          informatiile despre carti.
     */
    public MainFrame(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;

        setTitle("Biblioteca");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // apasand X, iesim din fereastra

        // Creaza un obiect DefaultListModel care va fi folosit pentru a stoca obiectele
        // de tipul Carte pe care le vrem afisate intr-o lista (JList)
        carteListModel = new DefaultListModel<>();
        updateBookList(); // populam modelul cu cartile din biblioteca

        JList<Carte> carteList = new JList<>(carteListModel);

        JButton buttonDetalii = new JButton("Vezi Detalii");
        JButton buttonImprumuta = new JButton("Imprumuta Carte");
        JButton buttonCauta = new JButton("Cautare");

        // campurile pentru cautare
        searchFieldTitlu = new JTextField(10);
        searchFieldAutor = new JTextField(10);
        searchFieldAn = new JTextField(4);
        searchFieldEditura = new JTextField(10);

        // Panelul pentru campurile de cautare
        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Titlu:"));
        searchPanel.add(searchFieldTitlu);
        searchPanel.add(new JLabel("Autor:"));
        searchPanel.add(searchFieldAutor);
        searchPanel.add(new JLabel("An:"));
        searchPanel.add(searchFieldAn);
        searchPanel.add(new JLabel("Editura:"));
        searchPanel.add(searchFieldEditura);
        searchPanel.add(buttonCauta);

        // butonul de cautare
        buttonCauta.addActionListener(e -> {
            String titlu = searchFieldTitlu.getText();
            String autor = searchFieldAutor.getText();
            String an = searchFieldAn.getText();
            String editura = searchFieldEditura.getText();

            // apelam metoda de cautare din BibliotecaService
            Carte[] cartiGasite = bibliotecaService.cautaCarti(titlu, autor, an, editura);
            updateBookList(cartiGasite); // actualizam lista cu rezultatele cautarii
        });

        // butonul de detalii
        buttonDetalii.addActionListener(e -> {
            int indexSelectat = carteList.getSelectedIndex();
            if (indexSelectat != -1) { // daca e diferit de -1, adica am selectat totusi o carte
                Carte carteSelectata = carteListModel.get(indexSelectat); // preluam cartea selectata
                JOptionPane.showMessageDialog(this,
                        "Titlu: " + carteSelectata.getTitlu() + "\n" +
                                "Autor: " + carteSelectata.getAutor() + "\n" +
                                "An Aparitie: " + carteSelectata.getAnAparitie() + "\n" +
                                "Editura: " + carteSelectata.getEditura() + "\n" +
                                "ISBN: " + carteSelectata.getISBN() + "\n" +
                                "Rezumat: " + carteSelectata.getRezumat() + "\n" +
                                "Disponibile: " + carteSelectata.getExemplareDisponibile());
            } else {
                JOptionPane.showMessageDialog(this, "Selectati o carte pentru detalii!");
            }
        });

        // butonul de imprumut
        buttonImprumuta.addActionListener(e -> {
            Carte carteSelectata = carteList.getSelectedValue(); // preluam cartea selectata
            if (carteSelectata != null) {
                try {
                    // apelam metoda de imprumut din BibliotecaService
                    boolean succes = bibliotecaService.imprumutaCarte(carteSelectata.getISBN());
                    if (succes) {
                        JOptionPane.showMessageDialog(this, "Carte imprumutata cu succes!");
                        updateBookList(); // actualizam lista dupa imprumut
                    }
                } catch (IllegalStateException ex) {
                    JOptionPane.showMessageDialog(this, "Nu mai sunt exemplare disponibile!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selectati o carte pentru a o imprumuta!");
            }
        });

        // Creare meniu principal
        JMenuBar menuBar = new JMenuBar();

        // Meniu "File"
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitMenuItem = new JMenuItem("Iesire");

        // Adaugarea unui accelerator (Alt+F4 pentru iesire)
        exitMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F4, InputEvent.ALT_DOWN_MASK));
        // se asociaza o combinatie de taste Alt+F4 cu actiunea de a inchide aplicatia

        exitMenuItem.addActionListener(e -> System.exit(0));
        // System.exit(0) inchide fereastra si opreste executia programului

        fileMenu.add(exitMenuItem);

        // Adaugam meniurile in meniuBar
        menuBar.add(fileMenu);

        // Setam meniuBar-ul la fereastra principala
        setJMenuBar(menuBar);

        // Creare meniu de context pentru JList
        JPopupMenu contextMenu = new JPopupMenu();
        JMenuItem imprumutaMenuItem = new JMenuItem("Imprumuta Carte");
        JMenuItem detaliiMenuItem = new JMenuItem("Vezi Detalii");

        imprumutaMenuItem.addActionListener(e -> {
            Carte carteSelectata = carteList.getSelectedValue();
            if (carteSelectata != null) {
                try {
                    boolean succes = bibliotecaService.imprumutaCarte(carteSelectata.getISBN());
                    if (succes) {
                        JOptionPane.showMessageDialog(this, "Carte imprumutata cu succes!");
                        updateBookList(); // actualizam lista dupa imprumut
                    }
                } catch (IllegalStateException ex) {
                    JOptionPane.showMessageDialog(this, "Nu mai sunt exemplare disponibile!");
                }
            }
        });

        detaliiMenuItem.addActionListener(e -> {
            int indexSelectat = carteList.getSelectedIndex();
            if (indexSelectat != -1) {
                Carte carteSelectata = carteListModel.get(indexSelectat);
                JOptionPane.showMessageDialog(this,
                        "Titlu: " + carteSelectata.getTitlu() + "\n" +
                                "Autor: " + carteSelectata.getAutor() + "\n" +
                                "An Aparitie: " + carteSelectata.getAnAparitie() + "\n" +
                                "Editura: " + carteSelectata.getEditura() + "\n" +
                                "ISBN: " + carteSelectata.getISBN() + "\n" +
                                "Rezumat: " + carteSelectata.getRezumat() + "\n" +
                                "Disponibile: " + carteSelectata.getExemplareDisponibile());
            } else {
                JOptionPane.showMessageDialog(this, "Selectati o carte pentru detalii!");
            }
        });

        contextMenu.add(imprumutaMenuItem);
        contextMenu.add(detaliiMenuItem);

        // Adaugarea unui MouseListener pentru a activa meniul de context la clic
        // dreapta
        carteList.addMouseListener(new MouseAdapter() {
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    contextMenu.show(carteList, e.getX(), e.getY()); // se afiseaza meniul de context
                }
            }

            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    contextMenu.show(carteList, e.getX(), e.getY()); // se afiseaza meniul de context
                }
            }
        });

        add(searchPanel, BorderLayout.NORTH); // Adaugam panoul de cautare in partea de sus
        add(new JScrollPane(carteList), BorderLayout.CENTER); // adaugam lista de carti intr-un JScrollPane
        JPanel buttonPanel = new JPanel(); // panoul pentru butoane
        buttonPanel.add(buttonDetalii);
        buttonPanel.add(buttonImprumuta);
        add(buttonPanel, BorderLayout.SOUTH); // adaugam panoul cu butoane in partea de jos
    }

    /**
     * Actualizeaza afisarea cu cartile din biblioteca.
     */
    private void updateBookList() {
        Carte[] carti = bibliotecaService.getCarti(); // obtinem cartile din serviciu
        carteListModel.clear(); // curatam lista existenta
        for (Carte carte : carti) {
            carteListModel.addElement(carte); // adaugam cartile noi in model
        }
    }

    /**
     * Actualizeaza afisarea cu cartile gasite in urma cautarii.
     * 
     * @param cartiGasite Array de carti gasite in urma cautarii.
     */
    private void updateBookList(Carte[] cartiGasite) {
        carteListModel.clear(); // curatam lista existenta
        for (Carte carte : cartiGasite) {
            carteListModel.addElement(carte); // adaugam cartile gasite la cautare
        }
    }
}
