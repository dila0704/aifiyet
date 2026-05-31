// auth.js oturumu doğruladıktan sonra "auth:ready" olayını tetikler ve
// giriş yapan gerçek kullanıcıyı (id, ad, eposta) detay olarak gönderir.
document.addEventListener("auth:ready", function(authEvent) {
  const API_BASE = window.location.origin + "/api";
  const USER_ID = authEvent.detail.id; // Giriş yapan gerçek kullanıcı
  
  // --------------------------------------------------
  // 1. INGREDIENT MANAGEMENT (index.html)
  // --------------------------------------------------
  const form = document.getElementById("ingredientForm");
  const tableBody = document.getElementById("ingredientTableBody");
  const message = document.getElementById("message");
  
  if (tableBody) {
    loadIngredients();
  }

  if (form) {
    form.addEventListener("submit", function(e) {
      e.preventDefault();
      const ingredientName = document.getElementById("ingredientName").value.trim();
      const category = document.getElementById("category").value;
      const amount = document.getElementById("amount").value;
      const unit = document.getElementById("unit").value;
      const storage = document.getElementById("storage").value;
      const expiryDate = document.getElementById("expiryDate").value;
      const tags = document.getElementById("tags").value.trim();
      
      if (!ingredientName) return;

      const payload = {
        name: ingredientName,
        category: category,
        amount: parseFloat(amount) || 1,
        unit: unit,
        storage: storage,
        expiryDate: expiryDate,
        tags: tags
      };

      fetch(`${API_BASE}/ingredients`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
      })
      .then(res => res.json())
      .then(data => {
        message.textContent = `"${data.name}" eklendi!`;
        message.style.color = "green";
        form.reset();
        loadIngredients();
      });
    });
  }

  function loadIngredients() {
    fetch(`${API_BASE}/ingredients`)
      .then(res => res.json())
      .then(data => {
        tableBody.innerHTML = "";
        data.forEach(ing => {
          const tr = document.createElement("tr");
          tr.innerHTML = `
            <td>${ing.name}</td>
            <td>${ing.category || "-"}</td>
            <td>${ing.amount || "-"} ${ing.unit || ""}</td>
            <td>${ing.storage || "-"}</td>
            <td>${ing.expiryDate || "-"}</td>
            <td><span class="tag">${ing.tags || "yok"}</span></td>
            <td>
              <div class="table-actions">
                <button class="mini-btn danger-btn delete-btn" data-id="${ing.id}">Sil</button>
              </div>
            </td>
          `;
          tableBody.appendChild(tr);
        });

        // İstatistikleri (Overview Cards) Güncelle
        if (document.getElementById("stat-total")) {
            document.getElementById("stat-total").textContent = data.length;
            const uniqueCategories = new Set(data.map(i => i.category).filter(c => c)).size;
            document.getElementById("stat-categories").textContent = uniqueCategories;
            document.getElementById("stat-selected").textContent = data.length;
            document.getElementById("stat-new").textContent = data.filter(i => i.tags && i.tags.toLowerCase().includes("yeni")).length || Math.min(3, data.length); // mock if no "yeni" tag
        }
      });
  }

  if (tableBody) {
    tableBody.addEventListener("click", function(e) {
      if (e.target.classList.contains("delete-btn")) {
        const id = e.target.getAttribute("data-id");
        fetch(`${API_BASE}/ingredients/${id}`, { method: 'DELETE' })
          .then(() => loadIngredients());
      }
    });
  }

  // --------------------------------------------------
  // 2. AI RECIPE GENERATION & FAVORITES (index.html)
  // --------------------------------------------------
  const btnGenerateRecipe = document.getElementById("btnGenerateRecipe");
  let currentAiRecipe = null; // Son üretilen tarifi hafızada tut

  if (btnGenerateRecipe) {
    btnGenerateRecipe.addEventListener("click", function() {
      fetch(`${API_BASE}/ingredients`)
        .then(res => res.json())
        .then(ingredients => {
          const names = ingredients.map(i => i.name);
          if (names.length === 0) {
            alert("Lütfen önce malzeme ekleyin!");
            return;
          }
          
          btnGenerateRecipe.textContent = "Üretiliyor...";
          
          fetch(`${API_BASE}/tarifler/uret`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(names)
          })
          .then(res => res.json())
          .then(data => {
            btnGenerateRecipe.textContent = "Tarif Önerisi Al";
            if(data.hata) {
              alert(data.hata);
              return;
            }
            currentAiRecipe = data;
            showRecipeModal(data);
          })
          .catch(err => {
            btnGenerateRecipe.textContent = "Tarif Önerisi Al";
            alert("API Hatası: " + err.message);
          });
        });
    });
  }

  function showRecipeModal(data) {
    const modal = document.getElementById("recipeModalOverlay");
    if (!modal) return;
    
    document.getElementById("aiRecipeTitle").textContent = data.yemekAdi;
    
    const metas = modal.querySelectorAll(".meta-item strong");
    if (metas.length >= 3 && data.besinDegerleri) {
      metas[0].textContent = data.hazirlikSuresi;
      metas[1].textContent = data.besinDegerleri.kalori + " kcal";
      metas[2].textContent = "Orta";
    }

    const ingList = modal.querySelector(".recipe-ingredients-list ul");
    if (ingList && data.kullanilanMalzemeler) {
      ingList.innerHTML = data.kullanilanMalzemeler.map(m => `<li><span class="check-icon">✔️</span> ${m}</li>`).join("");
    }
    
    const stepList = modal.querySelector(".recipe-instructions-list ol");
    if (stepList && data.adimAdimTarif) {
      stepList.innerHTML = data.adimAdimTarif.map(s => `<li>${s}</li>`).join("");
    }

    modal.style.display = "flex";
  }

  const closeModalBtn = document.getElementById("closeModalBtn");
  if (closeModalBtn) {
    closeModalBtn.addEventListener("click", () => {
      document.getElementById("recipeModalOverlay").style.display = "none";
    });
  }

  const btnRegenerate = document.getElementById("btnRegenerate");
  if (btnRegenerate) {
    btnRegenerate.addEventListener("click", () => {
      document.getElementById("recipeModalOverlay").style.display = "none";
      btnGenerateRecipe.click(); // Programmatically click the generate button again
    });
  }

  const btnAddFavorite = document.getElementById("btnAddFavorite");
  if (btnAddFavorite) {
    btnAddFavorite.addEventListener("click", () => {
      if (!currentAiRecipe) return;
      fetch(`${API_BASE}/favorites?userId=${USER_ID}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(currentAiRecipe)
      }).then((res) => {
        if (!res.ok) {
            throw new Error("Sunucu hatası! Veritabanınız güncel olmayabilir.");
        }
        alert("Tarif favorilere eklendi! Favoriler sayfasına yönlendiriliyorsunuz.");
        window.location.href = "favoriler.html";
      }).catch(err => {
        alert("Hata oluştu: " + err);
      });
    });
  }

  // --------------------------------------------------
  // 3. FAVORITES PAGE (favoriler.html)
  // --------------------------------------------------
  const favoritesGrid = document.getElementById("favoritesGrid");
  let favoriteRecipes = []; // Detay modalı için tariflerin hafızada tutulması
  if (favoritesGrid) {
    fetch(`${API_BASE}/favorites?userId=${USER_ID}`)
      .then(res => res.json())
      .then(data => {
        favoriteRecipes = data;
        favoritesGrid.innerHTML = "";
        if (data.length === 0) {
          favoritesGrid.innerHTML = "<p>Henüz favori tarifiniz yok.</p>";
          return;
        }
        data.forEach(recipe => {
          const card = document.createElement("div");
          card.className = "favorite-card";
          card.innerHTML = `
            <div class="fav-card-image" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); cursor: pointer;" data-detail="${recipe.id}">
              <span class="fav-badge">⭐ Favori</span>
            </div>
            <div class="fav-card-body">
              <h3>${recipe.ad}</h3>
              <p>Yapay zeka tarafından özel olarak üretildi.</p>
              <div class="fav-card-meta">
                <span>⏱️ ${recipe.sureDk || 0} dk</span>
                <span>🔥 ${recipe.kalori || 0} kcal</span>
              </div>
            </div>
            <div class="fav-card-footer">
              <button class="mini-btn" onclick="showFavDetail(${recipe.id})">👁️ Detay</button>
              <button class="mini-btn danger-btn" onclick="removeFav(${recipe.id})">🗑️ Kaldır</button>
            </div>
          `;
          card.querySelector("[data-detail]").addEventListener("click", () => window.showFavDetail(recipe.id));
          favoritesGrid.appendChild(card);
        });
      })
      .catch(err => {
        console.error("Favoriler yüklenirken hata oluştu:", err);
        favoritesGrid.innerHTML = `<p style="color:red;">Veriler yüklenirken bir hata oluştu: ${err.message}</p>`;
      });
  }

  // Favori tarif detay modalını doldur ve göster
  window.showFavDetail = function(id) {
    const recipe = favoriteRecipes.find(r => r.id === id);
    const modal = document.getElementById("recipeModal");
    if (!recipe || !modal) return;

    document.getElementById("modalRecipeTitle").textContent = recipe.ad;

    const metas = modal.querySelectorAll(".recipe-meta-bar .meta-item strong");
    if (metas.length >= 2) {
      metas[0].textContent = (recipe.sureDk || 0) + " dk";
      metas[1].textContent = (recipe.kalori || 0) + " kcal";
    }

    const ingList = document.getElementById("modalIngredients");
    const malzemeler = recipe.malzemelerListesi || [];
    ingList.innerHTML = malzemeler.length
      ? malzemeler.map(m => `<li>✔️ ${m}</li>`).join("")
      : "<li>Malzeme bilgisi bulunmuyor.</li>";

    const instr = document.getElementById("modalInstructions");
    const adimlar = recipe.adimAdimTarif || [];
    instr.innerHTML = adimlar.length
      ? "<ol style='padding-left: 20px; margin: 0;'>" + adimlar.map(s => `<li style="margin-bottom: 8px;">${s}</li>`).join("") + "</ol>"
      : (recipe.hazirlanis || "Yapılış adımı bulunmuyor.");

    modal.style.display = "flex";
  };

  const closeFavModal = document.getElementById("closeModal");
  if (closeFavModal) {
    closeFavModal.addEventListener("click", () => {
      document.getElementById("recipeModal").style.display = "none";
    });
  }

  window.removeFav = function(id) {
    fetch(`${API_BASE}/favorites/${id}?userId=${USER_ID}`, { method: 'DELETE' })
      .then(() => location.reload());
  };

  // --------------------------------------------------
  // 4. DASHBOARD / PROFILE (profil.html)
  // --------------------------------------------------
  const kpiRecipes = document.getElementById("kpi-recipes");
  if (kpiRecipes) {
    fetch(`${API_BASE}/dashboard/summary?userId=${USER_ID}`)
      .then(res => res.json())
      .then(data => {
        if (document.getElementById("userName")) {
            document.getElementById("userName").textContent = data.userName;
        }
        // KPIs
        document.getElementById("kpi-recipes").textContent = data.totalFavorites;
        document.getElementById("kpi-ingredients").textContent = data.activeIngredients;
        document.getElementById("kpi-calories").textContent = data.averageCalories;
        document.getElementById("kpi-calories-bar").style.width = Math.min((data.averageCalories / 2000) * 100, 100) + "%";

        // Sağlıklı Seçim Skoru (haftalık takip düzenliliği)
        const healthEl = document.getElementById("kpi-health");
        const healthBar = document.getElementById("kpi-health-bar");
        if (healthEl) healthEl.textContent = "%" + (data.healthScore || 0);
        if (healthBar) healthBar.style.width = Math.min(data.healthScore || 0, 100) + "%";
        
        // Critical Stock Table
        const stockTable = document.getElementById("criticalStockTable");
        if (data.criticalStock) {
          stockTable.innerHTML = data.criticalStock.map(i => `
            <tr>
              <td><strong>${i.name}</strong></td>
              <td>${i.category || "-"}</td>
              <td>${i.amount || "-"} ${i.unit || ""}</td>
              <td><span class="badge warning">Azalıyor</span></td>
            </tr>
          `).join("");
        }

        // Bugünkü Makro Dağılımı (Donut) — gerçek verilere göre
        const donut = document.getElementById("macroDonut");
        if (donut && data.dailyProgress) {
          const p = data.dailyProgress;
          const toplam = (p.toplamProtein || 0) + (p.toplamKarbonhidrat || 0) + (p.toplamYag || 0);
          const yuzde = (deger) => toplam > 0 ? Math.round((deger / toplam) * 100) : 0;
          const pPro = yuzde(p.toplamProtein);
          const pCarb = yuzde(p.toplamKarbonhidrat);
          const pFat = Math.max(0, 100 - pPro - pCarb); // yuvarlama farkını yağa ekle

          if (toplam > 0) {
            donut.style.background =
              `conic-gradient(#6366f1 0% ${pPro}%, #10b981 ${pPro}% ${pPro + pCarb}%, #f59e0b ${pPro + pCarb}% 100%)`;
          } else {
            donut.style.background = "conic-gradient(#e2e8f0 0% 100%)";
          }
          document.getElementById("donutTopValue").textContent = "%" + pPro;
          document.getElementById("legProtein").textContent = "%" + pPro;
          document.getElementById("legCarbs").textContent = "%" + pCarb;
          document.getElementById("legFat").textContent = "%" + (toplam > 0 ? pFat : 0);
        }

        // Daily Goals
        const goalsList = document.getElementById("dailyGoalsList");
        if (data.dailyProgress) {
          const p = data.dailyProgress;
          goalsList.innerHTML = `
            <div class="goal-item">
              <div class="goal-info"><span>🔥 Kalori (2000)</span><strong>${p.toplamKalori}</strong></div>
              <div class="goal-bar"><div class="goal-fill" style="width: ${Math.min((p.toplamKalori/2000)*100, 100)}%; background: #f59e0b;"></div></div>
            </div>
            <div class="goal-item">
              <div class="goal-info"><span>🥩 Protein (120g)</span><strong>${p.toplamProtein}g</strong></div>
              <div class="goal-bar"><div class="goal-fill" style="width: ${Math.min((p.toplamProtein/120)*100, 100)}%; background: #6366f1;"></div></div>
            </div>
            <div class="goal-item">
              <div class="goal-info"><span>🌾 Karbonhidrat (250g)</span><strong>${p.toplamKarbonhidrat}g</strong></div>
              <div class="goal-bar"><div class="goal-fill" style="width: ${Math.min((p.toplamKarbonhidrat/250)*100, 100)}%; background: #10b981;"></div></div>
            </div>
          `;
        }

        // Weekly Chart
        const chartGrid = document.getElementById("weeklyChartGrid");
        if (data.weeklyMacros && data.weeklyMacros.length > 0) {
          chartGrid.innerHTML = data.weeklyMacros.map(m => `
            <div class="chart-column">
              <div class="bar protein" style="height: ${Math.min(m.protein, 100)}%;"></div>
              <div class="bar carbs" style="height: ${Math.min(m.carbs, 100)}%;"></div>
              <span class="day-label">${m.dayName}</span>
            </div>
          `).join("");
        }
      });
  }
});