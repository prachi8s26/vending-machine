package entity;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<String, Item> itemMap = new HashMap<String, Item>();
    private Map<String, Integer> stockMap = new HashMap<>();
    public Inventory(){
    }

    public void addItem(String code,int quantity, Item item){
        this.itemMap.put(code, item);
        this.stockMap.put(code, quantity);
    }

    public Item getItem(String code){
        return this.itemMap.get(code);
    }

    public boolean isAvailable(String code){
        return stockMap.getOrDefault(code, 0) > 0;
    }

    public void dispenceItem(String code){
        stockMap.put(code, stockMap.get(code) - 1);
    }

}
