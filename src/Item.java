//this is my item class. basically class which will define my item.
//constructor is binding the name and price of the item.
//following encapsulation principle where class Variables and class methods are binded together in a Class.
//so this class will only handle operations related to item creation.
public enum Item {
    COKE("coke",25),
    PEPSI("pepsi",25),
    MONSTER("monster",50),
    FANTA("fanta",25);

    private final String itemName;
    private final int itemCost;

    Item(String itemName, int itemCost)
    {
        this.itemName = itemName;
        this.itemCost = itemCost;
    }

    public String getItemName() {
        return itemName;
    }

    public int getItemCost() {
        return itemCost;
    }
}
