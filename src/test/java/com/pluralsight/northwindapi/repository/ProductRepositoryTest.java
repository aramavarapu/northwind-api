package com.pluralsight.northwindapi.repository;
import com.pluralsight.northwindapi.model.Product;
import com.pluralsight.northwindapi.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void findByCategoryId_findsOnlyThatCategory() {

        Category beverages = new Category();
        beverages.setCategoryId(1);
        beverages.setCategoryName("Beverages");
        categoryRepository.save(beverages);

        Category condiments = new Category();
        condiments.setCategoryId(2);
        condiments.setCategoryName("Condiments");
        categoryRepository.save(condiments);

        Product product1 = new Product();
        product1.setProductName("Chai");
        product1.setCategoryId(1);

        Product product2 = new Product();
        product2.setProductName("Chang");
        product2.setCategoryId(1);

        Product product3 = new Product();
        product3.setProductName("Aniseed Syrup");
        product3.setCategoryId(2);

        productRepository.saveAll(List.of(product1, product2, product3));

        List<Product> results = productRepository.findByCategoryId(1);

        assertEquals(2, results.size());
    }
}
