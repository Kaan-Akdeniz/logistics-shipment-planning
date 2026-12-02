# Logistics Shipment Planning System

![Java](https://img.shields.io/badge/Java-JDK%208%2B-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Paradigm](https://img.shields.io/badge/Paradigm-OOP-blue?style=flat)
![Interface](https://img.shields.io/badge/Interface-Console%20CLI-4D4D4D?style=flat)
![Dependencies](https://img.shields.io/badge/Dependencies-None-brightgreen?style=flat)

A console-based, object-oriented logistics and shipment management system built with pure Java (`canta` package). The project demonstrates core Object-Oriented Programming (OOP) principles—including abstraction, inheritance, polymorphism, interfaces, enums, and composition—within an interactive shipment planning workflow.

---

## Key Features

- **Staff Authentication:** Login verification handled via `KimlikDogrulama` with a maximum of **3 failed attempts** before automatic system lockout.
- **Multi-Tier Shipment Types:**
  - **Standard (`StandartSevkiyat`):** Base shipment handling and standard cost calculation.
  - **Express (`EkspresSevkiyat`):** Priority delivery supporting urgency multipliers: Next-Day (`x1.30`), Same-Day (`x1.75`), and VIP Courier (`x2.20`).
  - **Cold-Chain (`SogukZincirSevkiyat`):** Temperature-controlled logistics supporting target temperatures between `-80°C` and `+25°C`.
- **Dynamic Cost & Revenue Calculation:** Polymorphic pricing via the `Fiyatlandirilabilir` interface, plus total expected company revenue reporting (in TL).
- **Lifecycle & Status Tracking:** Lookup shipments by tracking number (e.g., `TR-1001`) and update statuses across `HAZIRLANIYOR`, `YOLDA`, `DAGITIMDA`, `TESLIM_EDILDI`, and `IPTAL`.
- **Route & Mode Composition:** Pairs origin, destination, and distance (`Rota`) with transportation modes (`KARAYOLU`, `HAVAYOLU`, `DENIZYOLU`).
- **Resilient Console Input:** Validates numeric inputs, supports both `,` and `.` decimal separators, and handles domain validation errors (`IllegalArgumentException`) gracefully.

---

## Architecture & OOP Design (`src/canta`)

All domain models, contracts, and services reside in the `canta` package. Class and identifier names are written in Turkish to match the domain context, while adhering to clean OOP responsibilities:

### Class Hierarchy & Responsibilities

- **Abstract Base Class**
  - `Sevkiyat` — Defines shared shipment attributes, validation, and core abstract behaviors.
- **Specialized Subclasses (Inheritance & Polymorphism)**
  - `StandartSevkiyat` — Standard shipment handling and base pricing logic.
  - `EkspresSevkiyat` — Priority shipment handling with urgency-based pricing multipliers.
  - `SogukZincirSevkiyat` — Temperature-controlled cold-chain handling (`-80°C` to `+25°C`) and specialized pricing.
- **Interfaces (Contracts)**
  - `Fiyatlandirilabilir` — Contract for calculating shipment costs (`maliyetHesapla()`).
  - `TakipEdilebilir` — Contract for retrieving tracking summaries and updating shipment statuses.
- **Enums (Type-Safe Domain Constants)**
  - `AciliyetSeviyesi` — `ERTESI_GUN` (`x1.30`), `AYNI_GUN` (`x1.75`), `VIP_KURYE` (`x2.20`).
  - `SevkiyatDurumu` — `HAZIRLANIYOR`, `YOLDA`, `DAGITIMDA`, `TESLIM_EDILDI`, `IPTAL`.
  - `TasimaTipi` — `KARAYOLU`, `HAVAYOLU`, `DENIZYOLU`.
- **Composition, Services & Entry Point**
  - `Rota` — Route model (origin, destination, distance in km) composed into `Sevkiyat`.
  - `KimlikDogrulama` — Staff authentication with a 3-attempt security limit.
  - `LojistikYoneticisi` — Manages shipment records, lookups, listings, and total expected revenue calculations.
  - `Main` — Console application entry point, interactive menu loop, and input validation helpers.

### Design Overview

```text
             «interface»                 «interface»
         Fiyatlandirilabilir           TakipEdilebilir
                  ▲                           ▲
                  └─────────────┬─────────────┘
                                │ implements
                         «abstract»
                          Sevkiyat  ◆────▶  Rota (Composition)
                         ▲   ▲    ▲
         ┌───────────────┘   │    └───────────────┐
         │                   │                    │
  StandartSevkiyat    EkspresSevkiyat    SogukZincirSevkiyat
```

---

## Project Structure

```text
logistics-shipment-planning/
├── .classpath
├── .gitignore
├── .project
├── README.md
└── src/
    └── canta/
        ├── AciliyetSeviyesi.java
        ├── EkspresSevkiyat.java
        ├── Fiyatlandirilabilir.java
        ├── KimlikDogrulama.java
        ├── LojistikYoneticisi.java
        ├── Main.java
        ├── Rota.java
        ├── Sevkiyat.java
        ├── SevkiyatDurumu.java
        ├── SogukZincirSevkiyat.java
        ├── StandartSevkiyat.java
        ├── TakipEdilebilir.java
        └── TasimaTipi.java
```

---

## Tech Stack & Prerequisites

- **Language:** Java Standard Edition (**JDK 8+** compatible; **JDK 17+ LTS** recommended)
- **Libraries:** Pure Java SE (zero external dependencies)
- **Paradigm:** Object-Oriented Programming (OOP)
- **IDE Support:** Ready for Eclipse IDE (`.project`, `.classpath`), IntelliJ IDEA, or VS Code

Verify your Java installation before running:

```bash
java -version
javac -version
```

---

## How to Run

### Option 1: Command Line (Recommended)

1. Clone the repository and enter the project directory:
   ```bash
   git clone https://github.com/Kaan-Akdeniz/logistics-shipment-planning.git
   cd logistics-shipment-planning
   ```

2. Create the output directory, compile with UTF-8 encoding, and run `canta.Main`:

   **macOS / Linux / Git Bash:**
   ```bash
   mkdir -p bin
   javac -d bin -encoding UTF-8 src/canta/*.java
   java -cp bin canta.Main
   ```

   **Windows (PowerShell / Command Prompt):**
   ```powershell
   mkdir bin
   javac -d bin -encoding UTF-8 src/canta/*.java
   java -cp bin canta.Main
   ```

### Option 2: Eclipse IDE

1. Clone the repository:
   ```bash
   git clone https://github.com/Kaan-Akdeniz/logistics-shipment-planning.git
   ```
2. Open **Eclipse IDE** and go to **File > Import > General > Existing Projects into Workspace**.
3. Select the cloned `logistics-shipment-planning` directory and click **Finish**.
4. Right-click `src/canta/Main.java` and select **Run As > Java Application**.

---

## Default Login Credentials

The application prompts for staff credentials via `KimlikDogrulama` on startup (maximum 3 attempts):

| Role | Username | Password |
| :--- | :--- | :--- |
| Staff (Default) | `admin` | `1234` |

---

## Sample Console Flow

```text
============================================================
        LOJISTIK SEVKIYAT SISTEMI - PERSONEL GIRISI         
============================================================
Kullanici Adi : admin
Sifre         : 1234

Giris basarili! Hos geldiniz, admin.


==================== ANA MENU ====================
1. Yeni Sevkiyat Ekle (Standart / Ekspres / Soguk Zincir)
2. Tum Sevkiyatlari Listele
3. Takip Numarasi ile Sevkiyat Sorgula
4. Sevkiyat Durumu Guncelle
5. Toplam Geliri Goruntule
6. Cikis
==================================================
Seciminiz (1-6): 1

--- YENI SEVKIYAT KAYDI ---
Sevkiyat Turunu Seciniz:
1 - Standart Sevkiyat
2 - Ekspres Sevkiyat
3 - Soguk Zincir Sevkiyat
Tur (1-3): 2
Takip Numarasi (Orn: TR-1001) : TR-1001
Cikis Noktasi (Orn: Istanbul) : Istanbul
Varis Noktasi (Orn: Ankara)   : Ankara
Mesafe (km)    : 450
Agirlik (kg)  : 12.5
Hacim (desi)    : 15
Tasima Tipi: 1-KARAYOLU | 2-HAVAYOLU | 3-DENIZYOLU
Tasima Tipi Secimi (1-3): 1
Aciliyet Seviyesi Seciniz:
1 - Ertesi Gun Teslimat (x1.30)
2 - Ayni Gun Teslimat   (x1.75)
3 - VIP / Ozel Kurye    (x2.20)
Aciliyet Secimi (1-3): 2
```

---

## Future Improvements

- Persist shipment records to a file (JSON/CSV) or relational database.
- Add unit tests using JUnit for pricing (`Fiyatlandirilabilir`) and tracking (`TakipEdilebilir`) logic.
- Migrate build management to Maven or Gradle and exclude IDE-specific files from version control.

---

## Author

- **Kaan Akdeniz** — [GitHub Profile](https://github.com/Kaan-Akdeniz)