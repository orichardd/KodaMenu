package koda.kodamenu.repositories;

import koda.kodamenu.models.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long> {

    Optional<Shop> findByEmail(String email);
    Optional<Shop> findBySlug(String slug);
}
