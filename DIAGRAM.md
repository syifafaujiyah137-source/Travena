# Diagram Travena – Smart Travel Planner and Budget Management

Dokumentasi ini berisi diagram analisis dan perancangan sistem Travena. Diagram digunakan untuk menjelaskan interaksi pengguna, struktur kelas, alur aktivitas, dan komunikasi antarobjek pada fitur utama aplikasi.

## 1. Use Case Diagram

![Use Case Diagram](images/use-case.svg)

Aktor utama pada sistem adalah **Wisatawan**. Wisatawan dapat mengelola itinerary, menyimpan atau membuka itinerary, menghitung anggaran, mencari rekomendasi destinasi, dan mencari alternatif destinasi.

## 2. Class Diagram

![Class Diagram](images/class-diagram.svg)

Class diagram menggambarkan struktur kelas utama, atribut, operasi, serta hubungan antarkelas. Kelas yang digunakan meliputi `Trip`, `Visit`, `Destination`, `Expense`, `FixedExpense`, `UnitExpense`, `ItineraryService`, `BudgetService`, `RecommendationService`, `TripRepository`, dan `LocalTripRepository`.

## 3. Activity Diagram – Validasi Jadwal Kunjungan

![Activity Diagram Validasi Jadwal](images/activity-validasi-jadwal.svg)

Activity diagram ini menjelaskan proses penambahan kunjungan. Sistem memeriksa apakah tanggal kunjungan berada dalam rentang perjalanan dan apakah waktu mulai lebih awal daripada waktu selesai. Setelah itu, sistem memeriksa bentrok jadwal pada hari yang sama. Jika valid, perubahan disimpan ke sesi perjalanan; jika tidak, sistem menampilkan alasan kesalahan dan pengguna dapat memperbaiki input.

## 4. Activity Diagram – Mencari Alternatif Destinasi

![Activity Diagram Mencari Alternatif](images/activity-alternatif-destinasi.svg)

Activity diagram ini menjelaskan proses pencarian alternatif ketika kunjungan mengalami gangguan. Pengguna memilih kunjungan yang terganggu serta menentukan kategori dan batas harga tiket. Sistem menyaring katalog berdasarkan preferensi dan destinasi yang belum terjadwal. Jika kandidat tersedia, sistem menampilkan alternatif yang telah diurutkan. Jika tidak ada kandidat, sistem menampilkan pesan bahwa hasil pencarian kosong.

## 5. Sequence Diagram

Sequence diagram menunjukkan urutan komunikasi antara aktor dan objek sistem ketika suatu fitur dijalankan.

### 5.1 Sequence Diagram – Tambah dan Simpan Kunjungan

![Sequence Diagram Tambah dan Simpan Kunjungan](images/sequence-tambah-simpan-kunjungan.svg)

Diagram ini menggambarkan interaksi Wisatawan dengan `Itinerary Panel`, `Itinerary Service`, `Trip Session`, dan `Trip Repository`.

Alurnya dimulai ketika Wisatawan memilih **Tambah Kunjungan**. `Itinerary Panel` meneruskan permintaan melalui operasi `addVisit(trip, visit)` kepada `Itinerary Service`. Jika jadwal valid, layanan mengembalikan trip yang telah diperbarui dan panel mengganti data pada `Trip Session` melalui `replace(trip)`. Ketika Wisatawan menekan tombol **Simpan**, panel memanggil `save(trip)` pada `Trip Repository`. Hasil penyimpanan kemudian ditampilkan kepada Wisatawan. Jika jadwal tidak valid, sistem mengembalikan pesan kesalahan dan menampilkannya kepada Wisatawan.

**Kode PlantUML:**

```plantuml
@startuml
title Tambah dan Simpan Kunjungan
actor Wisatawan
participant "Itinerary Panel" as Panel
participant "Itinerary Service" as Service
participant "Trip Session" as Session
participant "Trip Repository" as Repository

Wisatawan -> Panel: Tambah Kunjungan
Panel -> Service: addVisit(trip, visit)

alt Jadwal Valid
    Service --> Panel: Trip Baru
    Panel -> Session: replace(trip)
    Wisatawan -> Panel: Klik Simpan
    Panel -> Repository: save(trip)
    Repository --> Panel: Status Simpan
    Panel --> Wisatawan: Tampilkan Hasil Penyimpanan
else Jadwal Tidak Valid
    Service --> Panel: Pesan Kesalahan
    Panel --> Wisatawan: Tampilkan Pesan Kesalahan
end
@enduml
```

### 5.2 Sequence Diagram – Hitung Biaya

![Sequence Diagram Hitung Biaya](images/sequence-hitung-biaya.svg)

Diagram ini menggambarkan proses perhitungan anggaran melalui `Budget Panel`, `Trip Session`, `Budget Service`, dan objek pengeluaran (`Expense`).

Proses dimulai ketika Wisatawan meminta **Hitung Biaya**. `Budget Panel` mengambil perjalanan aktif dari `Trip Session`, kemudian meminta `Budget Service` memperkirakan biaya tiket melalui `estimateTickets(trip, jumlah)`. Setelah biaya tiket diterima, panel meminta perhitungan total melalui `calculate(limit, biaya)`. Di dalam proses tersebut, sistem menjumlahkan setiap pengeluaran dengan memanggil `totalIdr()`. Hasil perhitungan berupa total biaya dan selisih anggaran dikembalikan ke panel, lalu status anggaran ditampilkan kepada Wisatawan.

**Kode PlantUML:**

```plantuml
@startuml
title Hitung Biaya
actor Wisatawan
participant "Budget Panel" as Panel
participant "Trip Session" as Session
participant "Budget Service" as Service
participant "Expense" as Expense

Wisatawan -> Panel: Hitung Limit dan Biaya
Panel -> Session: current()
Session --> Panel: Trip Aktif
Panel -> Service: estimateTickets(trip, jumlah)
Service --> Panel: Biaya Tiket
Panel -> Service: calculate(limit, biaya)

loop Untuk setiap pengeluaran
    Service -> Expense: totalIdr()
    Expense --> Service: Jumlah Biaya
end

Service --> Panel: Total dan Selisih
Panel --> Wisatawan: Status Anggaran
@enduml
```

### 5.3 Sequence Diagram – Cari Alternatif

![Sequence Diagram Cari Alternatif](images/sequence-cari-alternatif.svg)

Diagram ini menggambarkan proses pencarian alternatif destinasi melalui `Recommendation Panel` dan `Recommendation Service`.

Proses dimulai ketika Wisatawan memilih **Cari Alternatif** dan memasukkan informasi gangguan serta preferensi. `Recommendation Panel` mengirimkan data katalog, perjalanan, kunjungan, dan preferensi melalui operasi `alternatives(catalog, trip, visit, preference)`. `Recommendation Service` kemudian melakukan penyaringan preferensi.

Pada kondisi **Kandidat Tersedia**, layanan mengembalikan daftar alternatif yang telah diurutkan dan panel menampilkan hasil rekomendasi kepada Wisatawan. Pada kondisi **Tidak Ada Kandidat**, layanan mengembalikan daftar kosong dan panel menampilkan pesan bahwa hasil pencarian kosong.

**Kode PlantUML:**

```plantuml
@startuml
title Cari Alternatif
actor Wisatawan
participant "Recommendation Panel" as Panel
participant "Recommendation Service" as Service

Wisatawan -> Panel: Pilih Gangguan dan Preferensi
Panel -> Service: alternatives(catalog, trip, visit, preference)
Service -> Service: Filter Preferensi

alt Kandidat Tersedia
    Service --> Panel: Daftar Alternatif Terurut
    Panel --> Wisatawan: Tampilkan Hasil Rekomendasi
else Tidak Ada Kandidat
    Service --> Panel: Daftar Kosong
    Panel --> Wisatawan: Tampilkan Pesan Hasil Kosong
end
@enduml
```

## 6. Kesimpulan

Ketujuh diagram di atas saling melengkapi dalam menjelaskan sistem Travena. Use Case Diagram menunjukkan fungsi yang dapat digunakan Wisatawan, Class Diagram menjelaskan struktur kelas, Activity Diagram menggambarkan alur proses dan validasi, sedangkan Sequence Diagram menjelaskan urutan komunikasi antaraktor dan objek pada fitur tambah dan simpan kunjungan, hitung biaya, serta cari alternatif destinasi.

> Catatan: gambar sequence diagram disimpan secara lokal di `docs/images/`, sehingga tetap dapat ditampilkan ketika repository dibuka tanpa bergantung pada layanan gambar eksternal. Gambar Use Case, Class, dan Activity Diagram pada dokumen ini masih menggunakan tautan PlantUML dan memerlukan koneksi internet.
