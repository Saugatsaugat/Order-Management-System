package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SupplierTest {

    private Supplier supplier;
    private Address address;

    @BeforeEach
    void setUp() {
        address = new Address();
        address.setId(1L);
        address.setStreet("123 Main St");

        supplier = new Supplier();
        supplier.setId(1L);
        supplier.setCompanyName("Test Supplier");
        supplier.setContactName("John Doe");
        supplier.setPhone("1234567890");
        supplier.setCountry("USA");
        supplier.setAddress(address);
    }

    @Test
    void testNoArgsConstructor() {
        Supplier newSupplier = new Supplier();
        assertNotNull(newSupplier);
    }

    @Test
    void testConstructorWithAllFields() {
        Supplier newSupplier = new Supplier("ABC Corp", "Jane Smith", "9876543210", "Canada", address);
        
        assertEquals("ABC Corp", newSupplier.getCompanyName());
        assertEquals("Jane Smith", newSupplier.getContactName());
        assertEquals("9876543210", newSupplier.getPhone());
        assertEquals("Canada", newSupplier.getCountry());
        assertEquals(address, newSupplier.getAddress());
    }

    @Test
    void testConstructorWithIdAndAllFields() {
        Supplier newSupplier = new Supplier(2L, "XYZ Corp", "Bob Johnson", "5555555555", "UK", address);
        
        assertEquals(2L, newSupplier.getId());
        assertEquals("XYZ Corp", newSupplier.getCompanyName());
        assertEquals("Bob Johnson", newSupplier.getContactName());
        assertEquals("5555555555", newSupplier.getPhone());
        assertEquals("UK", newSupplier.getCountry());
        assertEquals(address, newSupplier.getAddress());
    }

    @Test
    void testGetId() {
        assertEquals(1L, supplier.getId());
    }

    @Test
    void testSetId() {
        supplier.setId(5L);
        assertEquals(5L, supplier.getId());
    }

    @Test
    void testGetCompanyName() {
        assertEquals("Test Supplier", supplier.getCompanyName());
    }

    @Test
    void testSetCompanyName() {
        supplier.setCompanyName("Updated Supplier");
        assertEquals("Updated Supplier", supplier.getCompanyName());
    }

    @Test
    void testGetContactName() {
        assertEquals("John Doe", supplier.getContactName());
    }

    @Test
    void testSetContactName() {
        supplier.setContactName("Jane Doe");
        assertEquals("Jane Doe", supplier.getContactName());
    }

    @Test
    void testGetPhone() {
        assertEquals("1234567890", supplier.getPhone());
    }

    @Test
    void testSetPhone() {
        supplier.setPhone("9998887777");
        assertEquals("9998887777", supplier.getPhone());
    }

    @Test
    void testGetCountry() {
        assertEquals("USA", supplier.getCountry());
    }

    @Test
    void testSetCountry() {
        supplier.setCountry("Canada");
        assertEquals("Canada", supplier.getCountry());
    }

    @Test
    void testGetAddress() {
        assertEquals(address, supplier.getAddress());
    }

    @Test
    void testSetAddress() {
        Address newAddress = new Address();
        newAddress.setId(2L);
        newAddress.setStreet("456 Oak Ave");
        supplier.setAddress(newAddress);
        assertEquals(newAddress, supplier.getAddress());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(supplier, supplier);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(supplier, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(supplier, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Supplier supplier2 = new Supplier();
        supplier2.setCompanyName("Test Supplier");
        supplier2.setContactName("John Doe");
        supplier2.setPhone("1234567890");
        supplier2.setCountry("USA");
        supplier2.setAddress(address);
        
        assertEquals(supplier, supplier2);
    }

    @Test
    void testEquals_DifferentCompanyName() {
        Supplier supplier2 = new Supplier();
        supplier2.setCompanyName("Different Supplier");
        supplier2.setContactName("John Doe");
        supplier2.setPhone("1234567890");
        supplier2.setCountry("USA");
        supplier2.setAddress(address);
        
        assertNotEquals(supplier, supplier2);
    }

    @Test
    void testEquals_DifferentPhone() {
        Supplier supplier2 = new Supplier();
        supplier2.setCompanyName("Test Supplier");
        supplier2.setContactName("John Doe");
        supplier2.setPhone("9999999999");
        supplier2.setCountry("USA");
        supplier2.setAddress(address);
        
        assertNotEquals(supplier, supplier2);
    }

    @Test
    void testHashCode_SameValues() {
        Supplier supplier2 = new Supplier();
        supplier2.setCompanyName("Test Supplier");
        supplier2.setContactName("John Doe");
        supplier2.setPhone("1234567890");
        supplier2.setCountry("USA");
        supplier2.setAddress(address);
        
        assertEquals(supplier.hashCode(), supplier2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Supplier supplier2 = new Supplier();
        supplier2.setCompanyName("Different Supplier");
        supplier2.setContactName("John Doe");
        supplier2.setPhone("1234567890");
        supplier2.setCountry("USA");
        supplier2.setAddress(address);
        
        assertNotEquals(supplier.hashCode(), supplier2.hashCode());
    }

    @Test
    void testToString() {
        String result = supplier.toString();
        assertTrue(result.contains("1"));
    }
}
