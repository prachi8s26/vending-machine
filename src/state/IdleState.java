package state;

public class IdleState extends VendingMachineState{
    public IdleState(vendingMachine.VendingMachine machine) {
        super(machine);
    }

    @Override
    public void insertCoin(coin.Coin coin) {
        System.out.println("Please select an item before inserting coin");
    }

    @Override
    public void selectItem(String code) {
        if(!machine.getInventory().isAvailable(code)){
            System.out.println("Item not available");
            return;
        }
        machine.setSelectedItemCode(code);
        machine.setState(new ItemSelectedStat4e(machine));
    }

    @Override
    public void dispense() {
        System.out.println("No Item to dispense");
    }

    @Override
    public void refund() {
        System.out.println("No money to refund");
    }
}
