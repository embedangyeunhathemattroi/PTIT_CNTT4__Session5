import java.util.*;
import java.util.stream.*;

public class ProductManager {

    private List<Product> products = new ArrayList<>();

    // CREATE
    public void addProduct(Product p) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(product -> product.getId() == p.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        products.add(p);
    }

    // READ
    public void displayProducts() {

        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Quantity", "Category");

        products.forEach(System.out::println);
    }

    // UPDATE
    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {

        Optional<Product> result = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (result.isPresent()) {
            result.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
    }

    // DELETE
    public void removeOutOfStock() {

        products.removeIf(p -> p.getQuantity() == 0);
    }
}