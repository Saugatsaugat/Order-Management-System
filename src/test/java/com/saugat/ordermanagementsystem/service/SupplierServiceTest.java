package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Supplier;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.SupplierRepo;
import com.saugat.ordermanagementsystem.wrapper.SupplierVo;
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
class SupplierServiceTest {

    @Mock
    private SupplierRepo repo;

    @Mock
    private IBaseMapper<Supplier, SupplierVo> mapper;

    @InjectMocks
    private SupplierService supplierService;

    private Supplier supplier;
    private SupplierVo supplierVo;

    @BeforeEach
    void setUp() {
        supplier = new Supplier();
        supplier.setId(1L);
        supplier.setCompanyName("Test Supplier");
        supplier.setContactName("John Doe");
        supplier.setPhone("1234567890");
        supplier.setCountry("USA");

        supplierVo = new SupplierVo();
        supplierVo.setId(1L);
        supplierVo.setCompanyName("Test Supplier");
        supplierVo.setContactName("John Doe");
        supplierVo.setPhone("1234567890");
        supplierVo.setCountry("USA");
    }

    @Test
    void testGetServiceName() {
        assertEquals("Supplier", supplierService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Supplier> repository = supplierService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Supplier, SupplierVo> mapper = supplierService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(supplier));
        when(mapper.toDto(supplier)).thenReturn(supplierVo);

        ResponseEntity<?> response = supplierService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(supplier);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> supplierService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Supplier> suppliers = Arrays.asList(supplier);
        List<SupplierVo> supplierVos = Arrays.asList(supplierVo);

        when(repo.findAll()).thenReturn(suppliers);
        when(mapper.toDtos(suppliers)).thenReturn(supplierVos);

        ResponseEntity<?> response = supplierService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(suppliers);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(SupplierVo.class))).thenReturn(supplier);
        when(repo.save(any(Supplier.class))).thenReturn(supplier);
        when(mapper.toDto(supplier)).thenReturn(supplierVo);

        ResponseEntity<?> response = supplierService.create(supplierVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(supplierVo);
        verify(repo, times(1)).save(supplier);
        verify(mapper, times(1)).toDto(supplier);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(supplier));
        when(mapper.fromDto(any(SupplierVo.class))).thenReturn(supplier);
        when(repo.save(any(Supplier.class))).thenReturn(supplier);
        when(mapper.toDto(supplier)).thenReturn(supplierVo);

        ResponseEntity<?> response = supplierService.edit(supplierVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(supplierVo);
        verify(repo, times(1)).save(supplier);
        verify(mapper, times(1)).toDto(supplier);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> supplierService.edit(supplierVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(supplier));
        doNothing().when(repo).delete(supplier);

        ResponseEntity<?> response = supplierService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(supplier);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> supplierService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }
}
