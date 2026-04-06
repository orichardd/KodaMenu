package koda.kodamenu.services;

import koda.kodamenu.DTOs.Category.CategoryDTO;
import koda.kodamenu.DTOs.Product.ProductDTO;
import koda.kodamenu.DTOs.Shop.CreateShopDTO;
import koda.kodamenu.DTOs.Shop.FullShopDTO;
import koda.kodamenu.DTOs.Shop.ShopDTO;
import koda.kodamenu.DTOs.Shop.ShopLoginDTO;
import koda.kodamenu.models.Shop;
import koda.kodamenu.repositories.CategoryRepository;
import koda.kodamenu.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import koda.kodamenu.repositories.ShopRepository;
import koda.kodamenu.security.BCryptManager;

import java.util.List;

@Service
public class ShopService {

    @Autowired
    private ShopRepository shopRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    public void CreateShop(CreateShopDTO dto){
        if(shopRepository.findByEmail(dto.email()).isPresent()){
            throw new IllegalArgumentException("Email já cadastrado!");
        } else if (shopRepository.findBySlug(dto.slug()).isPresent()) {
            throw new IllegalArgumentException("Slug já cadastrado!");
        }
        if(dto.password().length() < 5){
            throw new IllegalArgumentException("A senha deve ter mais de 5 caracteres.");
        }
        shopRepository.save(
                new Shop(
                        dto.name(),
                        dto.slug(),
                        dto.whatsappNumber(),
                        dto.logoUrl(),
                        dto.primary_color(),
                        dto.email(),
                        BCryptManager.EncryptPassword(dto.password())
                )
        );
    }

    public ShopDTO Login(ShopLoginDTO dto) {
        Shop foundShop = shopRepository.findByEmail(dto.email())
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        String shopHashPassword = foundShop.getPassword();

        if(!BCryptManager.VerifyPassword(dto.password(), shopHashPassword)){
            throw new IllegalArgumentException("Senha incorreta");
        }
        return new ShopDTO(
                foundShop.getName(),
                foundShop.getSlug(),
                foundShop.getWhatsappNumber(),
                foundShop.getLogoUrl(),
                foundShop.getPrimary_color()
        );
    }

    public ShopDTO GetShopById(Long shopId) {
        Shop foundShop = shopRepository.findById(shopId)
                .orElseThrow(() -> new IllegalArgumentException("Loja não encontrada"));
        return (new ShopDTO(
                foundShop.getName(),
                foundShop.getSlug(),
                foundShop.getWhatsappNumber(),
                foundShop.getLogoUrl(),
                foundShop.getPrimary_color()
        ));
    }

    public Long GetShopIdByEmail(String email) {
        return shopRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Loja não encontrada.")).getId();
    }

    public FullShopDTO GetFullShop(String slug){
        Shop shop = shopRepository.findBySlug(slug)
                .orElseThrow(() -> new IllegalArgumentException("Loja não encontrada."));
        List<CategoryDTO> categories = categoryRepository.findByShop(shop)
                .stream().map((c) ->
                        new CategoryDTO(
                                c.getPosition(),
                                c.getName()
                        ))
                .toList();

        List<ProductDTO> products = productRepository.findByShop(shop)
                .stream().map((p) ->
                        new ProductDTO(
                            p.getName(),
                                p.getPrice(),
                                p.getDescription(),
                                p.getCategory().getId()
                        )
                ).toList();
        return new FullShopDTO(
                shop.getName(),
                shop.getSlug(),
                shop.getWhatsappNumber(),
                shop.getLogoUrl(),
                shop.getPrimary_color(),
                categories,
                products
        );
    }
}
