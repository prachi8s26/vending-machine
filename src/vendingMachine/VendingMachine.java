package vendingMachine;

import entity.Inventory;
import entity.Item;
import state.IdleState;
import state.ItemSelectedStat4e;
import state.VendingMachineState;

public class VendingMachine {
    private final static VendingMachine instance = new VendingMachine();
    private final Inventory inventory = new Inventory();
    private VendingMachineState currentVendingMachineState;
    private int balance = 0;
    private String selectedItemCode;

    public VendingMachine(){
        currentVendingMachineState = new IdleState(this);
    }

    public static VendingMachine getInstance(){
        return instance;
    }

    public void insertCoin(coin.Coin coin){
        currentVendingMachineState.insertCoin(coin);
    }

    public Item addItem(String code, String name, int price, int quantity) {
        Item item = new Item(code, name, price);
        inventory.addItem(code, quantity, item);
        return item;
    }

    public void selectItem(String code) {
        currentVendingMachineState.selectItem(code);
    }

    public void dispense() {
        currentVendingMachineState.dispense();
    }

    public void dispenseItem() {
        Item item = inventory.getItem(selectedItemCode);
        if(balance>= item.getPrice() && inventory.isAvailable(selectedItemCode)){

            inventory.dispenceItem(selectedItemCode);
            balance -= item.getPrice();
            System.out.println("Dispensed " + item.getName());
            if(balance > 0){
                System.out.println("Returning balance " + balance);
            }
        }
        reset();
        setState(new IdleState(this));
    }

    public void reset(){
        selectedItemCode = null;
        balance = 0;
    }

    public void setState(VendingMachineState vendingMachineState){
        this.currentVendingMachineState = vendingMachineState;
    }

    public void addBalance(int amount){
        balance += amount;
    }

    public void refundBalance(){
        System.out.println("Refunding balance");
        balance = 0;
    }

    public Item getSelectedItem() {
        return inventory.getItem(selectedItemCode);
    }

    public void setSelectedItemCode(String code) {
        this.selectedItemCode = code;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getBalance() {
        return balance;
    }

}
