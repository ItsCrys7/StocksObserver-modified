package org.example;

public class Main {
    public static void main(String[] args){
        AmazonStock amzStock = new AmazonStock("$", 1000);

        PrivateInvestor johnDoeInvestor = new PrivateInvestor("John Doe", amzStock);
        PublicInvestor vooInvestor = new PublicInvestor("VOO", amzStock);
        DetailedInvestor analystInvestor = new DetailedInvestor("Analyst", amzStock);

        amzStock.set_price(1001);
        amzStock.unsubscribe(johnDoeInvestor);
        amzStock.set_price(1000);
        amzStock.unsubscribe(vooInvestor);

        amzStock.subscribe(johnDoeInvestor);

        amzStock.set_currency("EUR");

        amzStock.set_price(1002);

        amzStock.unsubscribeDetailed(analystInvestor);

        // 1. Identify wrong dependencies
        //    Investors were tightly coupled to a single notification style; separated simple vs detailed observers via interfaces.
        // 2. Improve code
        //    Added structured change payloads and explicit subscribe/unsubscribe flows for detailed observers.
        // 3. Implement both versions of Observer, one that only sends the notification and the other that also sends info about what has changed
        //    Implemented IDetailedInvestor + StockChange to deliver change details alongside simple notifications.

        // 4. Think what other pattern(s) could be used to make code as SOLID as possible
    }
}
