package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Product product;
    private Supplier supplier;
    private Category category;

    @BeforeEach
    void setUp() {
        supplier = new Supplier();
        supplier.setId(1L);
        supplier.setCompanyName("Test Supplier");

        category = new Category();
        category.setId(1L);
        category.setName("Test Category");

        product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setSupplier(supplier);
        product.setCategory(category);
    }

    @Test
    void testNoArgsConstructor() {
        Product newProduct = new Product();
        assertNotNull(newProduct);
    }

    @Test
    void testConstructorWithNameSupplierCategory() {
        Product newProduct = new Product("Laptop", supplier, category);
        
        assertEquals("Laptop", newProduct.getName());
        assertEquals(supplier, newProduct.getSupplier());
        assertEquals(category, newProduct.getCategory());
    }

    @Test
    void testConstructorWithIdNameSupplierCategory() {
        Product newProduct = new Product(2L, "Mouse", supplier, category);
        
        assertEquals(2L, newProduct.getId());
        assertEquals("Mouse", newProduct.getName());
        assertEquals(supplier, newProduct.getSupplier());
        assertEquals(category, newProduct.getCategory());
    }

    @Test
    void testGetId() {
        assertEquals(1L, product.getId());
    }

    @Test
    void testSetId() {
        product.setId(5L);
        assertEquals(5L, product.getId());
    }

    @Test
    void testGetName() {
        assertEquals("Test Product", product.getName());
    }

    @Test
    void testSetName() {
        product.setName("Updated Product");
        assertEquals("Updated Product", product.getName());
    }

    @Test
    void testGetSupplier() {
        assertEquals(supplier, product.getSupplier());
    }

    @Test
    void testSetSupplier() {
        Supplier newSupplier = new Supplier();
        newSupplier.setId(2L);
        newSupplier.setCompanyName("New Supplier");
        
        product.setSupplier(newSupplier);
        assertEquals(newSupplier, product.getSupplier());
    }

    @Test
    void testGetCategory() {
        assertEquals(category, product.getCategory());
    }

    @Test
    void testSetCategory() {
        Category newCategory = new Category();
        newCategory.setId(2L);
        newCategory.setName("New Category");
        
        product.setCategory(newCategory);
        assertEquals(newCategory, product.getCategory());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(product, product);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(product, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(product, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Product product2 = new Product();
        product2.setName("Test Product");
        product2.setSupplier(supplier);
        product2.setCategory(category);
        
        assertEquals(product, product2);
    }

    @Test
    void testEquals_DifferentName() {
        Product product2 = new Product();
        product2.setName("Different Product");
        product2.setSupplier(supplier);
        product2.setCategory(category);
        
        assertNotEquals(product, product2);
    }

    @Test
    void testEquals_DifferentSupplier() {
        Supplier differentSupplier = new Supplier();
        differentSupplier.setId(2L);
        differentSupplier.setCompanyName("Different Supplier");
        
        Product product2 = new Product();
        product2.setName("Test Product");
        product2.setSupplier(differentSupplier);
        product2.setCategory(category);
        
        assertNotEquals(product, product2);
    }

    @Test
    void testEquals_DifferentCategory() {
        Category differentCategory = new Category();
        differentCategory.setId(2L);
        differentCategory.setName("Different Category");
        
        Product product2 = new Product();
        product2.setName("Test Product");
        product2.setSupplier(supplier);
        product2.setCategory(differentCategory);
        
        assertNotEquals(product, product2);
    }

    @Test
    void testHashCode_SameValues() {
        Product product2 = new Product();
        product2.setName("Test Product");
        product2.setSupplier(supplier);
        product2.setCategory(category);
        
        assertEquals(product.hashCode(), product2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Product product2 = new Product();
        product2.setName("Different Product");
        product2.setSupplier(supplier);
        product2.setCategory(category);
        
        assertNotEquals(product.hashCode(), product2.hashCode());
    }

    @Test
    void testToString() {
        String result = product.toString();
        assertTrue(result.contains("1"));
    }
}
