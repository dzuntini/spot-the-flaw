package com.example.blog;

import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ArticleSummary> listPublished() {
        return repository.findAll().stream()
                .filter(Article::isPublished)
                .sorted(Comparator.comparing(Article::getPublicationDate).reversed())
                .map(article -> new ArticleSummary(
                        article.getId(),
                        article.getTitle(),
                        article.getAuthor().getName(),
                        article.getComments().size()))
                .toList();
    }
}
