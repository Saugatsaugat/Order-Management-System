package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.mapper.OrderDetailMapper;
import com.saugat.ordermanagementsystem.mapper.OrderMapper;
import com.saugat.ordermanagementsystem.model.Customer;
import com.saugat.ordermanagementsystem.model.Order;
import com.saugat.ordermanagementsystem.model.OrderDetail;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.OrderDetailRepo;
import com.saugat.ordermanagementsystem.repo.OrderRepo;
import com.saugat.ordermanagementsystem.wrapper.CustomerVo;
import com.saugat.ordermanagementsystem.wrapper.OrderDetailVo;
import com.saugat.ordermanagementsystem.wrapper.OrderVo;
import com.saugat.ordermanagementsystem.wrapper.api.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepo repo;

    @Mock
    private OrderMapper mapper;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private OrderDetailRepo orderDetailRepo;

    @Mock
    private OrderDetailMapper orderDetailMapper;

    @InjectMocks
    private OrderService orderService;

    private Order order;
    private OrderVo orderVo;
    private OrderDetail orderDetail;
    private OrderDetailVo orderDetailVo;
    private Customer customer;
    private CustomerVo customerVo;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setId(1L);

        orderDetail = new OrderDetail();
        orderDetail.setId(1L);

        order = new Order();
        order.setId(1L);
        order.setOrderDate(LocalDateTime.now());
        order.setCustomer(customer);
        order.setOrderDetail(orderDetail);

        customerVo = new CustomerVo();
        customerVo.setId(1L);

        orderDetailVo = new OrderDetailVo();
        orderDetailVo.setId(1L);

        orderVo = new OrderVo();
        orderVo.setId(1L);
        orderVo.setOrderDate(LocalDateTime.now());
        orderVo.setCustomer(customerVo);
        orderVo.setOrderDetail(orderDetailVo);
    }

    @Test
    void testGetServiceName() {
        assertEquals("Order", orderService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Order> repository = orderService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Order, OrderVo> mapper = orderService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(order));
        when(mapper.toDto(order)).thenReturn(orderVo);

        ResponseEntity<?> response = orderService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(order);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> orderService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Order> orders = Arrays.asList(order);
        List<OrderVo> orderVos = Arrays.asList(orderVo);

        when(repo.findAll()).thenReturn(orders);
        when(mapper.toDtos(orders)).thenReturn(orderVos);

        ResponseEntity<?> response = orderService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(orders);
    }

    @Test
    void testCreate_Success() {
        OrderDetail savedOrderDetail = new OrderDetail();
        savedOrderDetail.setId(1L);

        Order savedOrder = new Order();
        savedOrder.setId(1L);
        savedOrder.setOrderDetail(savedOrderDetail);

        OrderVo savedOrderVo = new OrderVo();
        savedOrderVo.setId(1L);

        when(orderDetailMapper.fromDto(any(OrderDetailVo.class))).thenReturn(orderDetail);
        when(orderDetailRepo.save(any(OrderDetail.class))).thenReturn(savedOrderDetail);
        when(orderDetailMapper.toDto(any(OrderDetail.class))).thenReturn(orderDetailVo);
        when(mapper.fromDto(any(OrderVo.class))).thenReturn(order);
        when(repo.save(any(Order.class))).thenReturn(savedOrder);
        when(mapper.toDto(any(Order.class))).thenReturn(savedOrderVo);

        ResponseEntity<ApiResponse<OrderVo>> response = orderService.create(orderVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Data created successfully", response.getBody().getMessage());
        
        verify(orderDetailMapper, times(1)).fromDto(orderDetailVo);
        verify(orderDetailRepo, times(1)).save(any(OrderDetail.class));
        verify(orderDetailMapper, times(1)).toDto(any(OrderDetail.class));
        verify(mapper, times(1)).fromDto(any(OrderVo.class));
        verify(repo, times(1)).save(any(Order.class));
        verify(mapper, times(1)).toDto(any(Order.class));
        verify(rabbitTemplate, times(1)).convertAndSend(anyString(), anyString(), any(Object.class));
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(order));
        when(mapper.fromDto(any(OrderVo.class))).thenReturn(order);
        when(repo.save(any(Order.class))).thenReturn(order);
        when(mapper.toDto(order)).thenReturn(orderVo);

        ResponseEntity<?> response = orderService.edit(orderVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(orderVo);
        verify(repo, times(1)).save(order);
        verify(mapper, times(1)).toDto(order);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> orderService.edit(orderVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(order));
        doNothing().when(repo).delete(order);

        ResponseEntity<?> response = orderService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(order);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> orderService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }
}
