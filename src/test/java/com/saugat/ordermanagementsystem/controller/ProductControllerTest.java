package com.saugat.ordermanagementsystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saugat.ordermanagementsystem.service.ProductService;
import com.saugat.ordermanagementsystem.wrapper.CategoryVo;
import com.saugat.ordermanagementsystem.wrapper.ProductVo;
import com.saugat.ordermanagementsystem.wrapper.SupplierVo;
import com.saugat.ordermanagementsystem.wrapper.api.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoSpyBean
    private ProductService productService;

    private ProductVo productVo;
    private SupplierVo supplierVo;
    private CategoryVo categoryVo;

    @BeforeEach
    void setUp() {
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
    void testPingMe() throws Exception {
        mockMvc.perform(get("/product/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("Product"));
    }

    @Test
    void testGet_Success() throws Exception {
        ApiResponse<ProductVo> response = new ApiResponse<>(true, "Data fetched successfully", productVo);
        when(productService.get(1L)).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(get("/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data fetched successfully"))
                .andExpect(jsonPath("$.result.id").value(1))
                .andExpect(jsonPath("$.result.name").value("Test Product"));
    }

    @Test
    void testGetAll_Success() throws Exception {
        List<ProductVo> products = Arrays.asList(productVo);
        ApiResponse<List<ProductVo>> response = new ApiResponse<>(true, "Data fetched successfully", products);
        when(productService.getAll()).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(get("/product/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data fetched successfully"))
                .andExpect(jsonPath("$.result[0].id").value(1))
                .andExpect(jsonPath("$.result[0].name").value("Test Product"));
    }

    @Test
    void testCreate_Success() throws Exception {
        ApiResponse<ProductVo> response = new ApiResponse<>(true, "Data created successfully", productVo);
        when(productService.create(any(ProductVo.class))).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(post("/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productVo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data created successfully"))
                .andExpect(jsonPath("$.result.id").value(1));
    }

    @Test
    void testEdit_Success() throws Exception {
        ApiResponse<ProductVo> response = new ApiResponse<>(true, "Data updated successfully", productVo);
        when(productService.edit(any(ProductVo.class))).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(put("/product")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productVo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data updated successfully"))
                .andExpect(jsonPath("$.result.id").value(1));
    }

    @Test
    void testDelete_Success() throws Exception {
        ApiResponse<Object> response = new ApiResponse<>(true, "Data deleted successfully", null);
        when(productService.delete(1L)).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(delete("/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data deleted successfully"));
    }
}
