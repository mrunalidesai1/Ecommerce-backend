package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.CartItem;

public interface CartService {
	
	 CartItem addToCart(
		        Long userId,
		        Long productId,
		        Integer quantity
		    );

		    List<CartItem> getCartItems(Long userId);

}
