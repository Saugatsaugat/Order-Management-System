package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipperTest {

    private Shipper shipper;

    @BeforeEach
    void setUp() {
        shipper = new Shipper();
        shipper.setId(1L);
        shipper.setCompanyName("FedEx");
        shipper.setPhone("1234567890");
    }

    @Test
    void testNoArgsConstructor() {
        Shipper newShipper = new Shipper();
        assertNotNull(newShipper);
    }

    @Test
    void testConstructorWithCompanyNamePhone() {
        Shipper newShipper = new Shipper("UPS", "9876543210");
        
        assertEquals("UPS", newShipper.getCompanyName());
        assertEquals("9876543210", newShipper.getPhone());
    }

    @Test
    void testConstructorWithIdCompanyNamePhone() {
        Shipper newShipper = new Shipper(2L, "DHL", "5555555555");
        
        assertEquals(2L, newShipper.getId());
        assertEquals("DHL", newShipper.getCompanyName());
        assertEquals("5555555555", newShipper.getPhone());
    }

    @Test
    void testGetId() {
        assertEquals(1L, shipper.getId());
    }

    @Test
    void testSetId() {
        shipper.setId(5L);
        assertEquals(5L, shipper.getId());
    }

    @Test
    void testGetCompanyName() {
        assertEquals("FedEx", shipper.getCompanyName());
    }

    @Test
    void testSetCompanyName() {
        shipper.setCompanyName("UPS");
        assertEquals("UPS", shipper.getCompanyName());
    }

    @Test
    void testGetPhone() {
        assertEquals("1234567890", shipper.getPhone());
    }

    @Test
    void testSetPhone() {
        shipper.setPhone("9998887777");
        assertEquals("9998887777", shipper.getPhone());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(shipper, shipper);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(shipper, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(shipper, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Shipper shipper2 = new Shipper();
        shipper2.setCompanyName("FedEx");
        shipper2.setPhone("1234567890");
        
        assertEquals(shipper, shipper2);
    }

    @Test
    void testEquals_DifferentCompanyName() {
        Shipper shipper2 = new Shipper();
        shipper2.setCompanyName("UPS");
        shipper2.setPhone("1234567890");
        
        assertNotEquals(shipper, shipper2);
    }

    @Test
    void testEquals_DifferentPhone() {
        Shipper shipper2 = new Shipper();
        shipper2.setCompanyName("FedEx");
        shipper2.setPhone("9999999999");
        
        assertNotEquals(shipper, shipper2);
    }

    @Test
    void testHashCode_SameValues() {
        Shipper shipper2 = new Shipper();
        shipper2.setCompanyName("FedEx");
        shipper2.setPhone("1234567890");
        
        assertEquals(shipper.hashCode(), shipper2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Shipper shipper2 = new Shipper();
        shipper2.setCompanyName("UPS");
        shipper2.setPhone("1234567890");
        
        assertNotEquals(shipper.hashCode(), shipper2.hashCode());
    }

    @Test
    void testToString() {
        String result = shipper.toString();
        assertTrue(result.contains("1"));
    }
}
