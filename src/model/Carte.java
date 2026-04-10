package model;

/**
 * Reprezinta o carte din biblioteca. Clasa contine informatii despre titlu,
 * autor,
 * an de aparitie, editura, ISBN, rezumat si numarul de exemplare disponibile.
 * Permite gestionarea imprumuturilor de carti prin decrementarea exemplarelor
 * disponibile.
 */
public class Carte {
    private String titlu;
    private String autor;
    private int anAparitie;
    private String editura;
    private String ISBN;
    private String rezumat;
    private int exemplareDisponibile;

    /**
     * Constructorul clasei Carte.
     * 
     * @param titlu                Titlul cartii.
     * @param autor                Autorul cartii.
     * @param anAparitie           Anul aparitiei cartii.
     * @param editura              Editura care a publicat cartea.
     * @param ISBN                 Codul ISBN al cartii.
     * @param rezumat              Rezumatul cartii.
     * @param exemplareDisponibile Numarul de exemplare disponibile.
     */
    public Carte(String titlu, String autor, int anAparitie, String editura, String ISBN, String rezumat,
            int exemplareDisponibile) {
        this.titlu = titlu;
        this.autor = autor;
        this.anAparitie = anAparitie;
        this.editura = editura;
        this.ISBN = ISBN;
        this.rezumat = rezumat;
        this.exemplareDisponibile = exemplareDisponibile;
    }

    public String getTitlu() {
        return titlu;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnAparitie() {
        return anAparitie;
    }

    public String getEditura() {
        return editura;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getRezumat() {
        return rezumat;
    }

    public int getExemplareDisponibile() {
        return exemplareDisponibile;
    }

    /**
     * Imprumuta o carte, decrementand numarul de exemplare disponibile.
     * Daca nu mai exista exemplare disponibile, arunca o exceptie.
     */
    public void imprumutaCarte() {
        if (exemplareDisponibile > 0) {
            exemplareDisponibile--;
        } else {
            throw new IllegalStateException("Nu mai sunt exemplare disponibile!");
        }
    }

    /**
     * Returneaza o reprezentare sub forma de sir a obiectului Carte.
     * 
     * @return Reprezentarea sub forma de sir a cartii.
     */
    public String toString() {
        return titlu + " - " + autor + " (" + anAparitie + ")";
    }
}
