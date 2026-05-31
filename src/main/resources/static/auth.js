/* ============================================================
 * auth.js — Oturum yönetimi (korumalı sayfalarda kullanılır)
 *  - Sayfa açılışında oturum kontrol eder, yoksa giriş sayfasına yönlendirir
 *  - Sidebar'a kullanıcı bilgisi ve "Çıkış Yap" butonu ekler
 *  - window.AUTH ve "auth:ready" olayı ile uygulamaya kullanıcıyı sağlar
 * ============================================================ */
(function () {
  const API_BASE = window.location.origin + "/api";

  async function logout() {
    try {
      await fetch(`${API_BASE}/auth/logout`, { method: "POST" });
    } catch (e) {
      /* yoksay */
    }
    window.location.href = "giris.html";
  }

  window.AUTH = {
    getUser: () => window.CURRENT_USER || null,
    getUserId: () => (window.CURRENT_USER ? window.CURRENT_USER.id : null),
    logout: logout,
    // 401 durumunda otomatik girişe yönlendiren fetch sarmalayıcı
    fetch: async function (url, opts) {
      const res = await fetch(url, opts);
      if (res.status === 401) {
        window.location.href = "giris.html";
        throw new Error("Oturum sona erdi, lütfen tekrar giriş yapın.");
      }
      return res;
    }
  };

  function injectUserBox(user) {
    const sidebar = document.querySelector(".sidebar");
    if (!sidebar || sidebar.querySelector(".sidebar-user")) return;

    const initial = (user.ad || "?").trim().charAt(0).toUpperCase();
    const box = document.createElement("div");
    box.className = "sidebar-user";
    box.innerHTML = `
      <div class="sidebar-user-info">
        <div class="sidebar-user-avatar">${initial}</div>
        <div class="sidebar-user-text">
          <strong>${user.ad || "Kullanıcı"}</strong>
          <span>${user.eposta || ""}</span>
        </div>
      </div>
      <button type="button" class="logout-btn" id="logoutBtn">
        <span>⎋</span> Çıkış Yap
      </button>
    `;
    sidebar.appendChild(box);
    box.querySelector("#logoutBtn").addEventListener("click", logout);
  }

  async function init() {
    let user;
    try {
      const res = await fetch(`${API_BASE}/auth/me`);
      if (!res.ok) throw new Error("unauth");
      user = await res.json();
    } catch (e) {
      window.location.href = "giris.html";
      return;
    }

    window.CURRENT_USER = user;

    // İsim alanlarını doldur
    document.querySelectorAll("#userName, [data-user-name]").forEach(function (el) {
      el.textContent = user.ad;
    });

    injectUserBox(user);

    // Uygulama scriptlerine kullanıcının hazır olduğunu bildir
    document.dispatchEvent(new CustomEvent("auth:ready", { detail: user }));
  }

  document.addEventListener("DOMContentLoaded", init);
})();
