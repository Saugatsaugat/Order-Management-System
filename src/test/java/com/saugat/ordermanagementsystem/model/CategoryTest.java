package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {

    private Category category;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1L);
        category.setName("Electronics");
        category.setDescription("Electronic items");
    }

    @Test
    void testNoArgsConstructor() {
        Category newCategory = new Category();
        assertNotNull(newCategory);
    }

    @Test
    void testConstructorWithNameDescription() {
        Category newCategory = new Category("Books", "Book items");
        
        assertEquals("Books", newCategory.getName());
        assertEquals("Book items", newCategory.getDescription());
    }

    @Test
    void testConstructorWithIdNameDescription() {
        Category newCategory = new Category(2L, "Clothing", "Clothing items");
        
        assertEquals(2L, newCategory.getId());
        assertEquals("Clothing", newCategory.getName());
        assertEquals("Clothing items", newCategory.getDescription());
    }

    @Test
    void testGetId() {
        assertEquals(1L, category.getId());
    }

    @Test
    void testSetId() {
        category.setId(5L);
        assertEquals(5L, category.getId());
    }

    @Test
    void testGetName() {
        assertEquals("Electronics", category.getName());
    }

    @Test
    void testSetName() {
        category.setName("Furniture");
        assertEquals("Furniture", category.getName());
    }

    @Test
    void testGetDescription() {
        assertEquals("Electronic items", category.getDescription());
    }

    @Test
    void testSetDescription() {
        category.setDescription("Furniture items");
        assertEquals("Furniture items", category.getDescription());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(category, category);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(category, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(category, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Category category2 = new Category();
        category2.setName("Electronics");
        category2.setDescription("Electronic items");
        
        assertEquals(category, category2);
    }

    @Test
    void testEquals_DifferentName() {
        Category category2 = new Category();
        category2.setName("Books");
        category2.setDescription("Electronic items");
        
        assertNotEquals(category, category2);
    }

    @Test
    void testEquals_DifferentDescription() {
        Category category2 = new Category();
        category2.setName("Electronics");
        category2.setDescription("Different description");
        
        assertNotEquals(category, category2);
    }

    @Test
    void testHashCode_SameValues() {
        Category category2 = new Category();
        category2.setName("Electronics");
        category2.setDescription("Electronic items");
        
        assertEquals(category.hashCode(), category2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Category category2 = new Category();
        category2.setName("Books");
        category2.setDescription("Electronic items");
        
        assertNotEquals(category.hashCode(), category2.hashCode());
    }

    @Test
    void testToString() {
        String result = category.toString();
        assertTrue(result.contains("1"));
    }
}
