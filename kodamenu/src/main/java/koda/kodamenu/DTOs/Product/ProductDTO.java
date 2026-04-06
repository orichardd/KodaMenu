package koda.kodamenu.DTOs.Product;

import java.math.BigInteger;

public record ProductDTO(
        String name,
        BigInteger price,
        String description,
        Long category_id
) {
}
