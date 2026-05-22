package in.scalive.ApniDukaan.service.impl;


import in.scalive.ApniDukaan.dto.request.AddToCartRequestDTO;
import in.scalive.ApniDukaan.dto.request.UpdateCartItemRequestDTO;
import in.scalive.ApniDukaan.dto.response.CartItemResponseDTO;
import in.scalive.ApniDukaan.dto.response.CartResponseDTO;

public interface CartService {
   
	CartResponseDTO getCartByUserId(Long userId);
	CartResponseDTO addItemToCart(Long userId,AddToCartRequestDTO dto);
	CartResponseDTO updateCartItem(Long userId,Long cartITemId, UpdateCartItemRequestDTO dto);
	CartResponseDTO removeItemFromCart(Long userId,Long cartItemId);
	CartResponseDTO clearCart(Long userId);
	CartItemResponseDTO getCartItem(Long userId,Long cartItemId);
	boolean isProductInCart(Long userId,Long productId);
	CartResponseDTO incrementItemQuantity(Long userId,Long productId,int quantity);
	CartResponseDTO decrementItemQuantity(Long userId,Long productId,int quantity);
}

