package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Inventory;
import com.saugat.ordermanagementsystem.model.Order;
import com.saugat.ordermanagementsystem.model.OrderDetail;
import com.saugat.ordermanagementsystem.model.Product;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.InventoryRepo;
import com.saugat.ordermanagementsystem.repo.OrderRepo;
import com.saugat.ordermanagementsystem.wrapper.InventoryVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private InventoryRepo repo;

    @Mock
    private IBaseMapper<Inventory, InventoryVo> mapper;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private OrderRepo orderRepo;

    @InjectMocks
    private InventoryService inventoryService;

    private Inventory inventory;
    private InventoryVo inventoryVo;
    private Product product;
    private Order order;
    private OrderDetail orderDetail;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Test Product");

        inventory = new Inventory();
        inventory.setId(1L);
        inventory.setProduct(product);
        inventory.setQuantityPerUnit(10L);
        inventory.setUnitPrice(new BigDecimal("100.00"));
        inventory.setUnitsInStock(50L);
        inventory.setLastUpdated(LocalDateTime.now());

        orderDetail = new OrderDetail();
        orderDetail.setId(1L);
        orderDetail.setProduct(product);

        order = new Order();
        order.setId(1L);
        order.setOrderDetail(orderDetail);

        inventoryVo = new InventoryVo();
        inventoryVo.setId(1L);
    }

    @Test
    void testGetServiceName() {
        assertEquals("Inventory", inventoryService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Inventory> repository = inventoryService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Inventory, InventoryVo> mapper = inventoryService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(inventory));
        when(mapper.toDto(inventory)).thenReturn(inventoryVo);

        ResponseEntity<?> response = inventoryService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(inventory);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> inventoryService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Inventory> inventories = Arrays.asList(inventory);
        List<InventoryVo> inventoryVos = Arrays.asList(inventoryVo);

        when(repo.findAll()).thenReturn(inventories);
        when(mapper.toDtos(inventories)).thenReturn(inventoryVos);

        ResponseEntity<?> response = inventoryService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(inventories);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(InventoryVo.class))).thenReturn(inventory);
        when(repo.save(any(Inventory.class))).thenReturn(inventory);
        when(mapper.toDto(inventory)).thenReturn(inventoryVo);

        ResponseEntity<?> response = inventoryService.create(inventoryVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(inventoryVo);
        verify(repo, times(1)).save(inventory);
        verify(mapper, times(1)).toDto(inventory);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(inventory));
        when(mapper.fromDto(any(InventoryVo.class))).thenReturn(inventory);
        when(repo.save(any(Inventory.class))).thenReturn(inventory);
        when(mapper.toDto(inventory)).thenReturn(inventoryVo);

        ResponseEntity<?> response = inventoryService.edit(inventoryVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(inventoryVo);
        verify(repo, times(1)).save(inventory);
        verify(mapper, times(1)).toDto(inventory);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> inventoryService.edit(inventoryVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(inventory));
        doNothing().when(repo).delete(inventory);

        ResponseEntity<?> response = inventoryService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(inventory);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> inventoryService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testHandleOrderCreated_StockAvailable() {
        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));
        when(repo.isStockAvailableByProductId(1L)).thenReturn(true);

        inventoryService.handleOrderCreated(1L);

        verify(orderRepo, times(1)).findById(1L);
        verify(repo, times(1)).isStockAvailableByProductId(1L);
        verify(rabbitTemplate, times(1)).convertAndSend(anyString(), anyString(), any(Object.class));
    }

    @Test
    void testHandleOrderCreated_StockNotAvailable() {
        when(orderRepo.findById(1L)).thenReturn(Optional.of(order));
        when(repo.isStockAvailableByProductId(1L)).thenReturn(false);

        inventoryService.handleOrderCreated(1L);

        verify(orderRepo, times(1)).findById(1L);
        verify(repo, times(1)).isStockAvailableByProductId(1L);
        verify(rabbitTemplate, never()).convertAndSend(anyString(), anyString(), any(Object.class));
    }
}
