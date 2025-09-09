import exceptions.InsufficientFundsException;
import exceptions.NotSufficientChangeException;
import exceptions.SoldOutException;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine implements VendingMachineInterface{
    private Inventory<Item> itemInventory = new Inventory<>();
    private Inventory<coin> coinInventory = new Inventory<>();
    private Item currentItem;
    private int currentPurse;

    public VendingMachine()
    {
        initialize();
    }

    private void initialize()
    {
        for(Item i : Item.values())
        {
            itemInventory.newItem(i,10);
        }

        for(coin c : coin.values())
        {
            coinInventory.newItem(c,10);
        }
    }

    public int SelectItemGetPrice(Item item) throws SoldOutException
    {
        if(itemInventory.hasItem(item))
        {
            currentItem = item;
            return item.getItemCost();
        }

        throw new SoldOutException("Current " + item.getItemName() + " is not present in the Inventory");

    }

    public void insertCoin(coin c)
    {
        currentPurse = currentPurse + c.getCoinValue();
        coinInventory.addItems(c);
    }

    public List<coin> collectItemAndChange() throws NotSufficientChangeException, InsufficientFundsException
    {
        if(currentItem==null)
        {
            System.out.println("please Select an item");
            return refund();
        }

        int currentPrice = currentItem.getItemCost();
        if(currentPrice<=currentPurse)
        {
            int diff =  currentPurse - currentPrice;
            if(hasChange(diff))
            {
                itemInventory.removeQuantity(currentItem);
                List<coin> result = change(diff);
                resetTransaction();
                return result;
            }
            else
            {
                throw new NotSufficientChangeException("We dont have sufficient change");
            }

        }
        else
        {
            int diff = currentPrice - currentPurse;
            throw new InsufficientFundsException("Please add " + diff + "Rs. more to funds");
        }
    }

    private boolean hasChange(int n)
    {
        int remaining = 0;
        for(coin c : coin.values())
        {
            remaining = remaining + c.getCoinValue()*coinInventory.getQuantity(c);
        }

        return remaining>=n;
    }

    private List<coin> change(int diff) {
        List<coin> result = new ArrayList<>();
        if (diff > 0) {
            int temp = diff;
            while (temp > 0) {
                if (temp >= coin.FIVE.getCoinValue() && coinInventory.hasItem(coin.FIVE)) {
                    result.add(coin.FIVE);
                    coinInventory.removeQuantity(coin.FIVE);
                    temp = temp - coin.FIVE.getCoinValue();
                } else if (temp >= coin.TEN.getCoinValue() && coinInventory.hasItem(coin.TEN)) {
                    result.add(coin.TEN);
                    coinInventory.removeQuantity(coin.TEN);
                    temp = temp - coin.TEN.getCoinValue();
                } else if (temp >= coin.HUNDRED.getCoinValue() && coinInventory.hasItem(coin.HUNDRED)) {
                    result.add(coin.HUNDRED);
                    coinInventory.removeQuantity(coin.HUNDRED);
                    temp = temp - coin.HUNDRED.getCoinValue();
                } else if (temp >= coin.TWOHUNDRED.getCoinValue() && coinInventory.hasItem(coin.TWOHUNDRED)) {
                    result.add(coin.TWOHUNDRED);
                    coinInventory.removeQuantity(coin.TWOHUNDRED);
                    temp = temp - coin.TWOHUNDRED.getCoinValue();
                } else if (temp >= coin.FIVEHUNDRED.getCoinValue() && coinInventory.hasItem(coin.FIVEHUNDRED)) {
                    result.add(coin.FIVEHUNDRED);
                    coinInventory.removeQuantity(coin.FIVEHUNDRED);
                    temp = temp - coin.FIVEHUNDRED.getCoinValue();
                } else if (temp >= coin.TWOTHOUSAND.getCoinValue() && coinInventory.hasItem(coin.TWOTHOUSAND)) {
                    result.add(coin.TWOTHOUSAND);
                    coinInventory.removeQuantity(coin.TWOTHOUSAND);
                    temp = temp - coin.TWOTHOUSAND.getCoinValue();
                } else {
                    System.err.println("Exact change is not present");
                    break;
                }

            }

        }
        return result;
    }

    public List<coin> refund()
    {
        List<coin> refundList = change(currentPurse);
        resetTransaction();
        return refundList;
    }

    public void reset()
    {
        itemInventory.clearInventory();
        coinInventory.clearInventory();
        resetTransaction();
        initialize();
    }

    private void resetTransaction()
    {
        currentPurse = 0;
        currentItem = null;
    }

    public void printStats()
    {
        System.out.println("\n--- Machine Stats ---");
        System.out.println("Item Inventory: ");
        for (Item i : Item.values()) {
            System.out.println("  " + i.getItemName() + ": " + itemInventory.getQuantity(i));
        }
        System.out.println("Cash Inventory: ");
        for (coin c : coin.values()) {
            System.out.println("  " + c.name() + ": " + coinInventory.getQuantity(c));
        }
        System.out.println("--------------------");
    }
}
