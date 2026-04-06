package koda.kodamenu.services;

import koda.kodamenu.DTOs.Product.CreateProductDTO;
import koda.kodamenu.models.Product;
import koda.kodamenu.models.Shop;
import koda.kodamenu.repositories.CategoryRepository;
import koda.kodamenu.repositories.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import koda.kodamenu.repositories.ProductRepository;

import java.util.List;

@Service
public class ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ShopRepository shopRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public void AddProducts(List<CreateProductDTO> dtos, Shop shop){
        dtos.forEach(
                        (CreateProductDTO dto) ->
                        productRepository.save(
                                new Product(
                                        dto.name(),
                                        dto.description(),
                                        dto.price(),
                                        shop,
                                        categoryRepository.findById(dto.category_id())
                                                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada"))
                                )
                        )
                );
    }

}
