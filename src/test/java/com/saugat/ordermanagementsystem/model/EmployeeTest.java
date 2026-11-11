package com.saugat.ordermanagementsystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Employee();
        employee.setId(1L);
        employee.setFirstName("John");
        employee.setLastName("Doe");
        employee.setTitle("Manager");
        employee.setBirthDate(LocalDate.of(1990, 1, 1));
        employee.setHireDate(LocalDate.of(2020, 1, 1));
        employee.setPhone("1234567890");
    }

    @Test
    void testNoArgsConstructor() {
        Employee newEmployee = new Employee();
        assertNotNull(newEmployee);
    }

    @Test
    void testConstructorWithAllFields() {
        LocalDate birthDate = LocalDate.of(1985, 5, 15);
        LocalDate hireDate = LocalDate.of(2015, 6, 1);
        
        Employee newEmployee = new Employee("Jane", "Smith", "Developer", birthDate, hireDate, "9876543210");
        
        assertEquals("Jane", newEmployee.getFirstName());
        assertEquals("Smith", newEmployee.getLastName());
        assertEquals("Developer", newEmployee.getTitle());
        assertEquals(birthDate, newEmployee.getBirthDate());
        assertEquals(hireDate, newEmployee.getHireDate());
        assertEquals("9876543210", newEmployee.getPhone());
    }

    @Test
    void testConstructorWithIdAndAllFields() {
        LocalDate birthDate = LocalDate.of(1985, 5, 15);
        LocalDate hireDate = LocalDate.of(2015, 6, 1);
        
        Employee newEmployee = new Employee(2L, "Bob", "Johnson", "Analyst", birthDate, hireDate, "5555555555");
        
        assertEquals(2L, newEmployee.getId());
        assertEquals("Bob", newEmployee.getFirstName());
        assertEquals("Johnson", newEmployee.getLastName());
        assertEquals("Analyst", newEmployee.getTitle());
        assertEquals(birthDate, newEmployee.getBirthDate());
        assertEquals(hireDate, newEmployee.getHireDate());
        assertEquals("5555555555", newEmployee.getPhone());
    }

    @Test
    void testGetId() {
        assertEquals(1L, employee.getId());
    }

    @Test
    void testSetId() {
        employee.setId(5L);
        assertEquals(5L, employee.getId());
    }

    @Test
    void testGetFirstName() {
        assertEquals("John", employee.getFirstName());
    }

    @Test
    void testSetFirstName() {
        employee.setFirstName("Jane");
        assertEquals("Jane", employee.getFirstName());
    }

    @Test
    void testGetLastName() {
        assertEquals("Doe", employee.getLastName());
    }

    @Test
    void testSetLastName() {
        employee.setLastName("Smith");
        assertEquals("Smith", employee.getLastName());
    }

    @Test
    void testGetTitle() {
        assertEquals("Manager", employee.getTitle());
    }

    @Test
    void testSetTitle() {
        employee.setTitle("Director");
        assertEquals("Director", employee.getTitle());
    }

    @Test
    void testGetBirthDate() {
        assertEquals(LocalDate.of(1990, 1, 1), employee.getBirthDate());
    }

    @Test
    void testSetBirthDate() {
        LocalDate newBirthDate = LocalDate.of(1995, 6, 15);
        employee.setBirthDate(newBirthDate);
        assertEquals(newBirthDate, employee.getBirthDate());
    }

    @Test
    void testGetHireDate() {
        assertEquals(LocalDate.of(2020, 1, 1), employee.getHireDate());
    }

    @Test
    void testSetHireDate() {
        LocalDate newHireDate = LocalDate.of(2021, 3, 1);
        employee.setHireDate(newHireDate);
        assertEquals(newHireDate, employee.getHireDate());
    }

    @Test
    void testGetPhone() {
        assertEquals("1234567890", employee.getPhone());
    }

    @Test
    void testSetPhone() {
        employee.setPhone("9998887777");
        assertEquals("9998887777", employee.getPhone());
    }

    @Test
    void testEquals_SameObject() {
        assertEquals(employee, employee);
    }

    @Test
    void testEquals_NullObject() {
        assertNotEquals(employee, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(employee, new Object());
    }

    @Test
    void testEquals_SameValues() {
        Employee employee2 = new Employee();
        employee2.setFirstName("John");
        employee2.setLastName("Doe");
        employee2.setTitle("Manager");
        employee2.setBirthDate(LocalDate.of(1990, 1, 1));
        employee2.setHireDate(LocalDate.of(2020, 1, 1));
        employee2.setPhone("1234567890");
        
        assertEquals(employee, employee2);
    }

    @Test
    void testEquals_DifferentFirstName() {
        Employee employee2 = new Employee();
        employee2.setFirstName("Jane");
        employee2.setLastName("Doe");
        employee2.setTitle("Manager");
        employee2.setBirthDate(LocalDate.of(1990, 1, 1));
        employee2.setHireDate(LocalDate.of(2020, 1, 1));
        employee2.setPhone("1234567890");
        
        assertNotEquals(employee, employee2);
    }

    @Test
    void testHashCode_SameValues() {
        Employee employee2 = new Employee();
        employee2.setFirstName("John");
        employee2.setLastName("Doe");
        employee2.setTitle("Manager");
        employee2.setBirthDate(LocalDate.of(1990, 1, 1));
        employee2.setHireDate(LocalDate.of(2020, 1, 1));
        employee2.setPhone("1234567890");
        
        assertEquals(employee.hashCode(), employee2.hashCode());
    }

    @Test
    void testHashCode_DifferentValues() {
        Employee employee2 = new Employee();
        employee2.setFirstName("Jane");
        employee2.setLastName("Doe");
        employee2.setTitle("Manager");
        employee2.setBirthDate(LocalDate.of(1990, 1, 1));
        employee2.setHireDate(LocalDate.of(2020, 1, 1));
        employee2.setPhone("1234567890");
        
        assertNotEquals(employee.hashCode(), employee2.hashCode());
    }

    @Test
    void testToString() {
        String result = employee.toString();
        assertTrue(result.contains("1"));
    }
}
