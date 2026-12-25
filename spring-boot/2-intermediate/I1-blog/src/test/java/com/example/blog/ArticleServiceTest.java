package com.example.blog;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ArticleServiceTest {

    @Autowired
    private ArticleService service;
    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void listsOnlyPublishedArticles() {
        Author alice = authorRepository.save(new Author("Alice"));
        Article published = new Article("Spring", alice, true, LocalDate.of(2026, 1, 10));
        published.addComment("Thanks!");
        articleRepository.save(published);
        articleRepository.save(new Article("Draft", alice, false, null));

        List<ArticleSummary> result = service.listPublished();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).author()).isEqualTo("Alice");
        assertThat(result.get(0).commentCount()).isEqualTo(1);
    }
}
