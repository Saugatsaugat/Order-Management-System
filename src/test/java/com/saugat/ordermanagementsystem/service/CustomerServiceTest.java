package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Customer;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.CustomerRepo;
import com.saugat.ordermanagementsystem.wrapper.CustomerVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepo repo;

    @Mock
    private IBaseMapper<Customer, CustomerVo> mapper;

    @InjectMocks
    private CustomerService customerService;

    private Customer customer;
    private CustomerVo customerVo;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setId(1L);
        customer.setCompanyName("Test Company");
        customer.setContactName("John Doe");
        customer.setPhone("1234567890");

        customerVo = new CustomerVo();
        customerVo.setId(1L);
        customerVo.setCompanyName("Test Company");
        customerVo.setContactName("John Doe");
        customerVo.setPhone("1234567890");
    }

    @Test
    void testGetServiceName() {
        assertEquals("Customer", customerService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Customer> repository = customerService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Customer, CustomerVo> mapper = customerService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(customer));
        when(mapper.toDto(customer)).thenReturn(customerVo);

        ResponseEntity<?> response = customerService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(customer);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> customerService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Customer> customers = Arrays.asList(customer);
        List<CustomerVo> customerVos = Arrays.asList(customerVo);

        when(repo.findAll()).thenReturn(customers);
        when(mapper.toDtos(customers)).thenReturn(customerVos);

        ResponseEntity<?> response = customerService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(customers);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(CustomerVo.class))).thenReturn(customer);
        when(repo.save(any(Customer.class))).thenReturn(customer);
        when(mapper.toDto(customer)).thenReturn(customerVo);

        ResponseEntity<?> response = customerService.create(customerVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(customerVo);
        verify(repo, times(1)).save(customer);
        verify(mapper, times(1)).toDto(customer);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(customer));
        when(mapper.fromDto(any(CustomerVo.class))).thenReturn(customer);
        when(repo.save(any(Customer.class))).thenReturn(customer);
        when(mapper.toDto(customer)).thenReturn(customerVo);

        ResponseEntity<?> response = customerService.edit(customerVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(customerVo);
        verify(repo, times(1)).save(customer);
        verify(mapper, times(1)).toDto(customer);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> customerService.edit(customerVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(customer));
        doNothing().when(repo).delete(customer);

        ResponseEntity<?> response = customerService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(customer);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> customerService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }
}
