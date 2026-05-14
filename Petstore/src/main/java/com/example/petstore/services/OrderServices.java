package com.example.petstore.services;


import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.example.petstore.Entity.OrderTransactionDetailsEntity;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class OrderServices {
   
   private static final String KEY="rzp_test_SXSdJU2ktdqJOo";
   private static final String KEY_SECRET="oyNqoaWsvxUZLTHbqaJYdmn6";
   private static final String CURRENCY="INR";
   public OrderTransactionDetailsEntity orderCreateTransaction(double amount)
   {
   try {
   JSONObject jsonObject=new JSONObject();
   jsonObject.put("amount", amount*100);
   jsonObject.put("currency", CURRENCY);
   RazorpayClient razorpayClient=new RazorpayClient(KEY, KEY_SECRET);

   Order order= razorpayClient.orders.create(jsonObject);
   return orderTransaction(order);
   } catch (Exception e) {
   // TODO Auto-generated catch block
   System.out.println(e.getMessage());
   }
   return null;
   }
   private OrderTransactionDetailsEntity orderTransaction(Order order)
   {
   String orderid=order.get("id");
   String currency=order.get("currency");
   int amount=order.get("amount");
   OrderTransactionDetailsEntity orderTransactionDetails=new

   OrderTransactionDetailsEntity(orderid, currency, amount,KEY);

   return orderTransactionDetails;
   }

}