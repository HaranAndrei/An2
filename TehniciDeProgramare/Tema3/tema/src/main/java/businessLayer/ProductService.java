package businessLayer;

import dataAccessLayer.ProductDA;
import model.Product;
import java.util.List;

public class ProductService {
    private final ProductDA productDA = new ProductDA();

    public List<Product> getAllProducts() {
        return productDA.getAllProducts();
    }

    public void addProduct(Product p) {
        productDA.addProduct(p);
    }

    public void updateProduct(Product p) {
        productDA.updateProduct(p);
    }

    public void removeProduct(int id) {
        productDA.removeProduct(id);
    }

    public Product getProductById(int id) {
        return productDA.getProductById(id);
    }
}