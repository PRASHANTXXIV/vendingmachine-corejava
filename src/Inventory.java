import java.util.HashMap;

public class Inventory<T> {
    //coin management & item management will be handle from this class that's why we are using concept of generics.
    //T represent generic Value. which will be the Key of our HashMap.
    //Enum already have inbuilt equals, hashCode and toString method so we dont have to override these methods in Enum
    //But in Item class we have to override above mentioned methods so that our HashMap will work perfectly for custom ojects.
    HashMap<T, Integer> store = new HashMap<>();

    public void addItems(T item)
    {
        store.put(item, store.getOrDefault(item,0)+1);
    }

    public int getQuantity(T item)
    {
        return store.getOrDefault(item,0);
    }

    public void removeQuantity(T item)
    {
        if(store.containsKey(item))
        {
            if(store.get(item)>0)
            {
                store.put(item,store.get(item)-1);
            }
        }
    }

    public boolean hasItem(T item)
    {
        if(store.containsKey(item))
        {
            return true;
        }

        return false;
    }

    public void clearInventory()
    {
        store.clear();
    }

    public void newItem(T item, int quantity)
    {
        store.put(item,quantity);
    }
}
