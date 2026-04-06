package koda.kodamenu.DTOs.Product;

import java.math.BigInteger;

public record CreateProductDTO(
        String name,
        BigInteger price,
        String description,
        Long category_id
) {
}
