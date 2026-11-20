package com.saugat.ordermanagementsystem.repo;

import com.saugat.ordermanagementsystem.model.Category;
import com.saugat.ordermanagementsystem.model.Product;
import com.saugat.ordermanagementsystem.model.Supplier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProductRepo productRepo;

    private Product product;
    private Supplier supplier;
    private Category category;

    @BeforeEach
    void setUp() {
        supplier = new Supplier();
        supplier.setCompanyName("Test Supplier");
        supplier.setContactName("John Doe");
        supplier.setPhone("1234567890");
        supplier.setCountry("USA");
        
        category = new Category();
        category.setName("Electronics");
        category.setDescription("Electronic items");

        supplier = entityManager.persist(supplier);
        category = entityManager.persist(category);

        product = new Product();
        product.setName("Laptop");
        product.setSupplier(supplier);
        product.setCategory(category);
    }

    @Test
    void testSaveProduct() {
        Product savedProduct = productRepo.save(product);
        
        assertNotNull(savedProduct);
        assertNotNull(savedProduct.getId());
        assertEquals("Laptop", savedProduct.getName());
    }

    @Test
    void testFindById() {
        Product savedProduct = entityManager.persist(product);
        
        Optional<Product> foundProduct = productRepo.findById(savedProduct.getId());
        
        assertTrue(foundProduct.isPresent());
        assertEquals(savedProduct.getId(), foundProduct.get().getId());
        assertEquals("Laptop", foundProduct.get().getName());
    }

    @Test
    void testFindById_NotFound() {
        Optional<Product> foundProduct = productRepo.findById(999L);
        
        assertFalse(foundProduct.isPresent());
    }

    @Test
    void testFindAll() {
        Product product1 = new Product();
        product1.setName("Laptop");
        product1.setSupplier(supplier);
        product1.setCategory(category);
        
        Product product2 = new Product();
        product2.setName("Mouse");
        product2.setSupplier(supplier);
        product2.setCategory(category);
        
        entityManager.persist(product1);
        entityManager.persist(product2);
        
        List<Product> products = productRepo.findAll();
        
        assertNotNull(products);
        assertTrue(products.size() >= 2);
    }

    @Test
    void testDeleteProduct() {
        Product savedProduct = entityManager.persist(product);
        
        productRepo.delete(savedProduct);
        
        Optional<Product> deletedProduct = productRepo.findById(savedProduct.getId());
        assertFalse(deletedProduct.isPresent());
    }

    @Test
    void testUpdateProduct() {
        Product savedProduct = entityManager.persist(product);
        
        savedProduct.setName("Updated Laptop");
        Product updatedProduct = productRepo.save(savedProduct);
        
        assertEquals("Updated Laptop", updatedProduct.getName());
    }

    @Test
    void testCountProducts() {
        Product product1 = new Product();
        product1.setName("Laptop");
        product1.setSupplier(supplier);
        product1.setCategory(category);
        
        Product product2 = new Product();
        product2.setName("Mouse");
        product2.setSupplier(supplier);
        product2.setCategory(category);
        
        entityManager.persist(product1);
        entityManager.persist(product2);
        
        long count = productRepo.count();
        
        assertTrue(count >= 2);
    }

    @Test
    void testExistsById() {
        Product savedProduct = entityManager.persist(product);
        
        assertTrue(productRepo.existsById(savedProduct.getId()));
        assertFalse(productRepo.existsById(999L));
    }
}
