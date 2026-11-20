package com.saugat.ordermanagementsystem.repo;

import com.saugat.ordermanagementsystem.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CustomerRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CustomerRepo customerRepo;

    private Customer customer;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setCompanyName("Test Company");
        customer.setContactName("John Doe");
        customer.setPhone("1234567890");
    }

    @Test
    void testSaveCustomer() {
        Customer savedCustomer = customerRepo.save(customer);
        
        assertNotNull(savedCustomer);
        assertNotNull(savedCustomer.getId());
        assertEquals("Test Company", savedCustomer.getCompanyName());
    }

    @Test
    void testFindById() {
        Customer savedCustomer = entityManager.persist(customer);
        
        Optional<Customer> foundCustomer = customerRepo.findById(savedCustomer.getId());
        
        assertTrue(foundCustomer.isPresent());
        assertEquals(savedCustomer.getId(), foundCustomer.get().getId());
        assertEquals("Test Company", foundCustomer.get().getCompanyName());
    }

    @Test
    void testFindById_NotFound() {
        Optional<Customer> foundCustomer = customerRepo.findById(999L);
        
        assertFalse(foundCustomer.isPresent());
    }

    @Test
    void testFindAll() {
        Customer customer1 = new Customer();
        customer1.setCompanyName("ABC Corp");
        customer1.setContactName("Jane Smith");
        customer1.setPhone("9876543210");
        
        Customer customer2 = new Customer();
        customer2.setCompanyName("XYZ Corp");
        customer2.setContactName("Bob Johnson");
        customer2.setPhone("5555555555");
        
        entityManager.persist(customer1);
        entityManager.persist(customer2);
        
        List<Customer> customers = customerRepo.findAll();
        
        assertNotNull(customers);
        assertTrue(customers.size() >= 2);
    }

    @Test
    void testDeleteCustomer() {
        Customer savedCustomer = entityManager.persist(customer);
        
        customerRepo.delete(savedCustomer);
        
        Optional<Customer> deletedCustomer = customerRepo.findById(savedCustomer.getId());
        assertFalse(deletedCustomer.isPresent());
    }

    @Test
    void testUpdateCustomer() {
        Customer savedCustomer = entityManager.persist(customer);
        
        savedCustomer.setCompanyName("Updated Company");
        Customer updatedCustomer = customerRepo.save(savedCustomer);
        
        assertEquals("Updated Company", updatedCustomer.getCompanyName());
    }

    @Test
    void testCountCustomers() {
        Customer customer1 = new Customer();
        customer1.setCompanyName("ABC Corp");
        customer1.setContactName("Jane Smith");
        customer1.setPhone("9876543210");
        
        Customer customer2 = new Customer();
        customer2.setCompanyName("XYZ Corp");
        customer2.setContactName("Bob Johnson");
        customer2.setPhone("5555555555");
        
        entityManager.persist(customer1);
        entityManager.persist(customer2);
        
        long count = customerRepo.count();
        
        assertTrue(count >= 2);
    }

    @Test
    void testExistsById() {
        Customer savedCustomer = entityManager.persist(customer);
        
        assertTrue(customerRepo.existsById(savedCustomer.getId()));
        assertFalse(customerRepo.existsById(999L));
    }
}
