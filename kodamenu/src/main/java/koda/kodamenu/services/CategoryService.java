package koda.kodamenu.services;

import koda.kodamenu.DTOs.Category.CreateCategoryDTO;
import koda.kodamenu.models.Category;
import koda.kodamenu.repositories.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import koda.kodamenu.repositories.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ShopRepository shopRepository;

    public void createCategory(CreateCategoryDTO dto, Long shopId) {
        categoryRepository.save(new Category(
                dto.name(),
                dto.position(),
                shopRepository.findById(shopId)
                        .orElseThrow(() -> new IllegalArgumentException("Loja não encontrada."))
        ));
    }
}
