package com.example.inventory;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;


public class inventory {

    private HashMap<Integer, Item> itemsHashMap=new HashMap<>();
    private List<Item>items=new ArrayList<>();
//    在这个方法中其实不需要两个表，两个表在编写的时候更加复杂且容易出错，可以只使用 hashmap 完成所有的排序输出的方法
//    具体为在需要排序输出时候用 hashmap 创建一个临时的 ArrayList，如 List<Item>templist = new ArrayList<>(hashmap.values());
//    这个方法可以临时创建一个 list 表并且读取 hashmap 这个表中的相关信息将其存储到临时 list 表中，后续的排序和输出都可以在这个方法中使用临时 list 解决
//    若有增删改查相关要求可以在 hashmap 中使用 containsKey 或者 直接取值的方法进行修改，相比于 list 的遍历更加的快捷

    public void addItem(Item item)
    {
//        for(Item somthingItem:items)
//        {
//            if(item.getId()==somthingItem.getId())
//            {
//                System.out.println("图书ID已存在，添加失败！");
//                return;
//            }
//        }

        if(itemsHashMap.containsKey(item.getId()))
            {
                System.out.println("图书ID已存在，添加失败！");
                return;
            }
        itemsHashMap.put(item.getId(),item);
//        items.add(item);
    }
    //添加变量到表中，使用 hashmap 用于统计当前的表中的所有变量的 id 进行一个一个的比对，另一种方法是使用 hashmap 中自带的方法 containsKey（）直接比对表中所有变量的 key 值，如果有匹配的则返回 true 否则为 false

    public void removeItem(int id)
    {
        itemsHashMap.remove(id);
//        items.removeIf(item -> item.getId() == id);
        
        /*for(Item item:items)
        {
            if(item.getId() == id)
            {
                items.remove(item);
                break;
            }
        }*/
    }
//    对于这个移除表中元素的方法具体为直接移除表中的对应的变量，可直接使用 hashmap 中自带的方法完成 remove，也可以直接循环遍历整个表
//    或者有另一种方法，调用hashmap中的 removeif（）此方法的，此方法的括号内为 lambda 写法的简写，意为在表 items 中便利所有的Item item 元素，当满足后面的条件是就删除当前的元素
//    此方法更加的高效和简单，感觉更加好用


    public Item getItem(int id)
    {
        return itemsHashMap.get(id);
    }

    public Item getItemByName(String name)
    {
//        for(Item item:items)
//        {
//            if(item.getName().equals(name))
//            {
//                return item;
//            }
//        }
//      }
        for(Item item : itemsHashMap.values())
            {
                if(item.getName().equals(name)) {
                    return item;
                }
            }

        return null;
    }

    public void sortItemsById()
    {
//        items.sort(Comparator.comparingInt(Item::getId));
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
        List <Item> templist = new ArrayList<>(itemsHashMap.values());
        templist.sort(Comparator.comparingInt(Item::getId));

    }

    public void sortItemsByName()
    {
//        items.sort(Comparator.comparing(Item::getName));

        List<Item> templist = new ArrayList<>(itemsHashMap.values());
        templist.sort(Comparator.comparing(Item::getName));
    }

    private void printHeader()
    {
        System.out.printf("|%-11s|%-14s|%-21s|%-24s|%-28s|%-15s|%n",
                "ID", "Name", "Author Name", "Total Quantity", "Available Quantity", "State");
    }

    private void printRow(Item item)
    {
        System.out.printf("|%-11d|%-14s|%-21s|%-24d|%-28d|%-15s|%n",
                item.getId(), item.getName(), item.getAuthor_name(),
                item.getTotal_quantity(), item.getAvalibale_quantity(), item.getState());
    }

    public void printItem(Item item)
    {
        if (item == null) {
            System.out.println("未找到该图书。");
            return;
        }
        printHeader();
        printRow(item);
    }

    public void print()
    {

    }
}
