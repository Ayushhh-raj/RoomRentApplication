package Backend.service;

import Backend.dao.UserDAO;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    // Login
    public boolean login(String username, String password) {
        return userDAO.checkLogin(username, password);
    }

    // Register
    public boolean register(String username, String password) {
        return userDAO.register(username, password);
    }

    // Forgot Password
    public boolean forgotPassword(String username, String newPassword) {
        return userDAO.updatePassword(username, newPassword);
    }
}
