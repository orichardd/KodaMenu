package koda.kodamenu.controllers;

import koda.kodamenu.DTOs.Product.CreateProductDTO;
import koda.kodamenu.models.Shop;
import koda.kodamenu.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static koda.kodamenu.security.JWTService.GetCurrentShop;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/add")
    public ResponseEntity<?> AddProduct(@RequestBody List<CreateProductDTO> dtos){
        Shop shop = GetCurrentShop();
        service.AddProducts(dtos, shop);
        return ResponseEntity.status(201).body("Produtos criados com sucesso!");
    }

}
