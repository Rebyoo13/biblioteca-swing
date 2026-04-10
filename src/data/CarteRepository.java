package data;

import model.Carte;
import java.util.ArrayList;
import java.util.List;

/**
 * Reprezinta un repository de carti, care stocheaza si ofera acces la o lista
 * de carti.
 * Permite adaugarea de carti si cautarea acestora dupa ISBN.
 */
public class CarteRepository {
    private List<Carte> carti;

    /**
     * Constructorul clasei CarteRepository.
     * Initializeaza lista de carti cu date predefinite.
     */
    public CarteRepository() {
        carti = new ArrayList<>();
        carti.add(new Carte("Strainul", "Albert Camus", 1942, "Gallimard", "9782070360024",
                "Roman existentialist despre absurdul vietii", 5));
        carti.add(new Carte("Moartea lui Ivan Ilici", "Lev Tolstoi", 1886, "Editura Univers", "9789731362749",
                "Nuvela despre confruntarea cu moartea si sensul vietii", 2));
        carti.add(new Carte("Harry Potter", "J.K. Rowling", 1997, "Bloomsbury", "9780747532743",
                "Aventurile unui vrajitor tanar intr-o lume magica", 8));
    }

    /**
     * Obtine toate cartile din repository.
     * 
     * @return Lista de carti.
     */
    public List<Carte> getAllCarti() {
        return carti;
    }

    /**
     * Cauta o carte dupa ISBN.
     * 
     * @param isbn ISBN-ul cartii.
     * @return Cartea corespunzatoare, sau null daca nu a fost gasita.
     */
    public Carte getCarteByISBN(String isbn) {
        for (Carte carte : carti) {
            if (carte.getISBN().equals(isbn)) {
                return carte;
            }
        }
        return null;
    }

    /**
     * Adauga o carte in repository.
     * 
     * @param carte Cartea de adaugat.
     */
    public void addCarte(Carte carte) {
        carti.add(carte);
    }
}
