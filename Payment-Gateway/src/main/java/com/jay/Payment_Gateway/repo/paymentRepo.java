package com.jay.Payment_Gateway.repo;

import com.jay.Payment_Gateway.entity.paymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface paymentRepo  extends JpaRepository<paymentOrder,Long> {
    paymentOrder findByOrderId(String orderId);
}
