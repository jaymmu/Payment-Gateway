package com.jay.Payment_Gateway.Service;

import com.jay.Payment_Gateway.entity.paymentOrder;
import com.jay.Payment_Gateway.repo.paymentRepo;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Value("${razorpay.key_Id}")
    private String keyID;

    @Value("${razorpay.key_Secret}")
    private String keySecret;

    @Autowired
    private paymentRepo paymentRepo;
    @Autowired
    private emailService emailService;


    public String createOrder(paymentOrder orderDetail) throws RazorpayException {

        RazorpayClient client = new RazorpayClient(keyID, keySecret);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", orderDetail.getAmount() * 100); // paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + UUID.randomUUID());

        Order razorpayOrder = client.orders.create(orderRequest);

        // ✅ CORRECT MAPPING
        orderDetail.setOrderId(razorpayOrder.get("id")); // Razorpay order id
        orderDetail.setStatus("CREATED");
        orderDetail.setCreatedAt(LocalDateTime.now());

        paymentRepo.save(orderDetail);

        return razorpayOrder.toString();
    }

    public void updateOrderStatus(String paymentId, String orderId, String status) {
        paymentOrder order= paymentRepo.findByOrderId(orderId);
        order.setPaymentId(paymentId);
        order.setStatus(status);
        paymentRepo.save(order);

        if("SUCCESS".equalsIgnoreCase(order.getStatus())){
            emailService.sendEmail(order.getEmail(),order.getName(),order.getCourseName(),order.getAmount());
        }


    }
}
