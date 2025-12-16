package state;

public class DispensingState extends VendingMachineState{
    public DispensingState(vendingMachine.VendingMachine machine) {
        super(machine);
    }

    @Override
    public void insertCoin(coin.Coin coin) {
        System.out.println("Currently dispensing please wait");
    }

    @Override
    public void selectItem(String code) {
        System.out.println("Currently dispensing please wait");
    }

    @Override
    public void dispense() {
//        already triggered
    }

    @Override
    public void refund() {
        System.out.println("Currently dispensing please wait");
    }
}
