package com.line;

import com.line.order.Order;
import com.line.order.OrderItem;
import com.line.product.BulkProduct;
import com.line.product.FragileProduct;
import com.line.product.Product;
import com.line.product.RegularProduct;
import com.line.store.Store;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void initData(final Store store){
        Product product1 = new RegularProduct("P1","Wireless Mouse",350.0);
        Product product2 = new BulkProduct("P2","USB-C Cable",120.0,5,10);
        Product product3 = new FragileProduct("P3","Glass Vase",480.0,30.0);
        Product product4 = new BulkProduct("P4","Notebook A5",45.00,10,15);
        Product product5 = new RegularProduct("P5","Desk Lamp",900.0);
        Product product6 = new FragileProduct("P6","Ceramic Mug Set",260.0,20.0);
        store.addProducts(List.of(product1,product2,product3,product4,product5,product6));
    }
    public static void printMenu(){
        System.out.println("===== ShopEase Order Manager =====\n" +
                "1. View products \n" +
                "2. Create new order \n" +
                "3. Add product to order \n" +
                "4. Remove product from order \n" +
                "5. View order details \n" +
                "6. Pay for order \n" +
                "7. Ship order \n" +
                "8. Mark order as delivered \n" +
                "9. Cancel order \n" +
                "10. View all orders \n" +
                "0. Exi");
    }

    static void main() {
       final Store store = new Store();
       final Scanner scan = new Scanner(System.in);
       initData(store);
       int option = 0;
       do{
           try {
               printMenu();
               System.out.print("Choose an option:");
               option = Integer.parseInt(scan.nextLine());
               switch (option) {
                   case 1 -> {
                       System.out.println("----------- Product Catalog ---------");
                       store.printCatalog();
                   }
                   case 2 -> {
                       System.out.print("Enter the customer name: ");
                       final String name = scan.nextLine();
                       Order order = store.createOrder(name);
                       System.out.println( "Order "+ order.getOrderId() + " created for " +name +". Status: " + order.getStatus() );
                   }
                   case 3 -> {
                       System.out.print("Enter Order Id: ");
                       final String orderId = scan.nextLine();
                       System.out.println("Enter Product Id: ");
                       final String productId = scan.nextLine();
                       System.out.println("Enter quantity you went: ");
                       final int quantity = scan.nextInt();
                       Order order = store.findOrder(orderId);
                       Product product = store.findProduct(productId);
                       OrderItem  orderItem = order.addItem(product,quantity);
                       System.out.println("Added 5 x " + product.getName() + " to " + order.getOrderId() + " Now: quantity " + orderItem.getQuantity() + ", line total " + order.calculateTotal());
                   }
                   case 4 -> {
                       System.out.println("Enter the order Id");
                   }
                   case 5 -> {

                   }
                   case 6 -> {

                   }
                   case 7 -> {

                   }
                   case 8 -> {

                   }
                   case 9 -> {

                   }
                   case 10 -> {

                   }
                   default -> {
                       System.out.println("Invalid option: you must choose from 1 : 10");
                   }
               }
           }catch(Exception e){
               System.out.println(e.getMessage());
           }

       }while (option != 0 );
    }
}
