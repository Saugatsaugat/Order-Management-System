package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Employee;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.EmployeeRepo;
import com.saugat.ordermanagementsystem.wrapper.EmployeeVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepo repo;

    @Mock
    private IBaseMapper<Employee, EmployeeVo> mapper;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;
    private EmployeeVo employeeVo;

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

        employeeVo = new EmployeeVo();
        employeeVo.setId(1L);
        employeeVo.setFirstName("John");
        employeeVo.setLastName("Doe");
        employeeVo.setTitle("Manager");
        employeeVo.setBirthDate(LocalDate.of(1990, 1, 1));
        employeeVo.setHireDate(LocalDate.of(2020, 1, 1));
        employeeVo.setPhone("1234567890");
    }

    @Test
    void testGetServiceName() {
        assertEquals("Employee", employeeService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Employee> repository = employeeService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Employee, EmployeeVo> mapper = employeeService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(employee));
        when(mapper.toDto(employee)).thenReturn(employeeVo);

        ResponseEntity<?> response = employeeService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(employee);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> employeeService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Employee> employees = Arrays.asList(employee);
        List<EmployeeVo> employeeVos = Arrays.asList(employeeVo);

        when(repo.findAll()).thenReturn(employees);
        when(mapper.toDtos(employees)).thenReturn(employeeVos);

        ResponseEntity<?> response = employeeService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(employees);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(EmployeeVo.class))).thenReturn(employee);
        when(repo.save(any(Employee.class))).thenReturn(employee);
        when(mapper.toDto(employee)).thenReturn(employeeVo);

        ResponseEntity<?> response = employeeService.create(employeeVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(employeeVo);
        verify(repo, times(1)).save(employee);
        verify(mapper, times(1)).toDto(employee);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(employee));
        when(mapper.fromDto(any(EmployeeVo.class))).thenReturn(employee);
        when(repo.save(any(Employee.class))).thenReturn(employee);
        when(mapper.toDto(employee)).thenReturn(employeeVo);

        ResponseEntity<?> response = employeeService.edit(employeeVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(employeeVo);
        verify(repo, times(1)).save(employee);
        verify(mapper, times(1)).toDto(employee);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> employeeService.edit(employeeVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(employee));
        doNothing().when(repo).delete(employee);

        ResponseEntity<?> response = employeeService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(employee);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> employeeService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }
}
