
package EmsManger;

public class Authorise {
    private static final String DEFAULT_USERNAME = "admin";
    private static final String DEFAULT_PASSWORD = "admin123";
    
    private boolean loggedIn;
    private String currentUser;

    public Authorise() {
        this.loggedIn = false;
        this.currentUser = null;
    }
    
    public boolean login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username is required.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required.");
        }

        if (DEFAULT_USERNAME.equals(username.trim()) && DEFAULT_PASSWORD.equals(password)) {
            this.loggedIn = true;
            this.currentUser = username.trim();
            return true;
        }
        return false;
    }
    
    public void logout() {
        this.loggedIn = false;
        this.currentUser = null;
    }
    
    public boolean isLoggedIn() {
        return loggedIn;
    }

    public String getCurrentUser() {
        return currentUser;
    }
    
}
