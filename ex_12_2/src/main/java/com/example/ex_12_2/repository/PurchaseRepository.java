package com.example.ex_12_2.repository;

import com.example.ex_12_2.model.Purchase;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PurchaseRepository {

    private final JdbcTemplate jdbcTemplate;

    public PurchaseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void storePurchase(Purchase purchase) {

        String sql = "INSERT INTO purchases (product, price) VALUES (?, ?)";

        jdbcTemplate.update(sql, purchase.getProduct(), purchase.getPrice());
    }

    public List<Purchase> findAllPurchases() {

        String sql = "SELECT * FROM purchases";

        RowMapper<Purchase> purchaseRowMapper = (r, i) -> {
            Purchase rowObject = new Purchase();

            rowObject.setId(r.getInt("id"));
            rowObject.setPrice(r.getBigDecimal("price"));
            rowObject.setProduct(r.getString("product"));

            return rowObject;
        };

        return jdbcTemplate.query(sql, purchaseRowMapper);
    }

}
