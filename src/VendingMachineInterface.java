import exceptions.InsufficientFundsException;
import exceptions.NotSufficientChangeException;
import exceptions.SoldOutException;

import java.util.List;

interface VendingMachineInterface {

    int SelectItemGetPrice(Item item) throws SoldOutException;

    void insertCoin(coin c);

    List<coin> collectItemAndChange() throws NotSufficientChangeException, InsufficientFundsException;

    List<coin> refund();

    void reset();

}
