package com.app.ecom.Controller;

import com.app.ecom.Dtos.CartItemRequest;
import com.app.ecom.Model.CartItem;
import com.app.ecom.Services.CartService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

//    public CartController(CartService cartService) {
//        this.cartService = cartService;
//    }
    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId,
                                          @RequestBody CartItemRequest request) {

        if (!cartService.addToCart(userId, request)) {
            return ResponseEntity.badRequest().body("Product Not Available") ;
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Product Added to Cart Successfully") ;
    }
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> deleteCart(@RequestHeader(("X-User-ID")) String userId,
                                           @PathVariable Long productId){
        boolean result = cartService.deleteItemFromCart(userId,productId);
        return result ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCartItems(@RequestHeader(("X-User-ID")) String userId){
        return ResponseEntity.ok(cartService.getCart(userId));

    }
}
