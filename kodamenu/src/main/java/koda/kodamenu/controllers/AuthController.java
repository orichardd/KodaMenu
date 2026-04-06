package koda.kodamenu.controllers;

import koda.kodamenu.DTOs.Shop.CreateShopDTO;
import koda.kodamenu.DTOs.Shop.ShopDTO;
import koda.kodamenu.DTOs.Shop.ShopLoginDTO;
import koda.kodamenu.security.JWTService;
import koda.kodamenu.security.LoginResponse;
import koda.kodamenu.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private ShopService service;

    @Autowired
    private JWTService jwtService;

    @PostMapping("/signup")
    public ResponseEntity<?> SignUp(@RequestBody CreateShopDTO dto) {
        service.CreateShop(dto);
        return ResponseEntity.status(201).body("Criado com sucesso");
    }

    @PostMapping("/login")
    public ResponseEntity<?> Login(@RequestBody ShopLoginDTO dto) {
        Long shopId = service.GetShopIdByEmail(dto.email());
        ShopDTO shop = service.Login(dto);
        String token = jwtService.GenerateToken(shopId);
        return ResponseEntity.status(200).body(new LoginResponse(shop, token));
    }
}