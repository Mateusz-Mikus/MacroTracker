package macrotracker;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product findByName(String name) {
        return productRepository.findByNameIgnoreCase(name);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product createProduct(String name, double protein, double carbohydrates, double fat, double caloriesPer100g){
        Product existingProduct = findByName(name);
        if (existingProduct != null) {
            return null;
        }
        Product newProduct = new Product(name, protein, carbohydrates, fat, caloriesPer100g);
        return productRepository.save(newProduct);
    }

}
