package com.example.ex_13_1.dto;

import com.example.ex_13_1.model.Account;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRowMapper  implements RowMapper<Account> {

    @Override
    public Account mapRow(ResultSet r, int i) throws SQLException {
        Account a = new Account();

        a.setAmount(r.getBigDecimal("amount"));
        a.setId(r.getLong("id"));
        a.setName(r.getString("name"));

        return a;
    }
}
