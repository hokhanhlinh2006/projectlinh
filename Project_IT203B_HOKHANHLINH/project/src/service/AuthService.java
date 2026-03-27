package service;

import dao.UserDAO;
import model.User;
import util.BCryptUtil;
import util.Validate;

public class AuthService {

    UserDAO userDAO = new UserDAO();

    public void register(User user) {

        user.setEmail(user.getEmail().trim());
        user.setPassword(user.getPassword().trim());

        if (!Validate.isEmail(user.getEmail())) {
            System.out.println("Email không hợp lệ!");
            return;
        }

        user.setPassword(BCryptUtil.hashPassword(user.getPassword()));

        userDAO.insert(user);
    }

    public User login(String email, String password) {

        email = email.trim();
        password = password.trim();

        User user = userDAO.findByEmail(email);

        if (user != null && BCryptUtil.checkPassword(password, user.getPassword())) {
            return user;
        }

        return null;
    }
}