package org.example;

public class StockChange {
    private final String stockName;
    private final String propertyName;
    private final String oldValue;
    private final String newValue;

    public StockChange(String stockName, String propertyName, String oldValue, String newValue) {
        this.stockName = stockName;
        this.propertyName = propertyName;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public String getStockName() {
        return stockName;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public String getOldValue() {
        return oldValue;
    }

    public String getNewValue() {
        return newValue;
    }
}
