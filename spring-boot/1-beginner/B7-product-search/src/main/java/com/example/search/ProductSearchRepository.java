package com.example.search;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProductSearchRepository {

    private final JdbcTemplate jdbc;

    public ProductSearchRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Product> search(String text, String sort) {
        String sql = "SELECT id, name, price FROM product"
                + " WHERE visible = TRUE AND LOWER(name) LIKE '%" + text.toLowerCase() + "%'"
                + " ORDER BY " + sort;
        return jdbc.query(sql, (rs, row) ->
                new Product(rs.getInt("id"), rs.getString("name"), rs.getBigDecimal("price")));
    }
}
