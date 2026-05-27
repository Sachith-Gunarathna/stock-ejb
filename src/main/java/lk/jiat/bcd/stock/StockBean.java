package lk.jiat.bcd.stock;

import jakarta.ejb.Stateless;

import java.util.HashMap;
import java.util.Map;

@Stateless
public class StockBean implements StockService{

    private Map<String,Integer> stock = new HashMap<>();

    public StockBean() {
        stock.put("Apple", 25);
        stock.put("Orange", 7);
        stock.put("Banana", 10);
        stock.put("Mango", 15);
        stock.put("Grapes", 12);
        stock.put("Pineapple", 18);
        stock.put("Strawberry", 10);
        stock.put("Watermelon", 15);
        stock.put("Pear", 12);
        stock.put("Peach", 18);
        stock.put("Cherry", 10);
        stock.put("Lemon", 15);
        stock.put("Lime", 12);
        stock.put("Coconut", 18);
        stock.put("Avocado", 10);
        stock.put("Tomato", 15);
        stock.put("Cucumber", 12);
    }

    @Override
    public int getStock(String product) {
        return stock.getOrDefault(product,0);
    }

}
