package com.saugat.ordermanagementsystem.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saugat.ordermanagementsystem.service.OrderService;
import com.saugat.ordermanagementsystem.wrapper.CustomerVo;
import com.saugat.ordermanagementsystem.wrapper.OrderDetailVo;
import com.saugat.ordermanagementsystem.wrapper.OrderVo;
import com.saugat.ordermanagementsystem.wrapper.api.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoSpyBean
    private OrderService orderService;

    private OrderVo orderVo;
    private CustomerVo customerVo;
    private OrderDetailVo orderDetailVo;

    @BeforeEach
    void setUp() {
        customerVo = new CustomerVo();
        customerVo.setId(1L);
        customerVo.setCompanyName("Test Customer");

        orderDetailVo = new OrderDetailVo();
        orderDetailVo.setId(1L);

        orderVo = new OrderVo();
        orderVo.setId(1L);
        orderVo.setOrderDate(LocalDateTime.now());
        orderVo.setCustomer(customerVo);
        orderVo.setOrderDetail(orderDetailVo);
    }

    @Test
    void testPingMe() throws Exception {
        mockMvc.perform(get("/order/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order"));
    }

    @Test
    void testGet_Success() throws Exception {
        ApiResponse<OrderVo> response = new ApiResponse<>(true, "Data fetched successfully", orderVo);
        when(orderService.get(1L)).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(get("/order/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data fetched successfully"))
                .andExpect(jsonPath("$.result.id").value(1));
    }

    @Test
    void testGetAll_Success() throws Exception {
        List<OrderVo> orders = Arrays.asList(orderVo);
        ApiResponse<List<OrderVo>> response = new ApiResponse<>(true, "Data fetched successfully", orders);
        when(orderService.getAll()).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(get("/order/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data fetched successfully"))
                .andExpect(jsonPath("$.result[0].id").value(1));
    }

    @Test
    void testCreate_Success() throws Exception {
        ApiResponse<OrderVo> response = new ApiResponse<>(true, "Data created successfully", orderVo);
        when(orderService.create(any(OrderVo.class))).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(post("/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(orderVo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data created successfully"))
                .andExpect(jsonPath("$.result.id").value(1));
    }

    @Test
    void testEdit_Success() throws Exception {
        ApiResponse<OrderVo> response = new ApiResponse<>(true, "Data updated successfully", orderVo);
        when(orderService.edit(any(OrderVo.class))).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(put("/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(orderVo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data updated successfully"))
                .andExpect(jsonPath("$.result.id").value(1));
    }

    @Test
    void testDelete_Success() throws Exception {
        ApiResponse<Object> response = new ApiResponse<>(true, "Data deleted successfully", null);
        when(orderService.delete(1L)).thenReturn(ResponseEntity.ok(response));

        mockMvc.perform(delete("/order/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Data deleted successfully"));
    }
}
