package org.example;

public class DetailedInvestor implements IDetailedInvestor {
    private final String investorName;

    public DetailedInvestor(String investorName, StockSubscriber stock) {
        this.investorName = investorName;
        stock.subscribeDetailed(this);
    }

    @Override
    public void update(StockChange change) {
        System.out.println(investorName + " notified: " + change.getStockName() + " " + change.getPropertyName() + " changed from " + change.getOldValue() + " to " + change.getNewValue());
    }
}
