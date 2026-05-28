package com.yzdtvbts.backend.repository;

import com.yzdtvbts.backend.entity.DailyNutritionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DailyNutritionLogRepository extends JpaRepository<DailyNutritionLog, Long> {
    List<DailyNutritionLog> findByKullaniciIdAndTarih(Long kullaniciId, LocalDate tarih);
    List<DailyNutritionLog> findByKullaniciIdAndTarihBetween(Long kullaniciId, LocalDate startDate, LocalDate endDate);
}
