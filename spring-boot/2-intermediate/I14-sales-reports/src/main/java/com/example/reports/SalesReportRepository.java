package com.example.reports;

import java.math.BigDecimal;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SalesReportRepository {

    private final JdbcTemplate jdbc;

    public SalesReportRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int numberOfSales() {
        return jdbc.queryForObject("""
                SELECT COUNT(*) FROM sale
                WHERE country = 'FR' AND status IN (3, 4) AND agency_id IN (1, 2, 3, 4, 5)
                  AND sale_date BETWEEN DATE '2026-01-01' AND DATE '2026-12-31'
                """, Integer.class);
    }

    public BigDecimal revenueBeforeTax() {
        return jdbc.queryForObject("""
                SELECT CAST(COALESCE(SUM(total), 0) / 1.20 AS DECIMAL(10, 2)) FROM sale
                WHERE country = 'FR' AND status = 3 AND agency_id IN (1, 2, 3, 4, 5)
                  AND sale_date BETWEEN DATE '2026-01-01' AND DATE '2026-12-31'
                """, BigDecimal.class);
    }

    public Integer bestAgency() {
        return jdbc.queryForObject("""
                SELECT agency_id FROM sale
                WHERE country = 'FR' AND status = 3 AND agency_id IN (1, 2, 3, 5)
                  AND sale_date BETWEEN DATE '2026-01-01' AND DATE '2026-12-31'
                GROUP BY agency_id ORDER BY SUM(total) DESC LIMIT 1
                """, Integer.class);
    }
}
