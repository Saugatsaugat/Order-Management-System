package com.saugat.ordermanagementsystem.repo;

import com.saugat.ordermanagementsystem.model.Customer;
import com.saugat.ordermanagementsystem.model.Order;
import com.saugat.ordermanagementsystem.model.OrderDetail;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class OrderRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private OrderRepo orderRepo;

    private Order order;
    private Customer customer;
    private OrderDetail orderDetail;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setCompanyName("Test Customer");
        customer.setContactName("John Doe");
        customer.setPhone("1234567890");
        
        orderDetail = new OrderDetail();
        orderDetail.setUnitPrice(java.math.BigDecimal.valueOf(100.00));
        orderDetail.setQuantity(10L);

        customer = entityManager.persist(customer);
        orderDetail = entityManager.persist(orderDetail);

        order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setRequireDate(LocalDateTime.now().plusDays(7));
        order.setShippedDate(LocalDateTime.now().plusDays(3));
        order.setShipVia("FedEx");
        order.setCustomer(customer);
        order.setOrderDetail(orderDetail);
    }

    @Test
    void testSaveOrder() {
        Order savedOrder = orderRepo.save(order);
        
        assertNotNull(savedOrder);
        assertNotNull(savedOrder.getId());
        assertEquals("FedEx", savedOrder.getShipVia());
    }

    @Test
    void testFindById() {
        Order savedOrder = entityManager.persist(order);
        
        Optional<Order> foundOrder = orderRepo.findById(savedOrder.getId());
        
        assertTrue(foundOrder.isPresent());
        assertEquals(savedOrder.getId(), foundOrder.get().getId());
        assertEquals("FedEx", foundOrder.get().getShipVia());
    }

    @Test
    void testFindById_NotFound() {
        Optional<Order> foundOrder = orderRepo.findById(999L);
        
        assertFalse(foundOrder.isPresent());
    }

    @Test
    void testFindAll() {
        Order order1 = new Order();
        order1.setOrderDate(LocalDateTime.now());
        order1.setShipVia("FedEx");
        order1.setCustomer(customer);
        order1.setOrderDetail(orderDetail);
        
        Order order2 = new Order();
        order2.setOrderDate(LocalDateTime.now());
        order2.setShipVia("UPS");
        order2.setCustomer(customer);
        order2.setOrderDetail(orderDetail);
        
        entityManager.persist(order1);
        entityManager.persist(order2);
        
        List<Order> orders = orderRepo.findAll();
        
        assertNotNull(orders);
        assertTrue(orders.size() >= 2);
    }

    @Test
    void testDeleteOrder() {
        Order savedOrder = entityManager.persist(order);
        
        orderRepo.delete(savedOrder);
        
        Optional<Order> deletedOrder = orderRepo.findById(savedOrder.getId());
        assertFalse(deletedOrder.isPresent());
    }

    @Test
    void testUpdateOrder() {
        Order savedOrder = entityManager.persist(order);
        
        savedOrder.setShipVia("UPS");
        Order updatedOrder = orderRepo.save(savedOrder);
        
        assertEquals("UPS", updatedOrder.getShipVia());
    }

    @Test
    void testCountOrders() {
        Order order1 = new Order();
        order1.setOrderDate(LocalDateTime.now());
        order1.setShipVia("FedEx");
        order1.setCustomer(customer);
        order1.setOrderDetail(orderDetail);
        
        Order order2 = new Order();
        order2.setOrderDate(LocalDateTime.now());
        order2.setShipVia("UPS");
        order2.setCustomer(customer);
        order2.setOrderDetail(orderDetail);
        
        entityManager.persist(order1);
        entityManager.persist(order2);
        
        long count = orderRepo.count();
        
        assertTrue(count >= 2);
    }

    @Test
    void testExistsById() {
        Order savedOrder = entityManager.persist(order);
        
        assertTrue(orderRepo.existsById(savedOrder.getId()));
        assertFalse(orderRepo.existsById(999L));
    }
}
