# 🥗 AIfiyet — Yapay Zekâ Destekli Tarif ve Beslenme Takip Sistemi

**AIfiyet**, kullanıcıların ellerindeki malzemelerle yapay zekâ destekli tarif önerileri almasını, günlük beslenmelerini takip etmelerini ve favori tariflerini yönetmelerini sağlayan bir web uygulamasıdır.

> İsim, "Afiyet olsun" ile "AI" (yapay zekâ) kelimelerinin birleşiminden gelir.

---

## ✨ Özellikler

- **👤 Kullanıcı Hesapları** — Kayıt olma, giriş/çıkış ve oturum yönetimi. Şifreler PBKDF2 (HMAC-SHA256) ile hash'lenerek saklanır.
- **🔒 Kullanıcıya Özel Veri** — Her kullanıcı yalnızca kendi eklediği malzemeleri, favorilerini ve beslenme kayıtlarını görür.
- **🤖 Yapay Zekâ Tarif Önerisi** — Google Gemini API ile, girilen malzemelere göre tarif + besin değeri üretimi (güvenlik kontrolü dahil: yenmeyen/tehlikeli girdileri reddeder).
- **📦 Malzeme Yönetimi** — Malzeme ekleme, listeleme, filtreleme ve silme.
- **⭐ Favori Tarifler** — Üretilen tarifleri favorilere kaydetme ve detaylarını görüntüleme.
- **🍽️ Günlük Beslenme Takibi** — Öğün ekleme ve günlük kalori/protein/karbonhidrat/yağ takibi.
- **📊 Performans Panosu** — Haftalık makro dağılımı, günlük makro donut grafiği, kritik stok uyarıları ve hedef ilerlemesi.
- **📱 Duyarlı (Responsive) Arayüz** — Masaüstü, tablet ve telefon ekranlarına uyumlu.

---

## 🏗️ Mimari ve Teknolojiler

**Backend**
- Java 17, Spring Boot 4
- Spring Web (MVC) — REST API
- Spring Data JPA / Hibernate — ORM
- PostgreSQL — veritabanı
- Katmanlı mimari: `Controller → Service → Repository → Entity`
- Oturum tabanlı kimlik doğrulama (`HttpSession`) + `HandlerInterceptor` ile korumalı uçlar
- `@RestControllerAdvice` ile merkezi hata yönetimi (anlamlı JSON hata yanıtları)

**Frontend**
- Vanilla HTML / CSS / JavaScript (framework yok)
- `fetch` ile REST API entegrasyonu
- Oturum kontrolü ve yönlendirme (`auth.js`)

**Yapay Zekâ**
- Google Gemini API (`gemini-2.5-flash`) ile dinamik tarif ve besin değeri üretimi

**DevOps**
- Docker & Docker Compose (uygulama + PostgreSQL)
- Maven Wrapper (`mvnw`)

---

## 📁 Proje Yapısı

```
src/main/java/com/yzdtvbts/backend/
├── config/        # Oturum koruma interceptor'ı, WebMvc yapılandırması
├── controller/    # REST uçları (Auth, Ingredient, Recipe, Favorite, Nutrition, Dashboard, Stats)
├── service/       # İş mantığı (AuthService, IngredientService, TarifUreticiService, ...)
├── repository/    # Spring Data JPA arayüzleri
├── entity/        # JPA varlıkları (Kullanici, Ingredient, Recipe, DailyNutritionLog)
├── dto/           # Veri transfer nesneleri
├── exception/     # ApiException + GlobalExceptionHandler
└── util/          # PasswordUtil (PBKDF2 şifre hash'leme)

src/main/resources/static/   # Frontend (giris, kayit, index, beslenme, favoriler, profil + auth.js, script.js, style.css)
```

---

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler
- Java 17+
- PostgreSQL (yerel) **veya** Docker
- Google Gemini API anahtarı ([buradan alınır](https://aistudio.google.com/app/apikey))

### 1) Ortam değişkenlerini ayarla
`.env.example` dosyasını kopyalayıp kendi değerlerinle doldur:

```bash
cp .env.example .env
```

`.env` içinde en az şunları ayarla:
```
DB_HOST=localhost
DB_PORT=5432
DB_NAME=beslenme_db
DB_USERNAME=postgres
DB_PASSWORD=<kendi_sifren>
GEMINI_API_KEY=<kendi_gemini_anahtarin>
```

> ⚠️ `.env` dosyası gizli bilgi içerir ve `.gitignore` ile takip dışıdır; **asla** depoya gönderme.

### 2a) Docker ile çalıştırma (önerilen)
Uygulamayı ve veritabanını tek komutla başlatır:
```bash
docker compose up --build
```

### 2b) Yerel çalıştırma
PostgreSQL'in çalıştığından emin ol, ardından:
```bash
./mvnw spring-boot:run
```

### 3) Uygulamayı aç
Tarayıcıdan: **http://localhost:8080**
Seni giriş ekranına yönlendirir; kayıt olup kullanmaya başlayabilirsin.

---

## 🔌 Başlıca API Uçları

| Metot | Uç | Açıklama |
|-------|-----|----------|
| POST | `/api/auth/register` | Kayıt ol |
| POST | `/api/auth/login` | Giriş yap |
| POST | `/api/auth/logout` | Çıkış yap |
| GET  | `/api/auth/me` | Oturumdaki kullanıcı |
| GET/POST/DELETE | `/api/ingredients` | Malzeme listele / ekle / sil (kullanıcıya özel) |
| POST | `/api/tarifler/uret` | Malzemelerden AI tarifi üret |
| GET/POST/DELETE | `/api/favorites` | Favori tarifleri yönet |
| POST | `/api/nutrition/log` | Öğün kaydet |
| GET  | `/api/nutrition/summary` | Günlük besin özeti |
| GET  | `/api/dashboard/summary` | Performans panosu verisi |

> `/api/auth/**` dışındaki tüm uçlar giriş yapılmasını gerektirir.

---

## 🧪 Testler

```bash
./mvnw test
```

> Not: `@SpringBootTest` ile yazılan `contextLoads` testi çalışan bir veritabanı bağlantısı gerektirir. Servis birim testleri (Mockito) veritabanı olmadan çalışır.

---

## 👥 Proje Ekibi

- **Furkan Coşkun** — Backend Geliştirme & Veritabanı Mimarisi
- **Dila Alpay** — Frontend Geliştirme & Kullanıcı Deneyimi (UI/UX)
- **Mustafa Mirza Kılıç** — Yapay Zekâ Entegrasyonu & DevOps

---

## 📌 Not
Bu proje, Yazılım Mühendisliği dersi kapsamında Agile metodolojiler kullanılarak takım çalışmasıyla geliştirilmiştir.

> ✅ **Durum:** Proje tamamlanmıştır. Yukarıda listelenen tüm özellikler çalışır durumdadır.
