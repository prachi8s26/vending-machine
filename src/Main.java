import vendingMachine.VendingMachine;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Starting vending machine");

        VendingMachine machine = VendingMachine.getInstance();

        machine.addItem("1", "chai", 10, 10);
        machine.addItem("2", "Pepsi", 25, 10);
        machine.addItem("3", "Water", 25, 10);

        System.out.println("Vending machine is ready");
        System.out.println("\n--- Step 1: Select an item ---");
        machine.selectItem("1");

        System.out.println("\n--- Step 2: Insert coins ---");
        machine.insertCoin(coin.Coin.DIME);
        machine.insertCoin(coin.Coin.NICKLE);


        System.out.println("\n--- Step 3: DISPNESE ITEM ---");
        machine.dispense();


    }
}