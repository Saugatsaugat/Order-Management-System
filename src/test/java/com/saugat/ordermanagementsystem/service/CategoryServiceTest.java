package com.saugat.ordermanagementsystem.service;

import com.saugat.ordermanagementsystem.exceptions.CustomException;
import com.saugat.ordermanagementsystem.mapper.IBaseMapper;
import com.saugat.ordermanagementsystem.model.Category;
import com.saugat.ordermanagementsystem.repo.AbstractRepo;
import com.saugat.ordermanagementsystem.repo.CategoryRepo;
import com.saugat.ordermanagementsystem.wrapper.CategoryVo;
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
class CategoryServiceTest {

    @Mock
    private CategoryRepo repo;

    @Mock
    private IBaseMapper<Category, CategoryVo> mapper;

    @InjectMocks
    private CategoryService categoryService;

    private Category category;
    private CategoryVo categoryVo;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1L);
        category.setName("Electronics");
        category.setDescription("Electronic items");

        categoryVo = new CategoryVo();
        categoryVo.setId(1L);
        categoryVo.setName("Electronics");
        categoryVo.setDescription("Electronic items");
    }

    @Test
    void testGetServiceName() {
        assertEquals("Category", categoryService.getServiceName());
    }

    @Test
    void testGetRepository() {
        AbstractRepo<Category> repository = categoryService.getRepository();
        assertEquals(repo, repository);
    }

    @Test
    void testGetMapper() {
        IBaseMapper<Category, CategoryVo> mapper = categoryService.getMapper();
        assertEquals(this.mapper, mapper);
    }

    @Test
    void testGet_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(category));
        when(mapper.toDto(category)).thenReturn(categoryVo);

        ResponseEntity<?> response = categoryService.get(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).toDto(category);
    }

    @Test
    void testGet_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> categoryService.get(1L));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testGetAll_Success() {
        List<Category> categories = Arrays.asList(category);
        List<CategoryVo> categoryVos = Arrays.asList(categoryVo);

        when(repo.findAll()).thenReturn(categories);
        when(mapper.toDtos(categories)).thenReturn(categoryVos);

        ResponseEntity<?> response = categoryService.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findAll();
        verify(mapper, times(1)).toDtos(categories);
    }

    @Test
    void testCreate_Success() {
        when(mapper.fromDto(any(CategoryVo.class))).thenReturn(category);
        when(repo.save(any(Category.class))).thenReturn(category);
        when(mapper.toDto(category)).thenReturn(categoryVo);

        ResponseEntity<?> response = categoryService.create(categoryVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mapper, times(1)).fromDto(categoryVo);
        verify(repo, times(1)).save(category);
        verify(mapper, times(1)).toDto(category);
    }

    @Test
    void testEdit_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(category));
        when(mapper.fromDto(any(CategoryVo.class))).thenReturn(category);
        when(repo.save(any(Category.class))).thenReturn(category);
        when(mapper.toDto(category)).thenReturn(categoryVo);

        ResponseEntity<?> response = categoryService.edit(categoryVo);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(mapper, times(1)).fromDto(categoryVo);
        verify(repo, times(1)).save(category);
        verify(mapper, times(1)).toDto(category);
    }

    @Test
    void testEdit_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> categoryService.edit(categoryVo));
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void testDelete_Success() {
        when(repo.findById(1L)).thenReturn(Optional.of(category));
        doNothing().when(repo).delete(category);

        ResponseEntity<?> response = categoryService.delete(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(repo, times(1)).findById(1L);
        verify(repo, times(1)).delete(category);
    }

    @Test
    void testDelete_NotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(CustomException.class, () -> categoryService.delete(1L));
        verify(repo, times(1)).findById(1L);
    }
}
