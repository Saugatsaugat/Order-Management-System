package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class OrderDetailTest {

    private OrderDetail orderDetail;
    private Product product;
    private Address address;
    private Shipper shipper;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Test Product");

        address = new Address();
        address.setId(1L);
        address.setStreet("123 Main St");

        shipper = new Shipper();
        shipper.setId(1L);
        shipper.setCompanyName("FedEx");

        orderDetail = new OrderDetail();
        orderDetail.setId(1L);
        orderDetail.setUnitPrice(new BigDecimal("100.00"));
        orderDetail.setQuantity(10L);
        orderDetail.setDiscount(new BigDecimal("5.00"));
        orderDetail.setProduct(product);
        orderDetail.setAddress(address);
        orderDetail.setShipper(shipper);
    }

    @Test
    void testNoArgsConstructor() {
        OrderDetail newOrderDetail = new OrderDetail();
        assertNotNull(newOrderDetail);
    }

    @Test
    void testConstructorWithAllFields() {
        BigDecimal unitPrice = new BigDecimal("50.00");
        Long quantity = 5L;
        BigDecimal discount = new BigDecimal("2.50");
        
        OrderDetail newOrderDetail = new OrderDetail(unitPrice, quantity, discount, product, address, shipper);
        
        assertEquals(unitPrice, newOrderDetail.getUnitPrice());
        assertEquals(quantity, newOrderDetail.getQuantity());
        assertEquals(discount, newOrderDetail.getDiscount());
        assertEquals(product, newOrderDetail.getProduct());
        assertEquals(address, newOrderDetail.getAddress());
        assertEquals(shipper, newOrderDetail.getShipper());
    }

    @Test
    void testConstructorWithIdAndAllFields() {
        BigDecimal unitPrice = new BigDecimal("75.00");
        Long quantity = 3L;
        BigDecimal discount = new BigDecimal("3.00");
        
        OrderDetail newOrderDetail = new OrderDetail(2L, unitPrice, quantity, discount, product, address, shipper);
        
        assertEquals(2L, newOrderDetail.getId());
        assertEquals(unitPrice, newOrderDetail.getUnitPrice());
        assertEquals(quantity, newOrderDetail.getQuantity());
        assertEquals(discount, newOrderDetail.getDiscount());
        assertEquals(product, newOrderDetail.getProduct());
        assertEquals(address, newOrderDetail.getAddress());
        assertEquals(shipper, newOrderDetail.getShipper());
    }

    @Test
    void testGetId() {
        assertEquals(1L, orderDetail.getId());
    }

    @Test
    void testSetId() {
        orderDetail.setId(5L);
        assertEquals(5L, orderDetail.getId());
    }

    @Test
    void testGetUnitPrice() {
        assertEquals(new BigDecimal("100.00"), orderDetail.getUnitPrice());
    }

    @Test
    void testSetUnitPrice() {
        BigDecimal newPrice = new BigDecimal("150.00");
        orderDetail.setUnitPrice(newPrice);
        assertEquals(newPrice, orderDetail.getUnitPrice());
    }

    @Test
    void testGetQuantity() {
        assertEquals(10L, orderDetail.getQuantity());
    }

    @Test
    void testSetQuantity() {
        orderDetail.setQuantity(20L);
        assertEquals(20L, orderDetail.getQuantity());
    }

    @Test
    void testGetDiscount() {
        assertEquals(new BigDecimal("5.00"), orderDetail.getDiscount());
    }

    @Test
    void testSetDiscount() {
        BigDecimal newDiscount = new BigDecimal("10.00");
        orderDetail.setDiscount(newDiscount);
        assertEquals(newDiscount, orderDetail.getDiscount());
    }

    @Test
    void testGetProduct() {
        assertEquals(product, orderDetail.getProduct());
    }

    @Test
    void testSetProduct() {
        Product newProduct = new Product();
        newProduct.setId(2L);
        newProduct.setName("New Product");
        orderDetail.setProduct(newProduct);
        assertEquals(newProduct, orderDetail.getProduct());
    }

    @Test
    void testGetAddress() {
        assertEquals(address, orderDetail.getAddress());
    }

    @Test
    void testSetAddress() {
        Address newAddress = new Address();
        newAddress.setId(2L);
        newAddress.setStreet("456 Oak Ave");
        orderDetail.setAddress(newAddress);
        assertEquals(newAddress, orderDetail.getAddress());
    }

    @Test
    void testGetShipper() {
        assertEquals(shipper, orderDetail.getShipper());
    }

    @Test
    void testSetShipper() {
        Shipper newShipper = new Shipper();
        newShipper.setId(2L);
        newShipper.setCompanyName("UPS");
        orderDetail.setShipper(newShipper);
        assertEquals(newShipper, orderDetail.getShipper());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(orderDetail, orderDetail);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(orderDetail, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(orderDetail, new Object());
    }

    @Test
    void testEquals_SameValues() {
        OrderDetail orderDetail2 = new OrderDetail();
        orderDetail2.setUnitPrice(new BigDecimal("100.00"));
        orderDetail2.setQuantity(10L);
        orderDetail2.setDiscount(new BigDecimal("5.00"));
        orderDetail2.setProduct(product);
        orderDetail2.setAddress(address);
        orderDetail2.setShipper(shipper);
        
        assertEquals(orderDetail, orderDetail2);
    }

    @Test
    void testEquals_DifferentUnitPrice() {
        OrderDetail orderDetail2 = new OrderDetail();
        orderDetail2.setUnitPrice(new BigDecimal("200.00"));
        orderDetail2.setQuantity(10L);
        orderDetail2.setDiscount(new BigDecimal("5.00"));
        orderDetail2.setProduct(product);
        orderDetail2.setAddress(address);
        orderDetail2.setShipper(shipper);
        
        assertNotEquals(orderDetail, orderDetail2);
    }

    @Test
    void testEquals_DifferentQuantity() {
        OrderDetail orderDetail2 = new OrderDetail();
        orderDetail2.setUnitPrice(new BigDecimal("100.00"));
        orderDetail2.setQuantity(20L);
        orderDetail2.setDiscount(new BigDecimal("5.00"));
        orderDetail2.setProduct(product);
        orderDetail2.setAddress(address);
        orderDetail2.setShipper(shipper);
        
        assertNotEquals(orderDetail, orderDetail2);
    }

    @Test
    void testHashCode_SameValues() {
        OrderDetail orderDetail2 = new OrderDetail();
        orderDetail2.setUnitPrice(new BigDecimal("100.00"));
        orderDetail2.setQuantity(10L);
        orderDetail2.setDiscount(new BigDecimal("5.00"));
        orderDetail2.setProduct(product);
        orderDetail2.setAddress(address);
        orderDetail2.setShipper(shipper);
        
        assertEquals(orderDetail.hashCode(), orderDetail2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        OrderDetail orderDetail2 = new OrderDetail();
        orderDetail2.setUnitPrice(new BigDecimal("200.00"));
        orderDetail2.setQuantity(10L);
        orderDetail2.setDiscount(new BigDecimal("5.00"));
        orderDetail2.setProduct(product);
        orderDetail2.setAddress(address);
        orderDetail2.setShipper(shipper);
        
        assertNotEquals(orderDetail.hashCode(), orderDetail2.hashCode());
    }

    @Test
    void testToString() {
        String result = orderDetail.toString();
        assertTrue(result.contains("1"));
    }
}
