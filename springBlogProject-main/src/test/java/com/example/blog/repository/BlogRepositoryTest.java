package com.example.blog.repository;

import com.example.blog.model.Blog;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BlogRepositoryTest {

    @Autowired
    private BlogRepository blogRepository;

    @Test
    public void testCreateAndFind() {
        Blog b = new Blog("Test Title", "Test content", "Author A");
        Blog saved = blogRepository.save(b);

        Optional<Blog> found = blogRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Title");
    }
}
