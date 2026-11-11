package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    private Address address;

    @BeforeEach
    void setUp() {
        address = new Address();
        address.setId(1L);
        address.setStreet("123 Main St");
        address.setApt("4B");
        address.setBuilding("Tower A");
        address.setCity("New York");
        address.setState("NY");
        address.setZip("10001");
        address.setLandmark("Near Central Park");
        address.setCountry("USA");
    }

    @Test
    void testNoArgsConstructor() {
        Address newAddress = new Address();
        assertNotNull(newAddress);
    }

    @Test
    void testConstructorWithAllFields() {
        Address newAddress = new Address("456 Oak Ave", "5A", "Tower B", "Los Angeles", "CA", "90001", "Near Beach", "USA");
        
        assertEquals("456 Oak Ave", newAddress.getStreet());
        assertEquals("5A", newAddress.getApt());
        assertEquals("Tower B", newAddress.getBuilding());
        assertEquals("Los Angeles", newAddress.getCity());
        assertEquals("CA", newAddress.getState());
        assertEquals("90001", newAddress.getZip());
        assertEquals("Near Beach", newAddress.getLandmark());
        assertEquals("USA", newAddress.getCountry());
    }

    @Test
    void testConstructorWithIdAndAllFields() {
        Address newAddress = new Address(2L, "789 Pine Rd", "3C", "Tower C", "Chicago", "IL", "60601", "Near Lake", "USA");
        
        assertEquals(2L, newAddress.getId());
        assertEquals("789 Pine Rd", newAddress.getStreet());
        assertEquals("3C", newAddress.getApt());
        assertEquals("Tower C", newAddress.getBuilding());
        assertEquals("Chicago", newAddress.getCity());
        assertEquals("IL", newAddress.getState());
        assertEquals("60601", newAddress.getZip());
        assertEquals("Near Lake", newAddress.getLandmark());
        assertEquals("USA", newAddress.getCountry());
    }

    @Test
    void testGetId() {
        assertEquals(1L, address.getId());
    }

    @Test
    void testSetId() {
        address.setId(5L);
        assertEquals(5L, address.getId());
    }

    @Test
    void testGetStreet() {
        assertEquals("123 Main St", address.getStreet());
    }

    @Test
    void testSetStreet() {
        address.setStreet("456 Oak Ave");
        assertEquals("456 Oak Ave", address.getStreet());
    }

    @Test
    void testGetApt() {
        assertEquals("4B", address.getApt());
    }

    @Test
    void testSetApt() {
        address.setApt("5A");
        assertEquals("5A", address.getApt());
    }

    @Test
    void testGetBuilding() {
        assertEquals("Tower A", address.getBuilding());
    }

    @Test
    void testSetBuilding() {
        address.setBuilding("Tower B");
        assertEquals("Tower B", address.getBuilding());
    }

    @Test
    void testGetCity() {
        assertEquals("New York", address.getCity());
    }

    @Test
    void testSetCity() {
        address.setCity("Los Angeles");
        assertEquals("Los Angeles", address.getCity());
    }

    @Test
    void testGetState() {
        assertEquals("NY", address.getState());
    }

    @Test
    void testSetState() {
        address.setState("CA");
        assertEquals("CA", address.getState());
    }

    @Test
    void testGetZip() {
        assertEquals("10001", address.getZip());
    }

    @Test
    void testSetZip() {
        address.setZip("90001");
        assertEquals("90001", address.getZip());
    }

    @Test
    void testGetLandmark() {
        assertEquals("Near Central Park", address.getLandmark());
    }

    @Test
    void testSetLandmark() {
        address.setLandmark("Near Beach");
        assertEquals("Near Beach", address.getLandmark());
    }

    @Test
    void testGetCountry() {
        assertEquals("USA", address.getCountry());
    }

    @Test
    void testSetCountry() {
        address.setCountry("Canada");
        assertEquals("Canada", address.getCountry());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(address, address);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(address, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(address, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Address address2 = new Address();
        address2.setStreet("123 Main St");
        address2.setApt("4B");
        address2.setBuilding("Tower A");
        address2.setCity("New York");
        address2.setState("NY");
        address2.setZip("10001");
        address2.setLandmark("Near Central Park");
        address2.setCountry("USA");
        
        assertEquals(address, address2);
    }

    @Test
    void testEquals_DifferentStreet() {
        Address address2 = new Address();
        address2.setStreet("456 Oak Ave");
        address2.setApt("4B");
        address2.setBuilding("Tower A");
        address2.setCity("New York");
        address2.setState("NY");
        address2.setZip("10001");
        address2.setLandmark("Near Central Park");
        address2.setCountry("USA");
        
        assertNotEquals(address, address2);
    }

    @Test
    void testEquals_DifferentCity() {
        Address address2 = new Address();
        address2.setStreet("123 Main St");
        address2.setApt("4B");
        address2.setBuilding("Tower A");
        address2.setCity("Los Angeles");
        address2.setState("NY");
        address2.setZip("10001");
        address2.setLandmark("Near Central Park");
        address2.setCountry("USA");
        
        assertNotEquals(address, address2);
    }

    @Test
    void testHashCode_SameValues() {
        Address address2 = new Address();
        address2.setStreet("123 Main St");
        address2.setApt("4B");
        address2.setBuilding("Tower A");
        address2.setCity("New York");
        address2.setState("NY");
        address2.setZip("10001");
        address2.setLandmark("Near Central Park");
        address2.setCountry("USA");
        
        assertEquals(address.hashCode(), address2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Address address2 = new Address();
        address2.setStreet("456 Oak Ave");
        address2.setApt("4B");
        address2.setBuilding("Tower A");
        address2.setCity("New York");
        address2.setState("NY");
        address2.setZip("10001");
        address2.setLandmark("Near Central Park");
        address2.setCountry("USA");
        
        assertNotEquals(address.hashCode(), address2.hashCode());
    }

    @Test
    void testToString() {
        String result = address.toString();
        assertTrue(result.contains("1"));
    }
}
