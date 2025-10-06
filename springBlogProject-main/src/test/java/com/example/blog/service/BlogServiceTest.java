package com.example.blog.service;

import com.example.blog.exception.ResourceNotFoundException;
import com.example.blog.model.Blog;
import com.example.blog.repository.BlogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class BlogServiceTest {

    @Mock
    private BlogRepository blogRepository;

    @InjectMocks
    private BlogServiceImpl blogService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateBlog() {
        Blog b = new Blog("T", "C", "A");
        when(blogRepository.save(any())).thenReturn(b);

        Blog saved = blogService.createBlog(b);
        assertThat(saved.getTitle()).isEqualTo("T");
        verify(blogRepository, times(1)).save(b);
    }

    @Test
    public void testGetAllBlogs() {
        Blog b = new Blog("T", "C", "A");
        when(blogRepository.findAll()).thenReturn(List.of(b));

        List<Blog> all = blogService.getAllBlogs();
        assertThat(all).hasSize(1);
    }

    @Test
    public void testUpdateBlog_notFound() {
        when(blogRepository.findById(1L)).thenReturn(Optional.empty());
        Blog updated = new Blog("new", "content", "author");
        assertThrows(ResourceNotFoundException.class, () -> blogService.updateBlog(1L, updated));
    }

    @Test
    public void testDeleteBlog_notFound() {
        when(blogRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> blogService.deleteBlog(2L));
    }
}
