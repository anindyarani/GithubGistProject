# GitHub Gist Testing Project

## Deskripsi
Project ini bertujuan untuk melakukan pengujian pada fitur **GitHub Gist** menggunakan dua pendekatan, 
yaitu **manual testing** dan **automation testing**. Pengujian difokuskan pada fungsi utama GitHub Gist 
untuk memastikan fitur berjalan dengan baik pada skenario penggunaan normal.

---

## Scope Pengujian
Pengujian dilakukan pada fitur-fitur berikut:
- Create Gist
- Update Gist
- Delete Gist
- View Gist

---

## Testing Approach

### 1. Manual Testing
Manual testing dilakukan untuk memverifikasi fungsionalitas GitHub Gist secara langsung melalui browser.

- Test case dibuat dan dieksekusi menggunakan **Google Sheet**
- Pengujian mencakup:
  - Happy path testing
  - Observasi perilaku sistem
- **Hasil pengujian dicatat secara manual** melalui link dokumentasi hasil testing
- **Bug / issue yang ditemukan dicatat dan dikelola menggunakan Trello**

---

### 2. Automation Testing
Automation testing dilakukan untuk menguji fungsionalitas GitHub Gist secara otomatis.

- Fokus pengujian: **Happy Path Scenario**
- Automation digunakan untuk memastikan fitur utama dapat dijalankan secara konsisten dan stabil

**Detail teknis automation:**
- Framework: **Selenium WebDriver**
- Bahasa Pemrograman: **Java 17**
- Browser: **Google Chrome**
- Test Framework: **TestNG 7**
- Build Tool: **Gradle (Kotlin DSL)**
- Reporting: **TestNG Report**

---

## Tools & Technology
- **Java 17**
- **Selenium Java 4.35**
- **TestNG 7**
- **Gradle (Kotlin DSL)**
- **Google Chrome**
- **Google Sheet** (Manual Test Case & Test Result)
- **Trello** (Bug Reporting & Issue Tracking)

---

## Test Environment
- Platform: Web
- Browser: Google Chrome
- Build Tool: Gradle (Kotlin DSL)
- Java Version: Java 17

---

## Cara Menjalankan Automation Test
1. Clone repository ini
2. Pastikan **Java 17** dan **Gradle** sudah ter-install
3. Buka project menggunakan IDE (IntelliJ IDEA disarankan)
4. Jalankan automation test dengan perintah:
