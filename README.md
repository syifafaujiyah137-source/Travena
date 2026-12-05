# TRAVENA – Smart Travel Planner and Budget Management

**Plan Your Adventure Better**

TRAVENA merupakan aplikasi desktop berbasis Java yang dirancang untuk membantu pengguna merencanakan perjalanan wisata secara lebih terstruktur. Aplikasi ini mengintegrasikan pengelolaan jadwal perjalanan (itinerary), perhitungan estimasi anggaran, serta rekomendasi dan alternatif destinasi wisata dalam satu sistem.

Project ini dikembangkan untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah **Pemrograman Berorientasi Objek (PBO)** dengan kode proyek **D20**.

---

## 📌 Daftar Isi

- [Tentang Project](#-tentang-project)
- [Latar Belakang](#-latar-belakang)
- [Fitur Utama](#-fitur-utama)
- [Teknologi yang Digunakan](#-teknologi-yang-digunakan)
- [Struktur Project](#-struktur-project)
- [Konsep Object Oriented Programming](#-konsep-object-oriented-programming)
- [Persyaratan Sistem](#-persyaratan-sistem)
- [Cara Instalasi dan Menjalankan Aplikasi](#-cara-instalasi-dan-menjalankan-aplikasi)
- [Data Demo](#-data-demo)
- [Dokumentasi](#-dokumentasi)
- [Tim Pengembang](#-tim-pengembang)

---

## 📖 Tentang Project

TRAVENA (Smart Travel Planner and Budget Management) adalah aplikasi desktop yang membantu pengguna mengelola kebutuhan perjalanan wisata mulai dari penyusunan jadwal hingga perencanaan anggaran.

Aplikasi ini menyediakan empat menu utama:

1. **Dashboard** – Menampilkan halaman utama dan navigasi aplikasi.
2. **Itinerary** – Membuat, mengatur, menyimpan, dan membuka jadwal perjalanan.
3. **Budget Management** – Menghitung estimasi biaya tiket, pengeluaran tambahan, total biaya, dan sisa anggaran.
4. **Recommendation** – Memberikan rekomendasi serta alternatif destinasi berdasarkan kategori dan batas harga tiket.

TRAVENA dikembangkan menggunakan pendekatan Object Oriented Programming (OOP) dengan pemisahan komponen model, service, repository, dan user interface.

## 🎯 Latar Belakang

Perencanaan perjalanan wisata membutuhkan berbagai persiapan, seperti menentukan destinasi, mengatur jadwal kunjungan, memperkirakan biaya, dan menyiapkan alternatif apabila terjadi perubahan rencana.

TRAVENA dikembangkan sebagai solusi untuk mengintegrasikan kebutuhan tersebut dalam satu aplikasi sehingga pengguna dapat menyusun perjalanan dan memperkirakan kebutuhan biaya dengan lebih mudah.

## ✨ Fitur Utama

### 1. Dashboard
- Menampilkan halaman utama aplikasi.
- Menyediakan navigasi ke seluruh fitur TRAVENA.

### 2. Itinerary Management
- Membuat perjalanan berdasarkan nama dan rentang tanggal.
- Menambahkan destinasi ke dalam jadwal perjalanan.
- Mengatur tanggal dan waktu kunjungan.
- Menghapus kunjungan.
- Memvalidasi tanggal perjalanan dan jadwal yang bertabrakan.
- Menyimpan dan membuka kembali itinerary menggunakan ID perjalanan.

### 3. Budget Management
- Mengatur batas anggaran perjalanan.
- Menentukan jumlah wisatawan.
- Menghitung estimasi tiket berdasarkan destinasi dalam itinerary.
- Menambahkan dan menghapus pengeluaran tambahan.
- Menghitung total pengeluaran dan sisa anggaran.
- Menampilkan status anggaran berdasarkan hasil perhitungan.

### 4. Destination Recommendation
- Menampilkan rekomendasi destinasi wisata.
- Menyaring destinasi berdasarkan kategori.
- Menentukan batas maksimal harga tiket.
- Mengurutkan hasil rekomendasi berdasarkan harga.

### 5. Alternative Destination
- Memilih kunjungan yang mengalami gangguan.
- Mencari destinasi pengganti berdasarkan preferensi.
- Mengecualikan destinasi yang sudah terdapat dalam itinerary.
- Menampilkan alternatif tanpa mengubah jadwal perjalanan secara otomatis.

---

## 🛠 Teknologi yang Digunakan

| Teknologi | Keterangan |
|---|---|
| Java 17+ | Bahasa pemrograman utama |
| Java Swing | Pengembangan antarmuka desktop |
| Apache Maven | Pengelolaan dan build project |
| Java Properties | Penyimpanan data itinerary secara lokal |
| Git & GitHub | Version control dan kolaborasi tim |

---

## 📂 Struktur Project

```text
smart-travel-planner-d20/
│
├── .github/
│   └── pull_request_template.md
│
├── docs/
│   └── DIAGRAM.md
│
├── src/
│   └── main/
│       └── java/
│           └── travelplanner/
│               ├── Main.java
│               │
│               ├── demo/
│               │   └── DemoData.java
│               │
│               ├── model/
│               │   ├── BudgetSummary.java
│               │   ├── Destination.java
│               │   ├── Expense.java
│               │   ├── FixedExpense.java
│               │   ├── Preference.java
│               │   ├── Trip.java
│               │   ├── UnitExpense.java
│               │   └── Visit.java
│               │
│               ├── repository/
│               │   ├── TripRepository.java
│               │   └── LocalTripRepository.java
│               │
│               ├── service/
│               │   ├── BudgetService.java
│               │   ├── ItineraryService.java
│               │   └── RecommendationService.java
│               │
│               └── ui/
│                   ├── BudgetPanel.java
│                   ├── DashboardPanel.java
│                   ├── ItineraryPanel.java
│                   ├── RecommendationPanel.java
│                   ├── TripSession.java
│                   └── Ui.java
│
├── data-local/
├── run-demo.ps1
├── pom.xml
├── .gitignore
└── README.md
```

### Penjelasan Package

- **model**: Menyimpan struktur objek dan data utama aplikasi.
- **demo**: Menyediakan data simulasi untuk kebutuhan demonstrasi.
- **service**: Menangani logika bisnis seperti pengelolaan itinerary, perhitungan anggaran, dan rekomendasi.
- **repository**: Mengelola proses penyimpanan dan pembacaan data perjalanan.
- **ui**: Mengatur tampilan antarmuka dan interaksi pengguna.

---

## 🧩 Konsep Object Oriented Programming

TRAVENA menerapkan empat pilar utama OOP:

### 1. Encapsulation
Menggunakan atribut `private` pada class model serta menyediakan akses melalui metode yang sesuai untuk menjaga pengelolaan data objek.

### 2. Inheritance
Menggunakan pewarisan antara class `Expense` dengan subclass:
- `FixedExpense`
- `UnitExpense`

Kedua subclass memiliki implementasi perhitungan biaya masing-masing.

### 3. Polymorphism
Menggunakan metode `totalIdr()` yang dapat dipanggil melalui tipe objek `Expense`, tetapi menghasilkan perhitungan sesuai jenis pengeluarannya.

### 4. Abstraction
Menggunakan:
- Abstract class `Expense`.
- Interface `TripRepository`.

Konsep ini membantu memisahkan kontrak dan implementasi dalam sistem.

---

## 💻 Persyaratan Sistem

Sebelum menjalankan aplikasi, pastikan perangkat memiliki:

- Java Development Kit (JDK) versi 17 atau lebih baru.
- Java compiler (`javac`).
- Apache Maven (jika menggunakan metode Maven).
- Sistem operasi Windows untuk menjalankan script `run-demo.ps1`.
- IDE Java seperti Apache NetBeans, IntelliJ IDEA, atau IDE lain yang mendukung Maven.

---

## 🚀 Cara Instalasi dan Menjalankan Aplikasi

### 1. Clone Repository

Buka terminal atau PowerShell, kemudian jalankan:

```bash
git clone https://github.com/USERNAME/smart-travel-planner-d20.git
```

Masuk ke folder project:

```bash
cd smart-travel-planner-d20
```

Ganti `USERNAME` dengan username GitHub pemilik repository.

### 2. Periksa Versi Java

```bash
java -version
javac -version
```

Pastikan menggunakan JDK 17 atau lebih baru.

### 3. Menjalankan Aplikasi

**Metode A – Menggunakan Maven**

```bash
mvn compile exec:java
```

**Metode B – Menggunakan PowerShell (Windows)**

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\run-demo.ps1
```

**Metode C – Menggunakan IDE**

1. Buka Apache NetBeans atau IntelliJ IDEA.
2. Pilih Open Project.
3. Arahkan ke folder project yang memiliki file `pom.xml`.
4. Pastikan JDK yang digunakan versi 17 atau lebih baru.
5. Buka `src/main/java/travelplanner/Main.java`.
6. Jalankan class `Main`.

Setelah berhasil dijalankan, jendela aplikasi TRAVENA akan ditampilkan.

---

## 🗂 Data Demo

TRAVENA menyediakan data simulasi untuk membantu demonstrasi fitur aplikasi.

Contoh perjalanan:

**Akhir Pekan Bandung**
- ID Trip: TR01
- Tanggal: 12–13 Desember 2026
- Destinasi pertama: Taman Hutan Kota
- Destinasi kedua: Galeri Kota

Contoh perhitungan anggaran:

| Komponen | Total |
|---|---:|
| Tiket Taman Hutan Kota (2 orang) | Rp50.000 |
| Tiket Galeri Kota (2 orang) | Rp60.000 |
| Transportasi | Rp150.000 |
| **Total Pengeluaran** | **Rp260.000** |
| Batas Anggaran | Rp750.000 |
| **Sisa Anggaran** | **Rp490.000** |

Data katalog destinasi yang digunakan merupakan data simulasi, bukan data real-time dari layanan eksternal.

### Penyimpanan Data

Data itinerary disimpan secara lokal menggunakan format `.properties` pada folder `data-local/`. Data ini dapat dibuka kembali menggunakan ID perjalanan.

Folder `data-local/` dan `target/` tidak disertakan dalam version control karena sudah diatur dalam `.gitignore`.

---

## 📚 Dokumentasi

Dokumentasi perancangan dan pemodelan sistem TRAVENA tersedia dalam folder `docs/`.

### DIAGRAM.md – Dokumentasi Diagram UML

[**Lihat Dokumentasi Diagram TRAVENA →**](docs/DIAGRAM.md)

File ini mencakup dokumentasi diagram berdasarkan tahapan Object Oriented Analysis (OOA) dan Object Oriented Design (OOD), meliputi:

| No. | Diagram | Keterangan |
|---|---|---|
| 1 | Use Case Diagram | Menggambarkan interaksi aktor dengan sistem. |
| 2 | Conceptual Class Diagram | Menggambarkan struktur dan hubungan kelas pada tahap analisis. |
| 3 | Design Class Diagram | Menggambarkan struktur kelas pada tahap perancangan. |
| 4 | Sequence Diagram | Menggambarkan urutan komunikasi antarobjek dalam sistem. |
| 5 | Activity Diagram | Menggambarkan alur aktivitas dan proses sistem. |

Setiap diagram dilengkapi dengan penjelasan, alur proses, serta kode Mermaid untuk membantu visualisasi dan pemahaman rancangan aplikasi.

---

## 👥 Tim Pengembang

Project ini dikembangkan oleh Kelompok D20 untuk mata kuliah Pemrograman Berorientasi Objek.

| No. | Nama Anggota | NIM | Tanggung Jawab |
|---|---|---|---|
| 1 | Hany Nurapriliah | 257006111039 | Itinerary dan penyimpanan |
| 2 | Viola Diva Ananda | 257006111037 | Budget Management |
| 3 | Syifa Faujiyah Noor Fajrin | 257006111063 | Recommendation dan alternatif |

**Program Studi Informatika**  
**Fakultas Teknik – Universitas Siliwangi**  
**2026**

---

## 📄 Lisensi

Project ini dikembangkan untuk keperluan akademik sebagai bagian dari tugas Ujian Akhir Semester mata kuliah Pemrograman Berorientasi Objek.

---

**TRAVENA – Plan Your Adventure Better.**
