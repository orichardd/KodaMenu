package koda.kodamenu.controllers;

import koda.kodamenu.DTOs.Category.CreateCategoryDTO;
import koda.kodamenu.models.Shop;
import koda.kodamenu.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static koda.kodamenu.security.JWTService.GetCurrentShop;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService service;

    @PostMapping("/create")
    public ResponseEntity<?> CreateProducts(@RequestBody CreateCategoryDTO dto){
        Shop shop = GetCurrentShop();
        service.createCategory(dto, shop.getId());
        return ResponseEntity.status(201).body("Categoria criada com sucesso");
    }

}
