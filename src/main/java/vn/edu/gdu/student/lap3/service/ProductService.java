package vn.edu.gdu.student.lap3.service;
import org.springframework.stereotype.Service;
import vn.edu.gdu.student.lap3.model.Product;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    public ProductService() {

        products.add(new Product(1, "Laptop", 15000000));
        products.add(new Product(2, "Mouse", 250000));
        products.add(new Product(3, "Keyboard", 650000));

    }

    public List<Product> getAllProducts() {

        return products;

    }

    public Product findById(int id) {

        return products.stream()

                .filter(p -> p.getId() == id)

                .findFirst()

                .orElse(null);

    }

    public void addProduct(Product product) {

        product.setId(products.size() + 1);

        products.add(product);

    }

}