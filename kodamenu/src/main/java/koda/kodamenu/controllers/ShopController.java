package koda.kodamenu.controllers;

import koda.kodamenu.DTOs.Shop.FullShopDTO;
import koda.kodamenu.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static koda.kodamenu.security.JWTService.GetCurrentShop;

@RestController
@RequestMapping("/shop")
public class ShopController {

    @Autowired
    private ShopService service;

    @GetMapping("/{shopSlug}")
    public ResponseEntity<?> GetShopById(@PathVariable String shopSlug){
        FullShopDTO shop = service.GetFullShop(shopSlug);
        return ResponseEntity.status(200).body(shop);
    }

    @GetMapping("/getcurrent")
    public ResponseEntity<?> GetShop(){
        return ResponseEntity.status(201).body(GetCurrentShop());
    }

}
