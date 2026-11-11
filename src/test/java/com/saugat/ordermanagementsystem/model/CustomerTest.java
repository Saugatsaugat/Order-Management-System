package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    private Customer customer;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setId(1L);
        customer.setCompanyName("Test Company");
        customer.setContactName("John Doe");
        customer.setPhone("1234567890");
    }

    @Test
    void testNoArgsConstructor() {
        Customer newCustomer = new Customer();
        assertNotNull(newCustomer);
    }

    @Test
    void testConstructorWithCompanyNameContactNamePhone() {
        Customer newCustomer = new Customer("ABC Corp", "Jane Smith", "9876543210");
        
        assertEquals("ABC Corp", newCustomer.getCompanyName());
        assertEquals("Jane Smith", newCustomer.getContactName());
        assertEquals("9876543210", newCustomer.getPhone());
    }

    @Test
    void testConstructorWithIdCompanyNameContactNamePhone() {
        Customer newCustomer = new Customer(2L, "XYZ Corp", "Bob Johnson", "5555555555", null);
        
        assertEquals(2L, newCustomer.getId());
        assertEquals("XYZ Corp", newCustomer.getCompanyName());
        assertEquals("Bob Johnson", newCustomer.getContactName());
        assertEquals("5555555555", newCustomer.getPhone());
    }

    @Test
    void testGetId() {
        assertEquals(1L, customer.getId());
    }

    @Test
    void testSetId() {
        customer.setId(5L);
        assertEquals(5L, customer.getId());
    }

    @Test
    void testGetCompanyName() {
        assertEquals("Test Company", customer.getCompanyName());
    }

    @Test
    void testSetCompanyName() {
        customer.setCompanyName("Updated Company");
        assertEquals("Updated Company", customer.getCompanyName());
    }

    @Test
    void testGetContactName() {
        assertEquals("John Doe", customer.getContactName());
    }

    @Test
    void testSetContactName() {
        customer.setContactName("Jane Doe");
        assertEquals("Jane Doe", customer.getContactName());
    }

    @Test
    void testGetPhone() {
        assertEquals("1234567890", customer.getPhone());
    }

    @Test
    void testSetPhone() {
        customer.setPhone("9998887777");
        assertEquals("9998887777", customer.getPhone());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(customer, customer);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(customer, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(customer, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Customer customer2 = new Customer();
        customer2.setCompanyName("Test Company");
        customer2.setContactName("John Doe");
        customer2.setPhone("1234567890");
        
        assertEquals(customer, customer2);
    }

    @Test
    void testEquals_DifferentCompanyName() {
        Customer customer2 = new Customer();
        customer2.setCompanyName("Different Company");
        customer2.setContactName("John Doe");
        customer2.setPhone("1234567890");
        
        assertNotEquals(customer, customer2);
    }

    @Test
    void testEquals_DifferentContactName() {
        Customer customer2 = new Customer();
        customer2.setCompanyName("Test Company");
        customer2.setContactName("Different Name");
        customer2.setPhone("1234567890");
        
        assertNotEquals(customer, customer2);
    }

    @Test
    void testEquals_DifferentPhone() {
        Customer customer2 = new Customer();
        customer2.setCompanyName("Test Company");
        customer2.setContactName("John Doe");
        customer2.setPhone("9999999999");
        
        assertNotEquals(customer, customer2);
    }

    @Test
    void testHashCode_SameValues() {
        Customer customer2 = new Customer();
        customer2.setCompanyName("Test Company");
        customer2.setContactName("John Doe");
        customer2.setPhone("1234567890");
        
        assertEquals(customer.hashCode(), customer2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Customer customer2 = new Customer();
        customer2.setCompanyName("Different Company");
        customer2.setContactName("John Doe");
        customer2.setPhone("1234567890");
        
        assertNotEquals(customer.hashCode(), customer2.hashCode());
    }

    @Test
    void testToString() {
        String result = customer.toString();
        assertTrue(result.contains("1"));
    }
}
