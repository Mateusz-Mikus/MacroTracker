package macrotracker;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class ProductRepositoryTest {


    @Autowired
    private ProductRepository productRepository;

    @Test
    public void shouldSaveAndFindProductByName(){
        Product product = new Product("Banan", 1.1, 23, 0.3, 89);

        productRepository.save(product);
        Product found = productRepository.findByNameIgnoreCase("banan");

        assertNotNull(found);
        assertEquals("Banan", found.getName());
    }


}
