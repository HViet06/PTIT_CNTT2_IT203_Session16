package SS16.Class;

import SS16.ElectronicProduct.ElectronicProduct;
import SS16.FoodProduct.FoodProduct;
import SS16.Product.Product;
import SS16.ProductRepository.ProductRepository;
import java.util.*;
public class main {
    public static void main(String[] args) {
        ProductRepository repo = new ProductRepository();
        repo.add(new ElectronicProduct("E01", "Laptop", 20000000, 24));
        repo.add(new ElectronicProduct("E02", "Tai nghe", 2000000, 6));
        repo.add(new FoodProduct("F01", "Bánh", 50000, 10));
        repo.add(new FoodProduct("F02", "Sữa", 30000, 5));
        for (Product p : repo.findAll()) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
        }
        System.out.println("Đã tìm thấy sản phẩm");
        Product found = repo.findById("E01");
        if (found != null) {
            found.displayInfo();
        } else {
            System.out.println("Ko tìm thấy sản phẩm");
        }
        System.out.println("Sắp xếp theo giá tăng dần");
        List<Product> sortedList = repo.findAll();
        Collections.sort(sortedList, Comparator.comparing(Product::getPrice));
        for (Product p : sortedList) {
            System.out.println(p.getId() + " - " + p.getPrice());
        }
        System.out.println("Thống kê");
        Map<String, Integer> statistics = repo.countByType();
        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}