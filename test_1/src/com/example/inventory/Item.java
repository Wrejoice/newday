package com.example.inventory;

public class Item 
{
    private int id;
    private String name;
    private String Author_name;
    private int total_quantity;
    private int avalibale_quantity;
    private boolean state;

public Item(int id, String name, String Author_name, int total_quantity, int avalibale_quantity, boolean state) 
{
    this.id = id;
    this.name = name;
    this.Author_name = Author_name;
    this.total_quantity = total_quantity;
    this.avalibale_quantity = avalibale_quantity;
    this.state = state;
}
public Item() 
{

}
public int getId()
{
    return id;
}

public String getName()
{
    return name;
}

public String getAuthor_name()
{
    return Author_name;
}

public int getTotal_quantity()
{
    return total_quantity;
}

public int getAvalibale_quantity()
{
    return avalibale_quantity;
}

public boolean getState()
{
    return state;
}

}