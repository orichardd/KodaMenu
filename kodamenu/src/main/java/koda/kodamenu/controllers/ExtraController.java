package koda.kodamenu.controllers;

import koda.kodamenu.DTOs.Extra.CreateExtraDTO;
import koda.kodamenu.models.Shop;
import koda.kodamenu.services.ExtraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static koda.kodamenu.security.JWTService.GetCurrentShop;

@RestController
@RequestMapping("/extra")
public class ExtraController {

    @Autowired
    private ExtraService extraService;

    @PostMapping("/add")
    public ResponseEntity<?> CreateExtra(@RequestBody CreateExtraDTO dto){
        Shop shop = GetCurrentShop();
        extraService.CreateExtra(shop, dto);
        return ResponseEntity.status(201).body("Extra criado com sucesso");
    }

    @GetMapping("/{productId}")
    public ResponseEntity<?> GetExtrasByProduct(@PathVariable Long productId){
        return ResponseEntity.status(200).body(extraService.GetExtrasByProduct(productId));
    }

}
