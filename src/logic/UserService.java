package logic;

import data.UserRepository;
import model.User;

/**
 * Serviciul care gestioneaza logica aplicatiei legata de utilizatori.
 * Aceasta clasa ofera functionalitati pentru autentificarea utilizatorilor.
 */
public class UserService {
    private UserRepository userRepository;

    /**
     * Constructorul clasei UserService.
     * Initializeaza repository-ul de utilizatori, care va gestiona datele despre
     * utilizatori.
     */
    public UserService() {
        userRepository = new UserRepository();
    }

    /**
     * Autentifica un utilizator in aplicatie, verificand daca numele de utilizator
     * si parola
     * corespund cu cele stocate in repository.
     * 
     * @param username Numele de utilizator.
     * @param password Parola utilizatorului.
     * @return Obiectul User daca autentificarea a avut succes, sau null daca nu a
     *         fost gasit niciun utilizator
     *         care sa corespunda cu datele de autentificare.
     */
    public User autentifica(String username, String password) {
        // Apelam metoda din UserRepository pentru a valida utilizatorul
        return userRepository.getUserByUsernameAndPassword(username, password);
    }
}
