package com.example.inventory;

import java.util.Scanner;

public class App
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inventory inven = new inventory();
        Item item1 = new Item(001,"规划未来", "李明博", 13, 2, true);
        Item item2 = new Item(002,"Java编程思想", "Bruce Eckel", 10, 5, true);
        Item item3 = new Item(003,"数据结构与算法", "Robert Lafore", 15, 10, true);
        inven.addItem(item1);
        inven.addItem(item2);
        inven.addItem(item3);
        inven.print();
        int choice = 0;
        while (true){
            System.out.println("请选择要进行的业务：1.添加图书 2.删除图书 3.查询图书 4.查看现有图书 5.退出");
            choice = scanner.nextInt();
            if(choice==5)
                break;
                switch (choice)
                {
                case 1:
                    System.out.println("请输入图书ID：");
                   
                    int id = scanner.nextInt();
                    if(inven.getItem(id) != null)
                    {
                        System.out.println("图书ID已存在，添加失败！");
                        break;
                    }
                    System.out.println("请输入图书名称：");
                    String name = scanner.next();
                    System.out.println("请输入作者名称：");
                    String authorName = scanner.next();
                    System.out.println("请输入图书总数量：");
                    int totalQuantity = scanner.nextInt();
                    System.out.println("请输入图书可借数量：");
                    int availableQuantity = scanner.nextInt();
                    Item newItem = new Item(id, name, authorName, totalQuantity, availableQuantity, true);
                    inven.addItem(newItem);
                    System.out.println("添加成功！");
                    break;
                    case 2:
                    System.out.println("请输入要删除的图书ID：");
                    int removeId = scanner.nextInt();
                    if(inven.getItem(removeId) == null)
                    {
                        System.out.println("未找到该图书。");
                        break;
                    }
                    System.out.println("已删除名为 " + inven.getItem(removeId).getName() + " 的图书。");
                    inven.removeItem(removeId);
                    break;
                    case 3:
                    System.out.println("请输入要查询的图书名称或Id：");
                    if(scanner.hasNextInt())
                        {
                            int Id = scanner.nextInt();
                            if(inven.getItem(Id) == null)
                            {
                                System.out.println("未找到该图书。");
                                break;
                            }else{
                                inven.printItem(inven.getItem(Id)); 
                            }
                          
                        }else{
                            String searchName = scanner.next();
                            if(inven.getItemByName(searchName) == null)
                            {
                                System.out.println("未找到该图书。");
                                break;
                            }else{
                                inven.printItem(inven.getItemByName(searchName));
                            }
                        }
  
                    break;
                    case 4:
                    inven.print();
                    break;
                default:
                    System.out.println("无效的选择，请重新输入。");
                    break;
                }   
            }
        System.out.println("感谢使用图书管理系统！");
        scanner.close();
    }
}
