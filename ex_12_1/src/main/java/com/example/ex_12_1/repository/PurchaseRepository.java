package com.example.ex_12_1.repository;

import com.example.ex_12_1.model.Purchase;
import org.springframework.stereotype.Repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;

@Repository
public class PurchaseRepository {

    private final JdbcTemplate jdbc;

    public PurchaseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void storePurchase(Purchase purchase) {

        String sql = "INSERT INTO purchases (product, price) VALUES (?, ?)";

        jdbc.update(sql, purchase.getProduct(), purchase.getPrice());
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

        return jdbc.query(sql, purchaseRowMapper);
    }
}
