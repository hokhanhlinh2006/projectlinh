package presentation;

import service.AuthService;
import service.CategoryService;
import service.ProductService;
import model.Product;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthService auth = new AuthService();
        CategoryService cate = new CategoryService();
        ProductService ps = new ProductService();

        while (true) {
            System.out.println("\n===== MENU HỆ THỐNG =====");
            System.out.println("1. Đăng ký");
            System.out.println("2. Đăng nhập");
            System.out.println("3. Thêm danh mục");
            System.out.println("4. Hiển thị danh mục");
            System.out.println("5. Thêm sản phẩm");
            System.out.println("6. Hiển thị sản phẩm");
            System.out.println("7. Tìm kiếm sản phẩm");
            System.out.println("0. Thoát");

            System.out.print("Chọn : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    model.User user = new model.User();
                    user.setName(name);
                    user.setEmail(email);
                    user.setPassword(pass);

                    auth.register(user);
                    break;

                case 2:
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();

                    if (auth.login(e, p) != null) {
                        System.out.println("Login thành công!");
                    } else {
                        System.out.println(" Sai tài khoản!");
                    }
                    break;

                case 3:
                    System.out.print("Category name: ");
                    String cname = sc.nextLine();
                    cate.addCategory(cname);
                    break;

                case 4:
                    cate.showCategories();
                    break;

                case 5:
                    Product product = new Product();

                    System.out.print("Name: ");
                    product.setName(sc.nextLine());

                    System.out.print("Brand: ");
                    product.setBrand(sc.nextLine());

                    System.out.print("Storage: ");
                    product.setStorage(sc.nextLine());

                    System.out.print("Color: ");
                    product.setColor(sc.nextLine());

                    System.out.print("Price: ");
                    product.setPrice(sc.nextDouble());

                    System.out.print("Stock: ");
                    product.setStock(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Description: ");
                    product.setDescription(sc.nextLine());

                    System.out.print("Category ID: ");
                    product.setCategoryId(sc.nextInt());
                    sc.nextLine();

                    ps.add(product);
                    break;

                case 6:
                    ps.show();
                    break;

                case 7:
                    System.out.print("Enter keyword: ");
                    String keyword = sc.nextLine();
                    ps.search(keyword);
                    break;

                case 0:
                    System.out.println("Exit!");
                    return;
            }
        }
    }
}