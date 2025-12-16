package state;
import vendingMachine.VendingMachine;

public abstract class VendingMachineState {
    VendingMachine machine;

    VendingMachineState(VendingMachine machine){
        this.machine = machine;
    }

    public abstract void insertCoin(coin.Coin coin);
    public abstract void selectItem(String code);
    public abstract void dispense();
    public abstract void refund();

}
