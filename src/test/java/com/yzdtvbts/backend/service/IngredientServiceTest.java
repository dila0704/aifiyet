package com.yzdtvbts.backend.service;

import com.yzdtvbts.backend.dto.IngredientDto;
import com.yzdtvbts.backend.entity.Ingredient;
import com.yzdtvbts.backend.entity.Kullanici;
import com.yzdtvbts.backend.repository.IngredientRepository;
import com.yzdtvbts.backend.repository.KullaniciRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class IngredientServiceTest {

    @Mock
    private IngredientRepository ingredientRepository;

    @Mock
    private KullaniciRepository kullaniciRepository;

    @InjectMocks
    private IngredientService ingredientService;

    @Test
    public void yeniMalzemeGonderildiginde_VeritabaninaBasariylaKaydedilmeli() {
        Long userId = 1L;

        Kullanici kullanici = new Kullanici();
        kullanici.setId(userId);
        when(kullaniciRepository.findById(userId)).thenReturn(Optional.of(kullanici));

        IngredientDto gonderilenMalzeme = new IngredientDto();
        gonderilenMalzeme.setName("Yumurta");

        Ingredient kaydedilmisMalzeme = new Ingredient();
        kaydedilmisMalzeme.setId(1L);
        kaydedilmisMalzeme.setName("Yumurta");

        when(ingredientRepository.save(any(Ingredient.class))).thenReturn(kaydedilmisMalzeme);

        Ingredient sonuc = ingredientService.createIngredient(gonderilenMalzeme, userId);

        assertNotNull(sonuc);
        assertEquals(1L, sonuc.getId());
        assertEquals("Yumurta", sonuc.getName());

        verify(ingredientRepository, times(1)).save(any(Ingredient.class));
    }
}
