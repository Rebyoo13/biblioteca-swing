package logic;

import data.CarteRepository;
import model.Carte;
import java.util.ArrayList;
import java.util.List;

/**
 * Serviciul care gestioneaza logica aplicatiei pentru operatii cu carti, cum ar
 * fi
 * imprumutarea cartilor si cautarea acestora dupa diverse criterii.
 */
public class BibliotecaService {
    private CarteRepository carteRepository;

    /**
     * Constructorul clasei BibliotecaService.
     * Initializeaza repository-ul de carti.
     */
    public BibliotecaService() {
        carteRepository = new CarteRepository();
    }

    /**
     * Obtine toate cartile din biblioteca.
     * 
     * @return Tablou de carti.
     */
    public Carte[] getCarti() {
        return carteRepository.getAllCarti().toArray(new Carte[0]);
    }

    /**
     * Imprumuta o carte dupa ISBN.
     * 
     * @param ISBN ISBN-ul cartii de imprumutat.
     * @return true daca imprumutul a avut succes, false daca nu a fost gasita
     *         cartea sau nu mai sunt exemplare disponibile.
     */
    public boolean imprumutaCarte(String ISBN) {
        Carte carte = carteRepository.getCarteByISBN(ISBN);
        if (carte != null) {
            if (carte.getExemplareDisponibile() > 0) {
                carte.imprumutaCarte();
                return true;
            } else {
                throw new IllegalStateException("Nu mai sunt exemplare disponibile!");
            }
        }
        return false;
    }

    /**
     * Cauta cartile care se potrivesc cu criteriile date.
     * 
     * @param titlu   Titlul cartii.
     * @param autor   Autorul cartii.
     * @param an      Anul aparitiei cartii.
     * @param editura Editura cartii.
     * @return Tablou de carti care se potrivesc cu criteriile.
     */
    public Carte[] cautaCarti(String titlu, String autor, String an, String editura) {
        List<Carte> cartiGasite = new ArrayList<>();

        for (Carte carte : carteRepository.getAllCarti()) {
            boolean potrivit = true;
            if (!titlu.isEmpty() && !carte.getTitlu().toLowerCase().contains(titlu.toLowerCase())) {
                potrivit = false;
            }
            if (!autor.isEmpty() && !carte.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                potrivit = false;
            }
            if (!an.isEmpty() && !String.valueOf(carte.getAnAparitie()).equals(an)) {
                potrivit = false;
            }
            if (!editura.isEmpty() && !carte.getEditura().toLowerCase().contains(editura.toLowerCase())) {
                potrivit = false;
            }

            if (potrivit) {
                cartiGasite.add(carte);
            }
        }

        return cartiGasite.toArray(new Carte[0]);
    }
}
