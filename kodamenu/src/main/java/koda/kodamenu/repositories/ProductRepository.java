package koda.kodamenu.repositories;

import koda.kodamenu.DTOs.Extra.ExtraDTO;
import koda.kodamenu.models.Product;
import koda.kodamenu.models.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByShop(Shop shop);

    List<ExtraDTO> findProductsById(Long id);
}
