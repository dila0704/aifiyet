# ==========================================
# Beslenme Takip Sistemi - Makefile
# ==========================================

.PHONY: help up down restart build rebuild logs logs-app logs-db \
        ps shell-app shell-db db-cli clean clean-all \
        env dev test package

.DEFAULT_GOAL := help

# ==========================================
# Yardım
# ==========================================

help: ## Tüm komutları listele
	@echo ""
	@echo "  Beslenme Takip Sistemi - Komutlar"
	@echo "  ═══════════════════════════════════════"
	@echo ""
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | \
		awk 'BEGIN {FS = ":.*?## "}; {printf "  \033[36m%-18s\033[0m %s\n", $$1, $$2}'
	@echo ""

# ==========================================
# Docker - Temel
# ==========================================

up: env ## Tüm servisleri başlat
	docker compose up -d

down: ## Tüm servisleri durdur
	docker compose down

restart: ## Tüm servisleri yeniden başlat
	docker compose restart

build: env ## İmajı build et ve başlat
	docker compose up -d --build

rebuild: ## Sıfırdan build et (cache olmadan)
	docker compose build --no-cache
	docker compose up -d

# ==========================================
# Docker - İzleme
# ==========================================

logs: ## Tüm servislerin loglarını göster
	docker compose logs -f

logs-app: ## Sadece uygulama loglarını göster
	docker compose logs -f app

logs-db: ## Sadece veritabanı loglarını göster
	docker compose logs -f db

ps: ## Çalışan container'ları listele
	docker compose ps

# ==========================================
# Docker - Erişim
# ==========================================

shell-app: ## Uygulama container'ına bağlan
	docker compose exec app sh

shell-db: ## Veritabanı container'ına bağlan
	docker compose exec db sh

db-cli: ## PostgreSQL CLI'a bağlan
	docker compose exec db psql -U $${DB_USERNAME:-postgres} -d $${DB_NAME:-beslenme_db}

# ==========================================
# Docker - Temizlik
# ==========================================

clean: ## Container'ları durdur ve kaldır
	docker compose down --remove-orphans

clean-all: ## Her şeyi sil (volume dahil - VERİLER SİLİNİR!)
	@echo "\033[31m⚠  DİKKAT: Veritabanı verileri silinecek!\033[0m"
	@read -p "Devam etmek istiyor musunuz? [y/N] " confirm && \
		[ "$$confirm" = "y" ] || [ "$$confirm" = "Y" ] && \
		docker compose down -v --remove-orphans || \
		echo "İptal edildi."

# ==========================================
# Ortam
# ==========================================

env: ## .env dosyasını oluştur (yoksa)
	@if [ ! -f .env ]; then \
		cp .env.example .env; \
		echo "\033[32m✓ .env dosyası oluşturuldu. Değerleri düzenleyin: nano .env\033[0m"; \
	fi

# ==========================================
# Lokal Geliştirme (Docker'sız)
# ==========================================

dev: ## Uygulamayı lokal olarak çalıştır
	./mvnw spring-boot:run

test: ## Testleri çalıştır
	./mvnw test

package: ## JAR dosyası oluştur
	./mvnw clean package -DskipTests
