package com.jay.Payment_Gateway.Controller;

import com.jay.Payment_Gateway.Service.PaymentService;
import com.jay.Payment_Gateway.entity.paymentOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/payment")

public class paymentController {
    @Autowired
    private PaymentService paymentService;
@PostMapping("/create-order")
    public ResponseEntity<String> createOrder(@RequestBody paymentOrder order){
        try {
            String response=paymentService.createOrder(order);
            return ResponseEntity.ok(response);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error creating order");
        }
    }
    @PostMapping("/update-order")
    public ResponseEntity<String> updateOrderStatus(@RequestParam String paymentId,@RequestParam String orderId,
                                                    @RequestParam String status){
    paymentService.updateOrderStatus(paymentId,orderId,status);
    System.out.println("order succes");
    return ResponseEntity.ok("order update success");
    }
}
