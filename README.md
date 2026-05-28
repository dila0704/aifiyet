# Yapay Zekâ Destekli Tarif ve Beslenme Takip Sistemi

## 📌 Proje Hakkında
Günümüzde sağlıklı beslenme, bireylerin yaşam kalitesini doğrudan etkileyen en önemli faktörlerden biridir. Ancak birçok kişi günlük beslenme planı oluşturma, kalori takibi yapma ve dengeli bir diyet sürdürme konusunda zorluk yaşamaktadır.

Bu proje, kullanıcıların beslenme alışkanlıklarını daha bilinçli bir şekilde yönetmelerine yardımcı olmak amacıyla geliştirilmiş **yapay zekâ destekli bir tarif ve beslenme takip sistemidir**.

Sistem sayesinde kullanıcılar:
- Günlük tükettikleri besinleri kaydedebilir
- Kalori ve besin değerlerini analiz edebilir
- Sahip oldukları malzemelere göre tarif önerileri alabilir
- Kişisel hedeflerine uygun beslenme planları oluşturabilir

Ayrıca sistem, kullanıcı verilerini analiz ederek **kişiselleştirilmiş öneriler sunar** ve gıda israfını azaltmaya katkı sağlar.

---

## 👥 Proje Ekibi

- **Furkan Coşkun**  
  *Backend Geliştirme & Veritabanı Mimarisi*  
  API geliştirme, veritabanı tasarımı, ORM ve Repository Pattern implementasyonu  

- **Dila Alpay**  
  *Frontend Geliştirme & Kullanıcı Deneyimi (UI/UX)*  
  Kullanıcı arayüzü tasarımı, form yapıları ve kullanıcı etkileşimleri  

- **Mustafa Mirza Kılıç**  
  *Yapay Zekâ Entegrasyonu & DevOps Süreçleri*  
  AI entegrasyonu, öneri sistemi geliştirme ve CI/CD süreçleri  

---

## 🚀 Temel Özellikler

### 🍽️ Beslenme Takibi
- Günlük yemek ekleme
- Kalori ve besin değeri hesaplama
- Geçmiş beslenme kayıtlarını görüntüleme

### 🤖 Yapay Zekâ Destekli Tarif Önerisi
- Kullanıcının elindeki malzemelere göre tarif önerisi
- Kullanıcı hedeflerine uygun öneriler (kilo verme, sağlıklı yaşam vb.)
- Dinamik ve kişiselleştirilmiş içerik üretimi

### ♻️ Gıda İsrafını Önleme
- Mevcut malzemelerle tarif oluşturma
- Kullanılmayan ürünlerin değerlendirilmesi

### 📊 Analiz ve Raporlama
- Günlük kalori takibi
- Besin değeri analizi
- Basit raporlama sistemi

---

## 🏗️ Mimari ve Teknolojiler

### 🔧 Yazılım Mimarisi
- Katmanlı mimari (Controller → Service → Repository → Database)
- Repository Pattern
- ORM (Entity Framework Core)

### 🗄️ Veritabanı
- PostgreSQL / SQL Server
- Migration yönetimi
- İlişkisel veritabanı modeli (User, Meal, Food, Recipe)

### 🌐 Frontend
- Kullanıcı dostu arayüz
- Form tabanlı veri girişleri
- API entegrasyonu

### 🤖 Yapay Zekâ
- OpenAI API ile tarif öneri sistemi
- Kullanıcı girdilerine göre dinamik içerik üretimi

### 🔄 DevOps & CI/CD
- GitHub Actions ile otomatik build ve test
- Pull Request sonrası kontrol süreçleri
- Otomatik deployment (Render / Railway)

### 📋 Proje Yönetimi
- Jira Kanban Board
- Agile (Çevik) geliştirme yaklaşımı
- Epic / Story / Task bazlı iş takibi

### 🔀 Sürüm Kontrolü
- Git & GitHub
- Feature branch yapısı
- Pull Request & Code Review zorunluluğu

---

## 🛠️ Geliştirme İş Akışı

1. Tüm görevler Jira Kanban panosunda yönetilir  
2. Her yeni özellik için `main` branch üzerinden feature branch oluşturulur: feature/ozellik-adi
3. Geliştirme sürecinde düzenli commit yapılır  
4. Geliştirme tamamlandıktan sonra Pull Request (PR) açılır  
5. En az bir takım üyesi tarafından Code Review yapılır  
6. Onaylanan PR, `main` branch'e merge edilir  
7. Merge sonrası CI/CD pipeline çalışır ve sistem deploy edilir  

---

## 🎯 Proje Hedefi

- Kullanıcıların sağlıklı beslenme alışkanlıkları kazanmasını sağlamak  
- Beslenme takibini kolaylaştırmak  
- Yapay zekâ ile kişiselleştirilmiş öneriler sunmak  
- Gıda israfını azaltmak  

---

## 📌 Not

Bu proje, Yazılım Mühendisliği dersi kapsamında Agile metodolojiler kullanılarak takım çalışması ile geliştirilmektedir.
