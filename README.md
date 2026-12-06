# TRAVENA – Smart Travel Planner and Budget Management

**Explore More, Worry Less**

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
- [Pengujian Aplikasi](#-pengujian-aplikasi)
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

## 🧪 Pengujian Aplikasi

Pengujian dilakukan untuk memastikan setiap fitur TRAVENA berjalan sesuai dengan kebutuhan dan hasil yang diharapkan. Pengujian mencakup validasi itinerary, penyimpanan data, perhitungan anggaran, pencarian rekomendasi, pencarian alternatif destinasi, serta pengujian integrasi seluruh fitur.

Pengujian menggunakan pendekatan **pengujian fungsional berdasarkan skenario (manual testing)**. Setiap skenario dijalankan dengan memberikan masukan tertentu, kemudian hasil aktual dibandingkan dengan hasil yang diharapkan.

### 1. Pengujian Itinerary dan Penyimpanan

| ID | Skenario Pengujian | Hasil yang Diharapkan |
|---|---|---|
| T01 | Membuat trip tanggal 12–13 Desember 2026 dan menambahkan kunjungan tanggal 12 Desember pukul 08.00–10.00. | Trip dan kunjungan berhasil ditampilkan. |
| T02 | Membuat trip dengan nama kosong atau tanggal akhir sebelum tanggal mulai. Mencoba kunjungan di luar rentang perjalanan atau dengan jam selesai sebelum jam mulai. | Sistem menolak input tidak valid dan trip aktif sebelumnya tetap terjaga. |
| T03 | Menguji jadwal yang bertabrakan dengan jadwal 08.00–10.00. Menambahkan jadwal 09.00–11.00 dan 10.00–11.00 pada tanggal yang sama. | Jadwal 09.00–11.00 ditolak karena bertabrakan, sedangkan jadwal 10.00–11.00 diterima. |
| T04 | Menghapus satu kunjungan, menyimpan itinerary, menutup aplikasi, kemudian membuka kembali trip menggunakan ID yang sama. | Trip berhasil dimuat kembali dan kunjungan yang telah dihapus tidak muncul. |
| T05 | Membuka ID perjalanan yang belum tersedia, mencoba ID `../lain`, dan membuka salinan file dengan format jam yang rusak. | Sistem menampilkan pesan sesuai kesalahan, tidak membuka file di luar folder penyimpanan, dan sesi perjalanan sebelumnya tetap terjaga. |

### 2. Pengujian Budget Management

| ID | Skenario Pengujian | Hasil yang Diharapkan |
|---|---|---|
| T06 | Menggunakan trip demo dengan 2 orang, biaya transportasi Rp150.000, dan batas anggaran Rp750.000. | Estimasi tiket Rp110.000, total pengeluaran Rp260.000, dan sisa anggaran Rp490.000. |
| T07 | Mengulangi perhitungan T06 dengan batas anggaran Rp260.000, kemudian Rp250.000. | Pada batas Rp260.000, sisa anggaran Rp0. Pada batas Rp250.000, terjadi kekurangan anggaran Rp10.000. |
| T08 | Memasukkan nominal `abc`, nominal negatif `-1`, jumlah wisatawan `0`, serta nilai penjumlahan yang berpotensi menyebabkan overflow. | Sistem menangani kesalahan input atau overflow tanpa menampilkan hasil perhitungan yang keliru. |
| T09 | Menambahkan biaya tambahan Rp150.000, melakukan perhitungan, menghapus biaya tersebut, kemudian menghitung ulang. | Total pengeluaran berkurang sebesar Rp150.000 setelah biaya dihapus. |

### 3. Pengujian Rekomendasi dan Alternatif Destinasi

| ID | Skenario Pengujian | Hasil yang Diharapkan |
|---|---|---|
| T10 | Mencari rekomendasi kategori ALAM dengan batas harga tiket Rp40.000. | Taman Hutan Kota dengan harga Rp25.000 dan Kebun Raya Contoh dengan harga Rp40.000 ditampilkan secara berurutan. |
| T11 | Menggunakan trip demo, memilih Taman Hutan Kota sebagai kunjungan yang terganggu, kemudian mencari alternatif kategori ALAM dengan batas harga Rp40.000. | Kebun Raya Contoh ditampilkan sebagai alternatif dan itinerary tidak berubah secara otomatis. |
| T12 | Mengulangi pencarian alternatif pada T11 dengan batas harga tiket Rp20.000. | Sistem menampilkan tabel kosong disertai pesan bahwa alternatif tidak ditemukan. |

### 4. Pengujian Integrasi Sistem

| ID | Skenario Pengujian | Hasil yang Diharapkan |
|---|---|---|
| T13 | Menghapus kunjungan Galeri Kota dari trip demo, kemudian membuka menu Anggaran dan Alternatif. | Anggaran dapat dihitung kembali berdasarkan trip aktif dan Galeri Kota tidak lagi muncul sebagai pilihan kunjungan yang terganggu. |
| T14 | Melakukan clone repository ke folder baru, mengikuti petunjuk pada README, kemudian menguji ketiga tab utama aplikasi. | Project dapat dijalankan dari hasil clone baru dan proses demonstrasi dapat dilakukan kembali. |

### 5. Dokumentasi Hasil Pengujian

Hasil aktual dari setiap skenario dicatat setelah pengujian dilakukan. Pencatatan dilakukan untuk mengetahui apakah keluaran aplikasi telah sesuai dengan hasil yang diharapkan.

Informasi yang perlu dicatat meliputi:

- ID skenario pengujian dan tanggal pelaksanaan.
- Commit atau Pull Request yang diuji.
- Data masukan dan hasil aktual.
- Status pengujian, yaitu **Lulus** atau **Gagal**.
- Bukti pengujian berupa tangkapan layar atau catatan reproduksi.
- Issue dan hasil pengujian ulang apabila ditemukan kesalahan.

**Catatan:** Tabel di atas merupakan skenario dan kriteria hasil yang diharapkan. Status Lulus atau Gagal harus diisi berdasarkan hasil pengujian yang benar-benar dilakukan, bukan berdasarkan perkiraan.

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

Setiap diagram dilengkapi dengan visualisasi SVG dari PlantUML dan penjelasan mengenai fungsi serta alur prosesnya.

Dokumentasi skenario pengujian juga tersedia langsung pada bagian **Pengujian Aplikasi** di README ini, sehingga tidak memerlukan file `PENGUJIAN.md` terpisah.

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

**TRAVENA – Explore More, Worry Less.**
