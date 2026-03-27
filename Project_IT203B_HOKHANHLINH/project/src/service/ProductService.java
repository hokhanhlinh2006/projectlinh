package service;

import dao.ProductDAO;
import model.Product;

import java.util.List;

public class ProductService {

    ProductDAO dao = new ProductDAO();

    public void add(Product p) {
        if (p.getPrice() <= 0 || p.getStock() < 0) {
            System.out.println(" Giá hoặc số lượng không hợp lệ!");
            return;
        }
        dao.insert(p);
    }

    public void show() {
        List<Product> list = dao.getAll();
        for (Product p : list) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getPrice() + " | Stock: " + p.getStock());
        }
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public void search(String keyword) {
        List<Product> list = dao.searchByName(keyword);
        for (Product p : list) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

    }

}