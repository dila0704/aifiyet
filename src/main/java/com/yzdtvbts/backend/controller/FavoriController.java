package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.service.FavoriTarifService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/favoriler")
public class FavoriController {

    private final FavoriTarifService favoriTarifService;

    public FavoriController(FavoriTarifService favoriTarifService) {
        this.favoriTarifService = favoriTarifService;
    }

    @PostMapping("/ekle")
    public ResponseEntity<String> favoriyeEkle(@RequestParam Long kullaniciId, @RequestParam Long tarifId) {
        favoriTarifService.favoriyeEkle(kullaniciId, tarifId);
        return ResponseEntity.ok("Tarif başarıyla favorilere eklendi.");
    }

    @DeleteMapping("/cikar")
    public ResponseEntity<String> favoridenCikar(@RequestParam Long kullaniciId, @RequestParam Long tarifId) {
        favoriTarifService.favoridenCikar(kullaniciId, tarifId);
        return ResponseEntity.ok("Tarif başarıyla favorilerden çıkarıldı.");
    }
}