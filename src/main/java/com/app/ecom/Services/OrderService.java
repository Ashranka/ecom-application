package com.app.ecom.Services;

import com.app.ecom.Dtos.OrderItemDTO;
import com.app.ecom.Dtos.OrderResponse;
import com.app.ecom.Model.*;
import com.app.ecom.Repository.OrderRepository;
import com.app.ecom.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    public Optional<OrderResponse> createOrder(String userId) {
        List<CartItem> cartitems = cartService.getCart(userId);
        if (cartitems.isEmpty()){
            return Optional.empty();
        }
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if (userOpt.isEmpty()){
            return Optional.empty();
        }
        User user = userOpt.get();

        //calculte total price
        BigDecimal totalPrice = cartitems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);
        List<OrderItem> orderItems = cartitems.stream().map(item ->
                new OrderItem(null,item.getProduct(),
                item.getQuantity(),item.getPrice(),order)).toList();

        order.setItems(orderItems);

        Order savedOrder = orderRepository.save(order);
       cartService.claerCart(userId);
       return Optional.of(mapToOrderResponse(savedOrder));
    }

    private OrderResponse mapToOrderResponse(Order savedOrder) {
        return new OrderResponse(savedOrder.getId(),
                savedOrder.getTotalAmount(),
                savedOrder.getStatus(),
                savedOrder.getItems().stream().map(orderItem -> new OrderItemDTO(
                        orderItem.getId(),
                        orderItem.getProduct().getId(),
                        orderItem.getQuantity(),
                        orderItem.getPrice(),
                        orderItem.getPrice().multiply(new BigDecimal(orderItem.getQuantity()))
                )).toList(),
                savedOrder.getCreatedAt(),
                savedOrder.getUpdatedAt()
        );
    }

}
