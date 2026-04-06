package koda.kodamenu.DTOs.Extra;

public record CreateExtraDTO(
        String name,
        Double price,
        Long product_id
) {
}
