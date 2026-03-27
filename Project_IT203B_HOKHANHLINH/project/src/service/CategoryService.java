package service;

import dao.CategoryDAO;
import java.util.List;

public class CategoryService {

    CategoryDAO dao = new CategoryDAO();

    public void addCategory(String name) {
        if (name.isEmpty()) {
            System.out.println(" Không được để trống!");
            return;
        }
        dao.insert(name);
    }

    public void showCategories() {
        List<String> list = dao.getAll();
        for (String c : list) {
            System.out.println("- " + c);
        }
    }
}