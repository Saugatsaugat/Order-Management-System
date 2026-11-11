package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Order order;
    private Customer customer;
    private OrderDetail orderDetail;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setId(1L);
        customer.setCompanyName("Test Customer");

        orderDetail = new OrderDetail();
        orderDetail.setId(1L);

        order = new Order();
        order.setId(1L);
        order.setOrderDate(LocalDateTime.of(2024, 1, 1, 10, 0));
        order.setRequireDate(LocalDateTime.of(2024, 1, 15, 10, 0));
        order.setShippedDate(LocalDateTime.of(2024, 1, 10, 10, 0));
        order.setShipVia("FedEx");
        order.setCustomer(customer);
        order.setOrderDetail(orderDetail);
    }

    @Test
    void testNoArgsConstructor() {
        Order newOrder = new Order();
        assertNotNull(newOrder);
    }

    @Test
    void testConstructorWithAllFields() {
        LocalDateTime orderDate = LocalDateTime.of(2024, 2, 1, 10, 0);
        LocalDateTime requireDate = LocalDateTime.of(2024, 2, 15, 10, 0);
        LocalDateTime shippedDate = LocalDateTime.of(2024, 2, 10, 10, 0);
        
        Order newOrder = new Order(orderDate, requireDate, shippedDate, "UPS", customer, orderDetail);
        
        assertEquals(orderDate, newOrder.getOrderDate());
        assertEquals(requireDate, newOrder.getRequireDate());
        assertEquals(shippedDate, newOrder.getShippedDate());
        assertEquals("UPS", newOrder.getShipVia());
        assertEquals(customer, newOrder.getCustomer());
        assertEquals(orderDetail, newOrder.getOrderDetail());
    }

    @Test
    void testConstructorWithIdAndAllFields() {
        LocalDateTime orderDate = LocalDateTime.of(2024, 3, 1, 10, 0);
        LocalDateTime requireDate = LocalDateTime.of(2024, 3, 15, 10, 0);
        LocalDateTime shippedDate = LocalDateTime.of(2024, 3, 10, 10, 0);
        
        Order newOrder = new Order(2L, orderDate, requireDate, shippedDate, "DHL", customer, orderDetail);
        
        assertEquals(2L, newOrder.getId());
        assertEquals(orderDate, newOrder.getOrderDate());
        assertEquals(requireDate, newOrder.getRequireDate());
        assertEquals(shippedDate, newOrder.getShippedDate());
        assertEquals("DHL", newOrder.getShipVia());
        assertEquals(customer, newOrder.getCustomer());
        assertEquals(orderDetail, newOrder.getOrderDetail());
    }

    @Test
    void testGetId() {
        assertEquals(1L, order.getId());
    }

    @Test
    void testSetId() {
        order.setId(5L);
        assertEquals(5L, order.getId());
    }

    @Test
    void testGetOrderDate() {
        assertEquals(LocalDateTime.of(2024, 1, 1, 10, 0), order.getOrderDate());
    }

    @Test
    void testSetOrderDate() {
        LocalDateTime newDate = LocalDateTime.of(2024, 2, 1, 10, 0);
        order.setOrderDate(newDate);
        assertEquals(newDate, order.getOrderDate());
    }

    @Test
    void testGetRequireDate() {
        assertEquals(LocalDateTime.of(2024, 1, 15, 10, 0), order.getRequireDate());
    }

    @Test
    void testSetRequireDate() {
        LocalDateTime newDate = LocalDateTime.of(2024, 2, 15, 10, 0);
        order.setRequireDate(newDate);
        assertEquals(newDate, order.getRequireDate());
    }

    @Test
    void testGetShippedDate() {
        assertEquals(LocalDateTime.of(2024, 1, 10, 10, 0), order.getShippedDate());
    }

    @Test
    void testSetShippedDate() {
        LocalDateTime newDate = LocalDateTime.of(2024, 2, 10, 10, 0);
        order.setShippedDate(newDate);
        assertEquals(newDate, order.getShippedDate());
    }

    @Test
    void testGetShipVia() {
        assertEquals("FedEx", order.getShipVia());
    }

    @Test
    void testSetShipVia() {
        order.setShipVia("UPS");
        assertEquals("UPS", order.getShipVia());
    }

    @Test
    void testGetCustomer() {
        assertEquals(customer, order.getCustomer());
    }

    @Test
    void testSetCustomer() {
        Customer newCustomer = new Customer();
        newCustomer.setId(2L);
        newCustomer.setCompanyName("New Customer");
        order.setCustomer(newCustomer);
        assertEquals(newCustomer, order.getCustomer());
    }

    @Test
    void testGetOrderDetail() {
        assertEquals(orderDetail, order.getOrderDetail());
    }

    @Test
    void testSetOrderDetail() {
        OrderDetail newOrderDetail = new OrderDetail();
        newOrderDetail.setId(2L);
        order.setOrderDetail(newOrderDetail);
        assertEquals(newOrderDetail, order.getOrderDetail());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(order, order);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(order, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(order, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Order order2 = new Order();
        order2.setOrderDate(LocalDateTime.of(2024, 1, 1, 10, 0));
        order2.setRequireDate(LocalDateTime.of(2024, 1, 15, 10, 0));
        order2.setShippedDate(LocalDateTime.of(2024, 1, 10, 10, 0));
        order2.setShipVia("FedEx");
        order2.setCustomer(customer);
        order2.setOrderDetail(orderDetail);
        
        assertEquals(order, order2);
    }

    @Test
    void testEquals_DifferentOrderDate() {
        Order order2 = new Order();
        order2.setOrderDate(LocalDateTime.of(2024, 2, 1, 10, 0));
        order2.setRequireDate(LocalDateTime.of(2024, 1, 15, 10, 0));
        order2.setShippedDate(LocalDateTime.of(2024, 1, 10, 10, 0));
        order2.setShipVia("FedEx");
        order2.setCustomer(customer);
        order2.setOrderDetail(orderDetail);
        
        assertNotEquals(order, order2);
    }

    @Test
    void testHashCode_SameValues() {
        Order order2 = new Order();
        order2.setOrderDate(LocalDateTime.of(2024, 1, 1, 10, 0));
        order2.setRequireDate(LocalDateTime.of(2024, 1, 15, 10, 0));
        order2.setShippedDate(LocalDateTime.of(2024, 1, 10, 10, 0));
        order2.setShipVia("FedEx");
        order2.setCustomer(customer);
        order2.setOrderDetail(orderDetail);
        
        assertEquals(order.hashCode(), order2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Order order2 = new Order();
        order2.setOrderDate(LocalDateTime.of(2024, 2, 1, 10, 0));
        order2.setRequireDate(LocalDateTime.of(2024, 1, 15, 10, 0));
        order2.setShippedDate(LocalDateTime.of(2024, 1, 10, 10, 0));
        order2.setShipVia("FedEx");
        order2.setCustomer(customer);
        order2.setOrderDetail(orderDetail);
        
        assertNotEquals(order.hashCode(), order2.hashCode());
    }

    @Test
    void testToString() {
        String result = order.toString();
        assertTrue(result.contains("1"));
    }
}
