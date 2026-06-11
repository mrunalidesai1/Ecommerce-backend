package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CartItemRepository;
import com.example.demo.repository.ProductReposistory;
import com.example.demo.repository.UserReposistory;
import com.example.demo.service.CartService;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartItemRepository cartRepo;

    @Autowired
    private UserReposistory userRepo;

    @Autowired
    private ProductReposistory productRepo;

    @Override
    public CartItem addToCart(Long userId, Long productId, Integer quantity) {

        System.out.println("🔥 ADD TO CART SERVICE TRIGGERED");
        System.out.println("userId = " + userId);
        System.out.println("productId = " + productId);
        System.out.println("quantity = " + quantity);

        // ✅ CHECK USER
        User user = userRepo.findById(userId)
                .orElseThrow(() -> {
                    System.out.println("❌ USER NOT FOUND: " + userId);
                    return new RuntimeException("User not found");
                });

        // ✅ CHECK PRODUCT
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> {
                    System.out.println("❌ PRODUCT NOT FOUND: " + productId);
                    return new RuntimeException("Product not found");
                });

        System.out.println("✅ User found: " + user.getId());
        System.out.println("✅ Product found: " + product.getId());

        // ✅ CREATE CART ITEM
        CartItem item = new CartItem();
        item.setUser(user);
        item.setProduct(product);
        item.setQuantity(quantity);

        // 💾 SAVE
        CartItem savedItem = cartRepo.save(item);

        System.out.println("💾 CART SAVED SUCCESSFULLY: " + savedItem.getId());

        return savedItem;
    }

    @Override
    public List<CartItem> getCartItems(Long userId) {

        System.out.println("🔥 GET CART SERVICE CALLED: " + userId);

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepo.findByUser(user);
    }
}