package com.saugat.ordermanagementsystem.repo;

import com.saugat.ordermanagementsystem.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EmployeeRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private EmployeeRepo employeeRepo;

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setFirstName("John");
        employee.setLastName("Doe");
        employee.setTitle("Manager");
        employee.setBirthDate(LocalDate.of(1990, 1, 1));
        employee.setHireDate(LocalDate.of(2020, 1, 1));
        employee.setPhone("1234567890");
    }

    @Test
    void testSaveEmployee() {
        Employee savedEmployee = employeeRepo.save(employee);
        
        assertNotNull(savedEmployee);
        assertNotNull(savedEmployee.getId());
        assertEquals("John", savedEmployee.getFirstName());
    }

    @Test
    void testFindById() {
        Employee savedEmployee = entityManager.persist(employee);
        
        Optional<Employee> foundEmployee = employeeRepo.findById(savedEmployee.getId());
        
        assertTrue(foundEmployee.isPresent());
        assertEquals(savedEmployee.getId(), foundEmployee.get().getId());
        assertEquals("John", foundEmployee.get().getFirstName());
    }

    @Test
    void testFindById_NotFound() {
        Optional<Employee> foundEmployee = employeeRepo.findById(999L);
        
        assertFalse(foundEmployee.isPresent());
    }

    @Test
    void testFindAll() {
        Employee employee1 = new Employee();
        employee1.setFirstName("Jane");
        employee1.setLastName("Smith");
        employee1.setTitle("Developer");
        employee1.setBirthDate(LocalDate.of(1985, 5, 15));
        employee1.setHireDate(LocalDate.of(2015, 6, 1));
        employee1.setPhone("9876543210");
        
        Employee employee2 = new Employee();
        employee2.setFirstName("Bob");
        employee2.setLastName("Johnson");
        employee2.setTitle("Analyst");
        employee2.setBirthDate(LocalDate.of(1988, 8, 20));
        employee2.setHireDate(LocalDate.of(2018, 9, 1));
        employee2.setPhone("5555555555");
        
        entityManager.persist(employee1);
        entityManager.persist(employee2);
        
        List<Employee> employees = employeeRepo.findAll();
        
        assertNotNull(employees);
        assertTrue(employees.size() >= 2);
    }

    @Test
    void testDeleteEmployee() {
        Employee savedEmployee = entityManager.persist(employee);
        
        employeeRepo.delete(savedEmployee);
        
        Optional<Employee> deletedEmployee = employeeRepo.findById(savedEmployee.getId());
        assertFalse(deletedEmployee.isPresent());
    }

    @Test
    void testUpdateEmployee() {
        Employee savedEmployee = entityManager.persist(employee);
        
        savedEmployee.setFirstName("Jane");
        Employee updatedEmployee = employeeRepo.save(savedEmployee);
        
        assertEquals("Jane", updatedEmployee.getFirstName());
    }

    @Test
    void testCountEmployees() {
        Employee employee1 = new Employee();
        employee1.setFirstName("Jane");
        employee1.setLastName("Smith");
        employee1.setTitle("Developer");
        employee1.setBirthDate(LocalDate.of(1985, 5, 15));
        employee1.setHireDate(LocalDate.of(2015, 6, 1));
        employee1.setPhone("9876543210");
        
        Employee employee2 = new Employee();
        employee2.setFirstName("Bob");
        employee2.setLastName("Johnson");
        employee2.setTitle("Analyst");
        employee2.setBirthDate(LocalDate.of(1988, 8, 20));
        employee2.setHireDate(LocalDate.of(2018, 9, 1));
        employee2.setPhone("5555555555");
        
        entityManager.persist(employee1);
        entityManager.persist(employee2);
        
        long count = employeeRepo.count();
        
        assertTrue(count >= 2);
    }

    @Test
    void testExistsById() {
        Employee savedEmployee = entityManager.persist(employee);
        
        assertTrue(employeeRepo.existsById(savedEmployee.getId()));
        assertFalse(employeeRepo.existsById(999L));
    }
}
