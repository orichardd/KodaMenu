package koda.kodamenu.DTOs.Shop;

import koda.kodamenu.DTOs.Category.CategoryDTO;
import koda.kodamenu.DTOs.Product.ProductDTO;

import java.util.List;

public record FullShopDTO(
        String name,
        String slug,
        String whatsappNumber,
        String logoUrl,
        String primary_color,
        List<CategoryDTO> categories,
        List<ProductDTO> products
) {
}
