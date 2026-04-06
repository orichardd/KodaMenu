package koda.kodamenu.repositories;

import koda.kodamenu.models.Category;
import koda.kodamenu.models.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByShop(Shop shop);
}
