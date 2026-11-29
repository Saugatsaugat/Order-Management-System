package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Shipper;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.ShipperRepo;
import com.saugat.ordermanagementsystem.wrapper.ShipperVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShipperServiceTest {

    @Mock
    private ShipperRepo repo;

    @Mock
    private IBaseMapper<Shipper, ShipperVo> mapper;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private ShipperService shipperService;

    private Shipper shipper;
    private ShipperVo shipperVo;

    @BeforeEach
    void setUp() {
        shipper = new Shipper();
        shipper.setId(1L);
        shipper.setCompanyName("FedEx");
        shipper.setPhone("9876543210");

        shipperVo = new ShipperVo();
        shipperVo.setId(1L);
        shipperVo.setCompanyName("FedEx");
        shipperVo.setPhone("9876543210");
    }

    @Test
    void testGetServiceName() {
        assertEquals("Shipper", shipperService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Shipper> repository = shipperService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Shipper, ShipperVo> mapper = shipperService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(shipper));
        when(mapper.toDto(shipper)).thenReturn(shipperVo);

        ResponseEntity<?> response = shipperService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(shipper);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> shipperService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Shipper> shippers = Arrays.asList(shipper);
        List<ShipperVo> shipperVos = Arrays.asList(shipperVo);

        when(repo.findAll()).thenReturn(shippers);
        when(mapper.toDtos(shippers)).thenReturn(shipperVos);

        ResponseEntity<?> response = shipperService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(shippers);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(ShipperVo.class))).thenReturn(shipper);
        when(repo.save(any(Shipper.class))).thenReturn(shipper);
        when(mapper.toDto(shipper)).thenReturn(shipperVo);

        ResponseEntity<?> response = shipperService.create(shipperVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(shipperVo);
        verify(repo, times(1)).save(shipper);
        verify(mapper, times(1)).toDto(shipper);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(shipper));
        when(mapper.fromDto(any(ShipperVo.class))).thenReturn(shipper);
        when(repo.save(any(Shipper.class))).thenReturn(shipper);
        when(mapper.toDto(shipper)).thenReturn(shipperVo);

        ResponseEntity<?> response = shipperService.edit(shipperVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(shipperVo);
        verify(repo, times(1)).save(shipper);
        verify(mapper, times(1)).toDto(shipper);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> shipperService.edit(shipperVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(shipper));
        doNothing().when(repo).delete(shipper);

        ResponseEntity<?> response = shipperService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(shipper);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> shipperService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testHandleInventoryChecked() {
        shipperService.handleInventoryChecked(1L);

        verify(rabbitTemplate, times(1)).convertAndSend(eq("soms.topic.exchange"), eq("shipper.assigned"), any(Object.class));
    }
}
