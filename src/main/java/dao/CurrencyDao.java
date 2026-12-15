package dao;

import datasource.MariaDbConnection;
import entity.Currency;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public List<Currency> getAllCurrencies() throws SQLException {

        List<Currency> currencies = new ArrayList<>();

        Connection conn = MariaDbConnection.getConnection();

        String sql = "SELECT abbreviation, name, rate FROM currency";

        try (Statement statement = conn.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            while (rs.next()) {
                String abbreviation = rs.getString("abbreviation");
                String name = rs.getString("name");
                double rate = rs.getDouble("rate");

                currencies.add(new Currency(abbreviation, name, rate));
            }
        }

        return currencies;
    }

    public double getExchangeRate(String abbreviation) throws SQLException {

        Connection conn = MariaDbConnection.getConnection();

        String sql = "SELECT rate FROM currency WHERE abbreviation = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, abbreviation);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble("rate");
                }
            }
        }

        throw new SQLException("Currency not found.");
    }
}