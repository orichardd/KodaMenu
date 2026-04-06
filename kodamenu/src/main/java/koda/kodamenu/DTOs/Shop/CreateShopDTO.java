package koda.kodamenu.DTOs.Shop;

public record CreateShopDTO(
        String name,
        String slug,
        String whatsappNumber,
        String logoUrl,
        String primary_color,
        String email,
        String password
) {
}
