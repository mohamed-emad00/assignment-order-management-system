package com.line.order;

import com.line.payment.PaymentMethod;
import com.line.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private String customerName;
    private List<OrderItem> items;
    private OrderStatus status;
    private String paymentMethodName;
    private double paymentFee;
    private double amountPaid;
    public Order(final String orderId,final String customerName){
        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Invalid customer name\nMust be not blank");
        }
        this.orderId = orderId;
        this.status = OrderStatus.PENDING;
        this.customerName = customerName.trim();
        items = new ArrayList<>();
    }

    public String getOrderId(){
        return orderId;
    }
    public String getCustomerName(){
        return customerName;
    }
    public OrderStatus getStatus(){
        return status;
    }
    public String getPaymentMethodName(){
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }
    public double getAmountPaid(){
        return amountPaid;
    }
    public List<OrderItem> getItems(){
        return List.copyOf(items);
    }

    private OrderItem getItemFromList(final Product product){
        for(OrderItem item : items){
            if(item.getProduct().getId().equals(product.getId())){
                return item;
            }
        }
        return null;
    }

    public OrderItem addItem(Product product,int quantity){
        if(this.status != OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status.name());
        }
        if(product == null){
            throw new IllegalArgumentException("Invalid product\nmust be not null");
        }
        if(quantity < 1 || quantity > 50){
            throw new IllegalArgumentException("Invalid quantity\nmust be between 1 to 50");
        }
        OrderItem item = getItemFromList(product);
        if(item == null){
            item = new OrderItem(product,quantity);
            this.items.add(item);
        }else{
            item.increaseQuantity(quantity);
        }
        return item;
    }

    private OrderItem getOrderItemById(final String id){
        for(OrderItem item : items){
            if(item.getProduct().getId().equalsIgnoreCase(id)){
                return item;
            }
        }
        return null;
    }
    public void printOrderItems(){
        System.out.println("#   product\t\tQty  Line total");
        for(int i = 0 ; i < items.size(); i++){
            System.out.println( i + 1 + "   "+ items.get(i).getProduct().getName() +
                            "\t\t" + items.get(i).getQuantity()+ "  "+ items.get(i).getTotal());
        }
    }
    public void removeItem(String productId){
        if(status != OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status.name());
        }
        OrderItem item = getOrderItemById(productId);
        if(item == null){
            throw new IllegalArgumentException("Product "+ productId + " is not in order "+ orderId);
        }
        items.remove(item);
    }
    public double calculateTotal(){
        if(items == null || items.isEmpty()){
            return 0;
        }
        double total = 0;
        for(OrderItem orderItem: items){
            total += orderItem.getTotal();
        }
        return total;
    }
    public boolean pay(final PaymentMethod paymentMethod){
        if(paymentMethod == null){
            throw new IllegalArgumentException("Invalid payment method\nMust be not null");
        }
        if(status != OrderStatus.PENDING){
            throw new IllegalStateException("you can only change the order when the status is PENDING current status: " + status);
        }
        if(items == null || items.isEmpty()){
            throw new IllegalStateException("Cannot pay for an empty order");
        }
        double total = calculateTotal();
        double fee = paymentMethod.calculateFee(total);
        double amount = total + fee;
        if(!paymentMethod.pay(amount)){
            throw new IllegalArgumentException("Rejected payment");
        }
        this.status = OrderStatus.PAID;
        this.paymentMethodName = paymentMethod.getName();
        this.paymentFee = fee;
        this.amountPaid = amount;
        return true;
    }
    public boolean isPaid(){
        if(this.status == OrderStatus.PAID
                || this.status == OrderStatus.SHIPPED
                || this.status ==OrderStatus.DELIVERED )
        {
            return true;
        }else{
            return false;
        }
    }
    public void ship(){
        if(this.status != OrderStatus.PAID){
            throw new IllegalStateException("Cannot move order " + this.orderId + " from " + this.status + " to SHIPPED");
        }
        this.status = OrderStatus.SHIPPED;
    }
    public void deliver(){
        if(this.status != OrderStatus.SHIPPED){
            throw new IllegalStateException("Cannot move order " + this.orderId + " from " + this.status + " to DELIVERED");
        }
        this.status = OrderStatus.DELIVERED;
    }
    public double cancel(){
        if(this.status == OrderStatus.PENDING){
            this.status = OrderStatus.CANCELLED;
            return 0;
        }else if(this.status == OrderStatus.PAID){
            this.status = OrderStatus.CANCELLED;
            return this.amountPaid - this.paymentFee;
        }else{
            throw new IllegalStateException("Cannot move order " + this.orderId + " from "+this.status + " to CANCELLED" );
        }
    }
}
