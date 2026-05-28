package com.yzdtvbts.backend.controller;

import com.yzdtvbts.backend.service.FavoriTarifService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/favoriler")
public class FavoriController {

    private final FavoriTarifService favoriTarifService;

    // Dependency Injection
    public FavoriController(FavoriTarifService favoriTarifService) {
        this.favoriTarifService = favoriTarifService;
    }

    /**
     * Frontend kullanımı: POST http://localhost:8080/api/favoriler/ekle?kullaniciId=1&tarifId=5
     */
    @PostMapping("/ekle")
    public ResponseEntity<String> favoriyeEkle(@RequestParam Long kullaniciId, @RequestParam Long tarifId) {
        favoriTarifService.favoriyeEkle(kullaniciId, tarifId);
        return ResponseEntity.ok("Tarif başarıyla favorilere eklendi.");
    }

    /**
     * Frontend kullanımı: DELETE http://localhost:8080/api/favoriler/cikar?kullaniciId=1&tarifId=5
     */
    @DeleteMapping("/cikar")
    public ResponseEntity<String> favoridenCikar(@RequestParam Long kullaniciId, @RequestParam Long tarifId) {
        favoriTarifService.favoridenCikar(kullaniciId, tarifId);
        return ResponseEntity.ok("Tarif başarıyla favorilerden çıkarıldı.");
    }
}