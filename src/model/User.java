package model;

/**
 * Reprezinta un utilizator al aplicatiei. Clasa contine informatii despre
 * numele de utilizator
 * si parola acestuia, care sunt folosite pentru logare.
 */
public class User {
    private String username;
    private String password;

    /**
     * Constructorul clasei User.
     * 
     * @param username Numele de utilizator.
     * @param password Parola utilizatorului.
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
