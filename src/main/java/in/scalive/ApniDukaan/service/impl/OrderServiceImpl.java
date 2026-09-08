package in.scalive.ApniDukaan.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.scalive.ApniDukaan.dto.response.OrderItemResponseDTO;
import in.scalive.ApniDukaan.dto.response.OrderResponseDTO;
import in.scalive.ApniDukaan.entity.Cart;
import in.scalive.ApniDukaan.entity.CartItem;
import in.scalive.ApniDukaan.entity.Order;
import in.scalive.ApniDukaan.entity.OrderItem;
import in.scalive.ApniDukaan.entity.Product;
import in.scalive.ApniDukaan.entity.User;
import in.scalive.ApniDukaan.exception.EmptyCartException;
import in.scalive.ApniDukaan.exception.InsufficientStockException;
import in.scalive.ApniDukaan.exception.ResourceNotFoundException;
import in.scalive.ApniDukaan.repository.CartRepository;
import in.scalive.ApniDukaan.repository.OrderRepository;
import in.scalive.ApniDukaan.repository.ProductRepository;
import in.scalive.ApniDukaan.repository.UserRepository;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepo;
    private final CartRepository cartRepo;
    private final OrderRepository orderRepo;
    private final ProductRepository prodRepo;

    @Autowired
    public OrderServiceImpl(UserRepository userRepo, CartRepository cartRepo, 
                            OrderRepository orderRepo, ProductRepository prodRepo) {
        this.userRepo = userRepo;
        this.cartRepo = cartRepo;
        this.orderRepo = orderRepo;
        this.prodRepo = prodRepo;
    }

    @Override
    public OrderResponseDTO createOrder(Long userId, String notes) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        Cart cart = cartRepo.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart", "userId", userId));

        if (cart.getCartItems().isEmpty()) {
            throw new EmptyCartException("Cannot place order with an empty cart");
        }

        Order order = Order.builder()
                .user(user)
                .notes(notes)
                .build();

        for (CartItem cartItem : cart.getCartItems()) {
            Product product = cartItem.getProduct();
            
            if (!product.getIsAvailable()) {
                throw new InsufficientStockException(product.getName() + " is currently unavailable.");
            }
            
            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for " + product.getName() 
                        + ". Available: " + product.getStockQuantity() 
                        + ", Requested: " + cartItem.getQuantity());
            }

            // Decrement product stock
            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            if (product.getStockQuantity() == 0) {
                product.setIsAvailable(false);
            }
            prodRepo.save(product);

            // Convert and add OrderItem
            OrderItem orderItem = OrderItem.fromCartItem(cartItem);
            order.addOrderItem(orderItem);
        }

        order.calculateTotals();
        Order savedOrder = orderRepo.save(order);

        // Clear cart
        cart.clearCart();
        cartRepo.save(cart);

        return mapToOrderResponseDTO(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByUserId(Long userId) {
        if (!userRepo.existsById(userId)) {
            throw new ResourceNotFoundException("User", "id", userId);
        }
        List<Order> orders = orderRepo.findByUserIdOrderByOrderDateDesc(userId);
        return orders.stream()
                .map(this::mapToOrderResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderById(Long userId, Long orderId) {
        if (!userRepo.existsById(userId)) {
            throw new ResourceNotFoundException("User", "id", userId);
        }
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));

        if (!order.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("Unauthorized to view this order.");
        }

        return mapToOrderResponseDTO(order);
    }

    private OrderResponseDTO mapToOrderResponseDTO(Order order) {
        List<OrderItemResponseDTO> itemDTOs = new ArrayList<>();
        if (order.getOrderItems() != null) {
            for (OrderItem item : order.getOrderItems()) {
                itemDTOs.add(mapToOrderItemResponseDTO(item));
            }
        }

        return OrderResponseDTO.builder()
                .id(order.getId())
                .orderNumber(order.getOrderNumber())
                .userId(order.getUser().getId())
                .userName(order.getUser().getFullName())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .notes(order.getNotes())
                .orderDate(order.getOrderDate())
                .items(itemDTOs)
                .build();
    }

    private OrderItemResponseDTO mapToOrderItemResponseDTO(OrderItem item) {
        return OrderItemResponseDTO.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .productName(item.getProductName())
                .productSku(item.getProductSku())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .subtotal(item.getSubTotal())
                .build();
    }
}
