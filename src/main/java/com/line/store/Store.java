package com.line.store;

import com.line.order.Order;
import com.line.order.OrderItem;
import com.line.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private static int nextOrderNumber = 1001;

    private List<Product> catalog = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    public List<Product> getCatalog(){
        return List.copyOf(catalog);
    }
    public void printCatalog(){
        System.out.println("ID\tName\t\t\tPrice\tPricing");
        for(Product product: catalog){
            System.out.println(product.getId()
                    + "\t" + product.getName()
                    + "\t\t" + product.getBasePrice()
                    + "\t" + product.getPricingNote());
        }
    }

    public void addProducts(final List<Product> products){
        this.catalog = products;
    }


    public Product findProduct(String productId){
        productId = productId.trim();
        for(Product product : catalog ){
            if(product.getId().equalsIgnoreCase(productId)){{
                return product;
            }}
        }
        throw new IllegalArgumentException("Product not found with id: " + productId);
    }
    public Order createOrder(String customerName){
        final String orderId = "ORD-" + nextOrderNumber;
        Order order = new Order(orderId,customerName);
        orders.add(order);
        nextOrderNumber++;
        return order;
    }
    public Order findOrder(String orderId){
        orderId = orderId.trim();
        for(Order order:orders){
            if(order.getOrderId().equalsIgnoreCase(orderId)){
                return order;
            }
        }
        throw new IllegalArgumentException("Order not found with id: "+orderId);
    }
    public List<Order> getOrders(){
        return List.copyOf(orders);
    }
}
