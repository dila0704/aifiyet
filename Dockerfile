# ==========================================
# Stage 1: Build
# ==========================================
FROM eclipse-temurin:17-jdk AS build

WORKDIR /app

# Maven wrapper ve pom.xml'i önce kopyala (cache optimizasyonu)
COPY mvnw .
COPY mvnw.cmd .
COPY .mvn .mvn
COPY pom.xml .

# Maven wrapper'a çalıştırma izni ver
RUN chmod +x mvnw

# Bağımlılıkları indir (kaynak kod değişmedikçe cache'lenir)
RUN ./mvnw dependency:resolve -B

# Kaynak kodu kopyala
COPY src ./src

# Uygulamayı paketle (testleri atla)
RUN ./mvnw clean package -Dmaven.test.skip=true -B

# ==========================================
# Stage 2: Run
# ==========================================
FROM eclipse-temurin:17-jre

WORKDIR /app

# Güvenlik: root olmayan kullanıcı oluştur
RUN groupadd -r appuser && useradd -r -g appuser appuser

# Build stage'den JAR dosyasını kopyala
COPY --from=build /app/target/*.jar app.jar

# Dosya sahipliğini ayarla
RUN chown appuser:appuser app.jar

# Root olmayan kullanıcıya geç
USER appuser

# Uygulama portu
EXPOSE 8080

# Uygulamayı başlat
ENTRYPOINT ["java", "-jar", "app.jar"]
