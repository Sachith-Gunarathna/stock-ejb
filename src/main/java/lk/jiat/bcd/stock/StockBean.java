package lk.jiat.bcd.stock;

import java.util.HashMap;
import java.util.Map;

public class StockBean implements StockService{

    private Map<String,Integer> stock = new HashMap<>();

    public StockBean() {
        stock.put("Apple", 25);
        stock.put("Orange", 7);
        stock.put("Banana", 10);
        stock.put("Mango", 15);
        stock.put("Grapes", 12);
    }

    @Override
    public int getStock(String product) {
        return stock.getOrDefault(product,0);
    }

}
