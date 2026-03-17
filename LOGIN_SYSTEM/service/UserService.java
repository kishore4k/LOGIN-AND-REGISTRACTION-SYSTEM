package service;

import dao.UserDAO;
import model.User;

public class UserService {
    private UserDAO userDAO;
    
    public UserService() {
        this.userDAO = new UserDAO();
    }
    
    public boolean registerUser(String username, String password) {
        // Validate input
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Error: Username cannot be empty");
            return false;
        }
        
        if (password == null || password.length() < 6) {
            System.out.println("Error: Password must be at least 6 characters long");
            return false;
        }
        
        // Create user and register
        User user = new User(username.trim(), password);
        return userDAO.register(user);
    }
    
    public boolean loginUser(String username, String password) {
        // Validate input
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Error: Username cannot be empty");
            return false;
        }
        
        if (password == null || password.isEmpty()) {
            System.out.println("Error: Password cannot be empty");
            return false;
        }
        
        // Attempt login
        return userDAO.login(username.trim(), password);
    }
}