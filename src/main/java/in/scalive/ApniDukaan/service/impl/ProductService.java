package in.scalive.ApniDukaan.service.impl;

import java.util.List;

import in.scalive.ApniDukaan.dto.request.PageResponseDTO;
import in.scalive.ApniDukaan.dto.request.ProductRequestDTO;
import in.scalive.ApniDukaan.dto.request.ProductResponseDTO;
import in.scalive.ApniDukaan.dto.request.UpdateProductRequestDTO;
import in.scalive.ApniDukaan.dto.request.UpdateUserRequestDTO;

public interface ProductService {
	ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);

    ProductResponseDTO getProductById(Long id);

    ProductResponseDTO getProductBySku(String sku);

    List<ProductResponseDTO> getAllProducts();

    PageResponseDTO<ProductResponseDTO> getAllProductsPaginated(int page, int size, String sortBy, String sortDir);

    List<ProductResponseDTO> getAvailableProducts();

    List<ProductResponseDTO> getProductsByCategory(String category);

    List<ProductResponseDTO> getProductsByPriceRange(double minPrice, double maxPrice);

    PageResponseDTO<ProductResponseDTO> searchProducts(String keyword, int page, int size);

    ProductResponseDTO updateProduct(Long id, UpdateProductRequestDTO productRequestDTO);

    void updateStock(Long productId, Integer quantity);

    List<ProductResponseDTO> getLowStockProducts(Integer threshold);

    boolean existsBySku(String sku);
}

