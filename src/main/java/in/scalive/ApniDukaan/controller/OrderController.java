package in.scalive.ApniDukaan.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.ApniDukaan.dto.response.ApiResponseDTO;
import in.scalive.ApniDukaan.dto.response.OrderResponseDTO;
import in.scalive.ApniDukaan.service.impl.OrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> createOrder(
            @PathVariable Long userId,
            @RequestBody(required = false) Map<String, String> payload) {
        String notes = null;
        if (payload != null && payload.containsKey("notes")) {
            notes = payload.get("notes");
        }
        OrderResponseDTO dto = orderService.createOrder(userId, notes);
        return ResponseEntity.ok(ApiResponseDTO.success("Order placed successfully", dto));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponseDTO<List<OrderResponseDTO>>> getOrders(@PathVariable Long userId) {
        List<OrderResponseDTO> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(ApiResponseDTO.success(orders));
    }

    @GetMapping("/{userId}/{orderId}")
    public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> getOrderById(
            @PathVariable Long userId,
            @PathVariable Long orderId) {
        OrderResponseDTO dto = orderService.getOrderById(userId, orderId);
        return ResponseEntity.ok(ApiResponseDTO.success(dto));
    }
}
