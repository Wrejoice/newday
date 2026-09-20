package com.example.inventory;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;


public class inventory {

    private HashMap<Integer, Item> itemsHashMap=new HashMap<>();
    private List<Item>items=new ArrayList<>();


    public void addItem(Item item)
    {
        for(Item somthingItem:items)
        {
            if(item.getId()==somthingItem.getId())
            {
                System.out.println("图书ID已存在，添加失败！");
                return;
            }
        }

        if(itemsHashMap.containsKey(item.getId()))
            {
                System.out.println("图书ID已存在，添加失败！");
                return;
            }
        itemsHashMap.put(item.getId(),item);
        items.add(item);
    }

    public void removeItem(int id)
    {
        itemsHashMap.remove(id);
        items.removeIf(item -> item.getId() == id);
        
        /*for(Item item:items)
        {
            if(item.getId() == id)
            {
                items.remove(item);
                break;
            }
        }*/
    }

    public Item getItem(int id)
    {
        return itemsHashMap.get(id);
    }

    public Item getItemByName(String name)
    {
        for(Item item:items)
        {
            if(item.getName().equals(name))
            {
                return item;
            }
        }
        return null;
    }

    public void sortItemsById()
    {
        items.sort(Comparator.comparingInt(Item::getId));
        // for(int i=1;i<items.size();i++)
        // {
        //     int key=items.get(i).getId();
        //     int j=i-1;
        //     while(j>=0&&items.get(j).getId()>key)
        //     {
        //         items.set(j+1,items.get(j));
        //         j--;
        //     }
        //     items.set(j+1,items.get(key));
        // }

    }

    public void sortItemsByName()
    {
        items.sort(Comparator.comparing(Item::getName));
    }

    public void printItem(Item item)
    {
        
        if (item == null) {
            System.out.println("未找到该图书。");
            return;
        }
        System.out.println("|    ID     |     Name     |     Author Name     |     Total Quantity     |     Available Quantity     |     State     |");
        System.out.printf("|%-11d|%-14s|%-21s|%-24d|%-28d|%-15s|%n", item.getId(), item.getName(), item.getAuthor_name(), item.getTotal_quantity(), item.getAvalibale_quantity(), item.getState());
    }
    public void print()
    {
        sortItemsById();
        System.out.println("|    ID     |     Name     |     Author Name     |     Total Quantity     |     Available Quantity     |     State     |");
        for(Item item:items)
        {
            System.out.printf("|%-11d|%-14s|%-21s|%-24d|%-28d|%-15s|%n", item.getId(), item.getName(), item.getAuthor_name(), item.getTotal_quantity(), item.getAvalibale_quantity(), item.getState());
        }
    }
}
