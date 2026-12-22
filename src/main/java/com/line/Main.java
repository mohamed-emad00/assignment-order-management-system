package com.line;

import com.line.order.Order;
import com.line.order.OrderItem;
import com.line.payment.CardPayment;
import com.line.payment.CashOnDelivery;
import com.line.payment.PaymentMethod;
import com.line.payment.WalletPayment;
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
    public static void printPaymentMethods(){
        System.out.println("1. COD");
        System.out.println("2. Card");
        System.out.println("3. Wallet");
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
                       System.out.print("Enter Product Id: ");
                       final String productId = scan.nextLine();
                       System.out.print("Enter quantity you went: ");
                       final int quantity = scan.nextInt();
                       scan.nextLine();
                       Order order = store.findOrder(orderId);
                       Product product = store.findProduct(productId);
                       OrderItem  orderItem = order.addItem(product,quantity);
                       System.out.println("Added "+ quantity +" x " + product.getName() + " to " + order.getOrderId() + " Now: quantity " + orderItem.getQuantity() + ", line total " + order.calculateTotal());
                   }
                   case 4 -> {
                       System.out.print("Enter the order Id to remove product from it: ");
                       final String orderId = scan.nextLine();
                       Order order = store.findOrder(orderId);
                       System.out.print("Enter the product id to remove it: ");
                       final String productId = scan.nextLine();
                       order.removeItem(productId);
                       System.out.println("Removed " + productId +" from " + orderId + ". New total: "+order.calculateTotal());
                   }
                   case 5 -> {
                       System.out.print("Enter Order Id to view order details: ");
                       final String orderId = scan.nextLine();
                       Order order = store.findOrder(orderId);
                       System.out.println("----------------------------");
                       System.out.println("Order: " + orderId + "    Customer: " + order.getCustomerName());
                       System.out.println("status: " + order.getStatus() + " ( " + order.getStatus().getLabel() + " )");
                       order.printOrderItems();
                       System.out.println("----------------------------");
                       System.out.println("Order total: " + order.calculateTotal());
                       if(order.isPaid()){
                           System.out.println("Paid With: " + order.getPaymentMethodName());
                           System.out.println("Fee: " + order.getPaymentFee() + " | " + "amount charged: " + order.getAmountPaid());
                       }
                   }
                   case 6 -> {
                       System.out.print("Enter the order id to pay it: ");
                       final String orderId = scan.nextLine();
                       final Order order = store.findOrder(orderId);
                       System.out.println("Order total: " + order.calculateTotal());
                       PaymentMethod paymentMethod = null;
                       byte paymentOption;
                       do{
                           printPaymentMethods();
                           System.out.print("Choose the payment option: ");
                           paymentOption = scan.nextByte();
                           scan.nextLine();
                           switch (paymentOption){
                                case 1->
                                    paymentMethod = new CashOnDelivery();
                                case 2 -> {
                                    System.out.println("--- require card info ---- ");
                                    System.out.print("Enter card holder name: ");
                                    final String name = scan.nextLine();
                                    System.out.print("Enter card number: ");
                                    final String cardNumber = scan.nextLine();
                                    System.out.print("Enter card limit: ");
                                    final double limit = scan.nextDouble();
                                    scan.nextLine();
                                    paymentMethod = new CardPayment(name,cardNumber,limit);
                                }
                                case 3 -> {
                                    System.out.println("------- require wallet info ----");
                                    System.out.print("Enter the phone number: ");
                                    final String phoneNumber = scan.nextLine();
                                    System.out.print("Enter the balance: ");
                                    final double balance = scan.nextDouble();
                                    scan.nextLine();
                                    paymentMethod = new WalletPayment(phoneNumber,balance);
                                }
                               default ->
                                   System.out.println("Incorrect option\nchoose from 1 to 3");

                           }
                           if(paymentMethod != null) {
                               if (order.pay(paymentMethod)) {
                                   System.out.println("Payment successful with " + paymentMethod.getName());
                                   System.out.println("Order total: " + order.calculateTotal() + " | fee: " + order.getPaymentFee() + " | Amount charged: " + order.getAmountPaid());
                                   System.out.println("Order " + orderId + " is now " + order.getStatus());
                               } else {
                                   System.out.println("Payment declined by " + paymentMethod.getName() + "Order " + order.getOrderId() + " is still " + order.getStatus());
                               }
                               break;
                           }else{
                               System.out.println("Error in payment method");
                           }

                       }while (paymentOption != 0);
                   }
                   case 7 -> {
                       System.out.print("Enter the order id to ship it: ");
                       final String orderId = scan.nextLine();
                       final Order order = store.findOrder(orderId);
                       order.ship();
                       System.out.println("Order " + orderId + " is now " + order.getStatus());
                   }
                   case 8 -> {
                       System.out.print("Enter the order id to deliver it: ");
                       final String orderId = scan.nextLine();
                       final Order order = store.findOrder(orderId);
                       order.deliver();
                       System.out.println("Order " + orderId + " is now " + order.getStatus());
                   }
                   case 9 -> {
                       System.out.print("Enter the order id to cancel it: ");
                       final String orderId = scan.nextLine();
                       final Order order = store.findOrder(orderId);
                       double refund = order.cancel();
                       System.out.println("Order " + orderId + " is now " + order.getStatus());
                       if(refund > 0){
                           System.out.println("Refund: " +refund );
                       }
                       if(order.getPaymentFee() > 0){
                           System.out.println("( the payment fee of " + order.getPaymentFee() + " is not refunded )");
                       }
                   }
                   case 10 -> {
                       System.out.println("------ All orders ------");
                       System.out.println("Order ID\tCustomer\tLines\tTotal\tStatus");
                       for(Order order : store.getOrders()){
                           System.out.println(order.getOrderId()
                                   + "\t" + order.getCustomerName()
                                   + "\t\t" + order.getItems().size()
                                   + "\t" + order.calculateTotal()
                                   + "\t" + order.getStatus());
                       }
                       System.out.println("-----------------------");
                   }
                   default ->
                       System.out.println("Invalid option: you must choose from 1 : 10");

               }
           }catch(Exception e){
               System.out.println(e.getMessage());
           }

       }while (option != 0 );
    }
}
