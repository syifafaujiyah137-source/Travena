# UML DIAGRAM – TRAVENA

## 1. Pendahuluan

Dokumen ini berisi kumpulan diagram UML dari aplikasi **TRAVENA (Smart Travel Planner and Budget Management)**. Diagram digunakan untuk menggambarkan kebutuhan sistem, struktur kelas, alur aktivitas, serta interaksi antarobjek dalam menjalankan fitur aplikasi.

Travena merupakan aplikasi desktop berbasis Java Swing yang membantu pengguna merencanakan perjalanan, mengelola jadwal kunjungan, menghitung anggaran, serta mencari rekomendasi dan alternatif destinasi wisata.

Dokumentasi ini terdiri dari dua bagian utama, yaitu:

- **Object-Oriented Analysis (OOA):** menggambarkan kebutuhan sistem dan konsep objek berdasarkan permasalahan yang ada.
- **Object-Oriented Design (OOD):** menggambarkan rancangan kelas dan interaksi antarobjek yang digunakan dalam implementasi sistem.

---

# 2. Object-Oriented Analysis (OOA)

## 2.1 Use Case Diagram

![Use Case Diagram Travena](./svg/use%20case.svg)

**Penjelasan:**

Use Case Diagram menggambarkan hubungan antara aktor dengan fungsi-fungsi yang tersedia pada aplikasi Travena. Sistem memiliki satu aktor utama, yaitu **Wisatawan**.

Wisatawan dapat mengelola itinerary dengan membuat trip, menambah dan menghapus kunjungan, serta menyimpan atau membuka itinerary. Selain itu, wisatawan dapat menghitung anggaran, mengatur batas anggaran, mengelola pengeluaran, melihat ringkasan anggaran, mencari rekomendasi destinasi, mencari alternatif destinasi, dan mengatur preferensi.

Diagram ini menunjukkan fitur-fitur utama yang dapat digunakan wisatawan dalam merencanakan perjalanan melalui Travena.

## 2.2 Conceptual Class Diagram

![Conceptual Class Diagram Travena](./svg/conceptual.svg)

**Penjelasan:**

Conceptual Class Diagram menggambarkan objek-objek utama dalam sistem Travena beserta hubungan antarobjeknya. Diagram ini berfokus pada konsep bisnis dan informasi yang dikelola oleh aplikasi.

Terdapat tujuh kelas konseptual, yaitu:

1. **Wisatawan:** pengguna yang merencanakan perjalanan.
2. **Perjalanan:** menggambarkan rencana perjalanan yang dibuat wisatawan.
3. **Kunjungan:** menyimpan informasi jadwal kunjungan ke destinasi.
4. **Destinasi:** menggambarkan tempat wisata yang dapat dikunjungi.
5. **Anggaran:** menggambarkan pengelolaan biaya perjalanan.
6. **Pengeluaran:** mencatat biaya yang dikeluarkan selama perjalanan.
7. **Preferensi:** menyimpan pilihan wisatawan sebagai dasar penyaringan destinasi.

Hubungan antarkelas menunjukkan bahwa satu wisatawan dapat merencanakan beberapa perjalanan. Setiap perjalanan memiliki beberapa kunjungan dan satu anggaran. Kunjungan berkaitan dengan destinasi, sedangkan anggaran mencakup beberapa pengeluaran. Preferensi wisatawan digunakan untuk menyaring destinasi yang sesuai.

---

# 3. Object-Oriented Design (OOD)

## 3.1 Design Class Diagram

![Design Class Diagram Travena](./svg/class%20diagram.svg)

**Penjelasan:**

Design Class Diagram merupakan pengembangan dari Conceptual Class Diagram menjadi rancangan yang lebih teknis. Diagram ini menggambarkan kelas, atribut, method, package, serta hubungan antarobjek yang digunakan dalam aplikasi Travena.

Kelas-kelas dikelompokkan ke dalam empat package:

**1. Package Model**

Berisi kelas yang merepresentasikan data dan objek utama sistem.

- `Trip`: menyimpan identitas, nama, tanggal mulai, tanggal selesai, dan daftar kunjungan.
- `Visit`: menyimpan destinasi, tanggal, waktu mulai, dan waktu selesai.
- `Destination`: menyimpan identitas, nama, wilayah, kategori, dan harga tiket.
- `Preference`: menyimpan kategori pilihan dan batas maksimal harga tiket.
- `Expense`: abstract class yang menjadi dasar pengelolaan pengeluaran.
- `FixedExpense`: menangani pengeluaran dengan nominal tetap.
- `UnitExpense`: menangani pengeluaran berdasarkan harga satuan dan jumlah.
- `BudgetSummary`: menyimpan batas anggaran, total biaya, dan saldo anggaran.
- `Category`: menentukan kategori destinasi, yaitu ALAM, BUDAYA, dan KULINER.

**2. Package Service**

Berisi kelas yang menangani proses dan aturan bisnis aplikasi.

- `ItineraryService`: menangani proses pengelolaan itinerary.
- `BudgetService`: menangani perhitungan anggaran.
- `RecommendationService`: menangani pencarian rekomendasi dan alternatif destinasi.

**3. Package Repository**

Berisi kelas yang menangani proses penyimpanan dan pencarian data perjalanan.

- `TripRepository`: interface yang menyediakan method `save()` dan `find()`.
- `LocalTripRepository`: implementasi penyimpanan perjalanan menggunakan direktori lokal.

**4. Package UI**

Berisi `TripSession` yang digunakan untuk mengelola data perjalanan aktif selama aplikasi berjalan.

Rancangan ini menerapkan konsep Object-Oriented Programming, yaitu encapsulation melalui pengelolaan atribut dan method, inheritance melalui `FixedExpense` dan `UnitExpense` yang mewarisi `Expense`, serta polymorphism melalui implementasi method `totalIdr()` pada masing-masing jenis pengeluaran. Abstraction diterapkan melalui abstract class `Expense` dan interface `TripRepository`.

## 3.2 Activity Diagram – Pengelolaan Itinerary

![Activity Diagram Pengelolaan Itinerary](./svg/activity%20diagram%20pengelolaan.svg)

**Penjelasan:**

Activity Diagram ini menggambarkan alur pengelolaan itinerary yang dilakukan oleh wisatawan.

Proses dimulai ketika wisatawan membuka menu itinerary. Sistem menampilkan formulir perjalanan, kemudian wisatawan memasukkan nama dan tanggal perjalanan. Sistem melakukan validasi terhadap data tersebut. Jika data tidak valid, sistem menampilkan pesan kesalahan. Jika valid, sistem membuat trip.

Selanjutnya, wisatawan memasukkan destinasi dan jadwal kunjungan. Sistem melakukan beberapa pemeriksaan, yaitu memastikan tanggal kunjungan sesuai dengan rentang perjalanan, waktu mulai lebih awal daripada waktu selesai, serta tidak terdapat jadwal yang bertabrakan.

Apabila seluruh pemeriksaan berhasil, sistem menambahkan kunjungan dan memperbarui trip aktif. Wisatawan kemudian dapat memilih untuk menyimpan itinerary. Jika penyimpanan dilakukan, sistem menyimpan data ke penyimpanan lokal dan menampilkan status berhasil. Jika tidak, sistem tetap menampilkan itinerary yang sedang dikelola.

## 3.3 Activity Diagram – Pencarian Alternatif Destinasi

![Activity Diagram Pencarian Alternatif Destinasi](./svg/activity%20diagram%20pencarian.svg)

**Penjelasan:**

Activity Diagram ini menggambarkan proses pencarian alternatif destinasi ketika wisatawan ingin mengganti suatu kunjungan.

Proses dimulai ketika wisatawan membuka menu rekomendasi dan memilih kunjungan yang terganggu. Selanjutnya, wisatawan menentukan kategori destinasi dan memasukkan batas harga tiket.

Sistem melakukan validasi terhadap preferensi yang dimasukkan. Jika preferensi tidak valid, sistem menampilkan pesan kesalahan. Jika valid, sistem mengambil katalog destinasi dan daftar destinasi yang sudah terdapat dalam trip.

Sistem kemudian menyaring destinasi berdasarkan kategori dan batas harga, mengeluarkan destinasi yang sudah terjadwal, serta mengurutkan hasil pencarian.

Jika ditemukan alternatif yang sesuai, sistem menampilkan daftar alternatif kepada wisatawan. Jika tidak ditemukan, sistem menampilkan pesan bahwa hasil pencarian tidak tersedia.

---

# 4. Sequence Diagram

Sequence Diagram digunakan untuk menggambarkan urutan komunikasi antara aktor, antarmuka, service, dan objek lain ketika suatu fitur dijalankan.

## 4.1 Sequence Diagram – Menambah dan Menyimpan Kunjungan

![Sequence Diagram Menambah dan Menyimpan Kunjungan](./svg/sequence%20menambah.svg)

**Penjelasan:**

Sequence Diagram ini menggambarkan interaksi ketika wisatawan menambahkan dan menyimpan jadwal kunjungan.

Proses dimulai ketika wisatawan mengisi data kunjungan melalui `ItineraryPanel`. Panel kemudian mengirimkan data ke `ItineraryService` melalui method `addVisit(trip, visit)`.

Jika jadwal valid, service mengembalikan trip hasil perubahan. Selanjutnya, `ItineraryPanel` memperbarui data perjalanan melalui `TripSession.replace(trip)`.

Ketika wisatawan menekan tombol Simpan, panel memanggil method `save(trip)` pada `TripRepository`. Jika penyimpanan berhasil, sistem menampilkan pesan berhasil. Jika terjadi kesalahan penyimpanan, sistem menerima `IOException` dan menampilkan pesan kegagalan.

Apabila jadwal tidak valid, sistem menghasilkan `IllegalArgumentException` dan menampilkan pesan kesalahan kepada wisatawan.

## 4.2 Sequence Diagram – Menghitung Anggaran

![Sequence Diagram Menghitung Anggaran](./svg/sequence%20menghitung.svg)

**Penjelasan:**

Sequence Diagram ini menggambarkan proses perhitungan anggaran perjalanan melalui interaksi antara wisatawan, `BudgetPanel`, `TripSession`, `BudgetService`, `Expense`, dan `BudgetSummary`.

Proses dimulai ketika wisatawan memasukkan batas anggaran dan jumlah wisatawan. Wisatawan juga dapat memasukkan biaya tambahan sebelum menekan tombol Hitung.

`BudgetPanel` mengambil data perjalanan aktif melalui method `current()` pada `TripSession`. Selanjutnya, panel memanggil method `estimateTickets(trip, travelers)` pada `BudgetService` untuk menghitung estimasi biaya tiket berdasarkan jumlah wisatawan.

Setelah biaya tiket diperoleh, sistem memanggil method `calculate(limit, expenses)` untuk menghitung keseluruhan pengeluaran. Dalam proses tersebut, setiap objek `Expense` dihitung menggunakan method `totalIdr()`.

Hasil perhitungan kemudian digunakan untuk membuat objek `BudgetSummary` yang berisi total biaya dan sisa anggaran. Ringkasan tersebut dikembalikan kepada `BudgetPanel` untuk ditampilkan kepada wisatawan.

## 4.3 Sequence Diagram – Mencari Alternatif Destinasi

![Sequence Diagram Mencari Alternatif Destinasi](./svg/sequence%20mencari.svg)

**Penjelasan:**

Sequence Diagram ini menggambarkan interaksi ketika wisatawan mencari alternatif destinasi untuk mengganti kunjungan yang terganggu.

Proses dimulai ketika wisatawan memilih kunjungan yang terganggu dan memasukkan kategori serta batas harga tiket melalui `RecommendationPanel`.

Panel mengambil perjalanan aktif melalui method `current()` pada `TripSession`, kemudian mengambil katalog destinasi yang tersedia.

Selanjutnya, panel memanggil method `alternatives(catalog, trip, disrupted, preference)` pada `RecommendationService`.

Service melakukan penyaringan berdasarkan kategori dan batas harga, mengeluarkan destinasi yang sudah terdapat dalam jadwal perjalanan, kemudian mengurutkan hasil pencarian.

Jika alternatif ditemukan, daftar destinasi dikembalikan kepada `RecommendationPanel` untuk ditampilkan. Jika tidak ditemukan, sistem mengembalikan daftar kosong dan menampilkan pesan bahwa alternatif tidak tersedia.

---

# 5. Keterkaitan Antar Diagram

Seluruh diagram di atas saling berhubungan dalam menggambarkan analisis dan perancangan aplikasi Travena.

| Diagram | Tujuan |
|---|---|
| Use Case Diagram | Menggambarkan fungsi yang dapat digunakan wisatawan. |
| Conceptual Class Diagram | Menggambarkan objek utama dan hubungan konseptual sistem. |
| Design Class Diagram | Menggambarkan rancangan kelas yang digunakan dalam implementasi. |
| Activity Diagram Pengelolaan | Menggambarkan alur pembuatan trip dan pengelolaan itinerary. |
| Activity Diagram Pencarian | Menggambarkan alur pencarian alternatif destinasi. |
| Sequence Diagram Menambah | Menggambarkan komunikasi objek saat menambah dan menyimpan kunjungan. |
| Sequence Diagram Anggaran | Menggambarkan komunikasi objek saat menghitung anggaran. |
| Sequence Diagram Mencari | Menggambarkan komunikasi objek saat mencari alternatif destinasi. |

Use Case Diagram menjadi dasar untuk menentukan fungsi aplikasi. Conceptual Class Diagram menggambarkan objek bisnis yang dibutuhkan, kemudian dikembangkan menjadi Design Class Diagram yang lebih teknis.

Activity Diagram menjelaskan alur aktivitas pengguna dan sistem, sedangkan Sequence Diagram menjelaskan urutan komunikasi antarobjek dalam menjalankan fitur aplikasi.

Dengan demikian, seluruh diagram menjadi satu kesatuan dokumentasi analisis dan perancangan **TRAVENA – Smart Travel Planner and Budget Management**.
