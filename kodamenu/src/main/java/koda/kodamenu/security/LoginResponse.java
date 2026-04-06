package koda.kodamenu.security;

import koda.kodamenu.DTOs.Shop.ShopDTO;

public record LoginResponse(
        ShopDTO dto,
        String token
) {
}
