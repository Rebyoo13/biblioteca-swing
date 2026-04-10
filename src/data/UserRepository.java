package data;

import model.User;
import java.util.ArrayList;
import java.util.List;

/**
 * Reprezinta un repository de utilizatori, care stocheaza si ofera acces la o
 * lista de utilizatori.
 * Permite cautarea unui utilizator dupa username si parola.
 */
public class UserRepository {
    private List<User> users;

    /**
     * Constructorul clasei UserRepository.
     * Initializeaza lista de utilizatori cu date predefinite.
     */
    public UserRepository() {
        users = new ArrayList<>();
        users.add(new User("Rebeca", "1234"));
    }

    /**
     * Obtine toti utilizatorii din repository.
     * 
     * @return Lista de utilizatori.
     */
    public List<User> getAllUsers() {
        return users;
    }

    /**
     * Cauta un utilizator dupa username si parola.
     * 
     * @param username Numele de utilizator.
     * @param password Parola utilizatorului.
     * @return Utilizatorul corespunzator, sau null daca nu a fost gasit.
     */
    public User getUserByUsernameAndPassword(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
}
