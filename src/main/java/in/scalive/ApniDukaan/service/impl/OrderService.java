package in.scalive.ApniDukaan.service.impl;

import java.util.List;
import in.scalive.ApniDukaan.dto.response.OrderResponseDTO;

public interface OrderService {
    OrderResponseDTO createOrder(Long userId, String notes);
    List<OrderResponseDTO> getOrdersByUserId(Long userId);
    OrderResponseDTO getOrderById(Long userId, Long orderId);
}
