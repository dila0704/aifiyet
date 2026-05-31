package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.LoginRequestDto;
import com.yzdtvbts.backend.dto.RegisterRequestDto;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.exception.ApiException;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import com.yzdtvbts.backend.util.PasswordUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final KullaniciRepository kullaniciRepository;

    public AuthService(KullaniciRepository kullaniciRepository) {
        this.kullaniciRepository = kullaniciRepository;
    }

    public Kullanici register(RegisterRequestDto request) {
        String ad = request.getAd() != null ? request.getAd().trim() : "";
        String eposta = request.getEposta() != null ? request.getEposta().trim().toLowerCase() : "";
        String sifre = request.getSifre();

        if (ad.isEmpty()) {
            throw ApiException.badRequest("Ad alanı boş bırakılamaz.");
        }
        if (!eposta.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw ApiException.badRequest("Geçerli bir e-posta adresi giriniz.");
        }
        if (sifre == null || sifre.length() < 6) {
            throw ApiException.badRequest("Şifre en az 6 karakter olmalıdır.");
        }
        if (kullaniciRepository.existsByEposta(eposta)) {
            throw ApiException.conflict("Bu e-posta adresi zaten kayıtlı.");
        }

        Kullanici kullanici = new Kullanici();
        kullanici.setAd(ad);
        kullanici.setEposta(eposta);
        kullanici.setSifre(PasswordUtil.hash(sifre));

        return kullaniciRepository.save(kullanici);
    }

    public Kullanici login(LoginRequestDto request) {
        String eposta = request.getEposta() != null ? request.getEposta().trim().toLowerCase() : "";
        String sifre = request.getSifre();

        Kullanici kullanici = kullaniciRepository.findByEposta(eposta)
                .orElseThrow(() -> ApiException.unauthorized("E-posta veya şifre hatalı."));

        if (!PasswordUtil.matches(sifre, kullanici.getSifre())) {
            throw ApiException.unauthorized("E-posta veya şifre hatalı.");
        }

        return kullanici;
    }

    public Kullanici getById(Long id) {
        return kullaniciRepository.findById(id)
                .orElseThrow(() -> ApiException.notFound("Kullanıcı bulunamadı."));
    }
}
