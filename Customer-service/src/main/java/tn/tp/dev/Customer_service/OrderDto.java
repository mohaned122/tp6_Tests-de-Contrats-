package tn.tp.dev.Customer_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private String orderId;
    private String customerId;
    private String productName;
    private String orderDate;
    private String orderStatus;
    private String orderType;
}
