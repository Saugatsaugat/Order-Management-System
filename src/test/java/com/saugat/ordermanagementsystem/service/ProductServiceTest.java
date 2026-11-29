package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Category;
import com.saugat.ordermanagementsystem.model.Product;
import com.saugat.ordermanagementsystem.model.Supplier;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.ProductRepo;
import com.saugat.ordermanagementsystem.wrapper.CategoryVo;
import com.saugat.ordermanagementsystem.wrapper.ProductVo;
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
class ProductServiceTest {

    @Mock
    private ProductRepo repo;

    @Mock
    private IBaseMapper<Product, ProductVo> mapper;

    @InjectMocks
    private ProductService productService;

    private Product product;
    private ProductVo productVo;
    private Supplier supplier;
    private Category category;
    private SupplierVo supplierVo;
    private CategoryVo categoryVo;

    @BeforeEach
    void setUp() {
        supplier = new Supplier();
        supplier.setId(1L);
        supplier.setCompanyName("Test Supplier");

        category = new Category();
        category.setId(1L);
        category.setName("Test Category");

        product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setSupplier(supplier);
        product.setCategory(category);

        supplierVo = new SupplierVo();
        supplierVo.setId(1L);
        supplierVo.setCompanyName("Test Supplier");

        categoryVo = new CategoryVo();
        categoryVo.setId(1L);
        categoryVo.setName("Test Category");

        productVo = new ProductVo();
        productVo.setId(1L);
        productVo.setName("Test Product");
        productVo.setSupplier(supplierVo);
        productVo.setCategory(categoryVo);
    }

    @Test
    void testGetServiceName() {
        assertEquals("Product", productService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Product> repository = productService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Product, ProductVo> mapper = productService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        when(mapper.toDto(product)).thenReturn(productVo);

        ResponseEntity<?> response = productService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(product);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> productService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Product> products = Arrays.asList(product);
        List<ProductVo> productVos = Arrays.asList(productVo);

        when(repo.findAll()).thenReturn(products);
        when(mapper.toDtos(products)).thenReturn(productVos);

        ResponseEntity<?> response = productService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(products);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(ProductVo.class))).thenReturn(product);
        when(repo.save(any(Product.class))).thenReturn(product);
        when(mapper.toDto(product)).thenReturn(productVo);

        ResponseEntity<?> response = productService.create(productVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(productVo);
        verify(repo, times(1)).save(product);
        verify(mapper, times(1)).toDto(product);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        when(mapper.fromDto(any(ProductVo.class))).thenReturn(product);
        when(repo.save(any(Product.class))).thenReturn(product);
        when(mapper.toDto(product)).thenReturn(productVo);

        ResponseEntity<?> response = productService.edit(productVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(productVo);
        verify(repo, times(1)).save(product);
        verify(mapper, times(1)).toDto(product);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> productService.edit(productVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        doNothing().when(repo).delete(product);

        ResponseEntity<?> response = productService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(product);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> productService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }
}
