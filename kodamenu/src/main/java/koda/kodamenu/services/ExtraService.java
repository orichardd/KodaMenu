package koda.kodamenu.services;

import koda.kodamenu.DTOs.Extra.CreateExtraDTO;
import koda.kodamenu.DTOs.Extra.ExtraDTO;
import koda.kodamenu.models.Extra;
import koda.kodamenu.models.Product;
import koda.kodamenu.models.Shop;
import koda.kodamenu.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import koda.kodamenu.repositories.ExtraRepository;

import java.util.List;

@Service
public class ExtraService {

    @Autowired
    private ExtraRepository extraRepository;

    @Autowired
    private ProductRepository productRepository;

    public void CreateExtra(Shop shop, CreateExtraDTO dto) {
        Product product = productRepository.findById(dto.product_id())
                .orElseThrow(() ->
                        new IllegalArgumentException("Produto não encontrado!"));
        if(!(shop.getId().equals(product.getShop().getId()))){
            throw new IllegalArgumentException("Seu novo produto e sua loja não coincidem");
        }
        extraRepository.save(
                new Extra(
                    dto.name(),
                    dto.price(),
                    product
                )
        );
    }

    public List<ExtraDTO> GetExtrasByProduct(Long productId) {
        return extraRepository.findByProductId(productId)
                .stream()
                .map((e) ->
                        new ExtraDTO(
                                e.getName(),
                                e.getPrice()
                        )
                ).toList();
    }
}
