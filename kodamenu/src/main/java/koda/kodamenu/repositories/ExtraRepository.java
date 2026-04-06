package koda.kodamenu.repositories;

import koda.kodamenu.DTOs.Extra.ExtraDTO;
import koda.kodamenu.models.Extra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface ExtraRepository extends JpaRepository<Extra, Long> {
    List<Extra> findByProductId(Long productId);
}
