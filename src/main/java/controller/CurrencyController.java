package controller;

import dao.CurrencyDao;
import entity.Currency;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {

    private CurrencyDao dao = new CurrencyDao();

    public List<Currency> getCurrencies() throws SQLException {
        return dao.getAllCurrencies();
    }

    public double convert(String input, Currency from, Currency to)
            throws SQLException {

        if (from == null || to == null) {
            throw new IllegalArgumentException("Please select currencies.");
        }

        double amount;

        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }

        if (amount < 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }

        double fromRate = dao.getExchangeRate(from.getAbbreviation());
        double toRate = dao.getExchangeRate(to.getAbbreviation());

        return amount / fromRate * toRate;
    }
}