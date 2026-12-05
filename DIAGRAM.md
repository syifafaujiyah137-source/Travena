# Diagram Travena – Smart Travel Planner and Budget Management

Dokumentasi ini berisi diagram analisis dan perancangan sistem Travena. Diagram digunakan untuk menjelaskan interaksi pengguna, struktur kelas, alur aktivitas, dan komunikasi antarobjek pada fitur utama aplikasi.

## 1. Use Case Diagram

![Use Case Diagram](https://www.plantuml.com/plantuml/svg/NP3BYW9134NtzHMXzox6nrxjZOCRyK5lPXFQM1EiJaagvJ28_purqWsDkmFtS6_8CXcgvIwuG1S3Yw3ilmtEhDGQHt7OMbIe6ave-8DI0IPet7-CuWD1TUXA1HmLxnHW5r24j8A7WvoenLICBOKO43wDIuJw--eurHyZvS3T3GNAHePrlkANlDlJaRrXo-9X9TwZzZUTwjd8g54PzdID7SaP4_VA_5rP1ICLDBxqni8zNGEJoUk-7gO3p0QO3x1mop9G7lW7)

Aktor utama pada sistem adalah **Wisatawan**. Wisatawan dapat mengelola itinerary, menyimpan atau membuka itinerary, menghitung anggaran, mencari rekomendasi destinasi, dan mencari alternatif destinasi.

## 2. Class Diagram

![Class Diagram](https://www.plantuml.com/plantuml/svg/VLDDJ-Gm3BttLrXpOa2jTky8eLr0Gbg95HzxDubdY4ZJahWZHdpyTknqMjeTnAL9RR_dvpxtD356xcfV68yfmMrqBRmKKC8DHnVMuAo-_769t_-vvFWTDdga0evsjuDbJXTlEufSrdESKM8Na5qJm7xUCsDZq9yX4rXvZ95RLnDaJVCG1JiscBBkI_qjTEicRi7iBXhqZUJPcKVYInk52UyJHpGCFUNvSqiXqOpEuprv7PCRHYym6LHvHXqNxfdi39dRODrq8RVv1diN7Ez3s-WCPMG9BZ0yTHZOyVOxfalv5XGnRcyeRWIkT4TW8iduwgRKww51j3QRCuG6Yb-TNHFFyUXDvuL2QdVfhgwbomYw9jFKjVYIZPY1uv0QLaDxUwQefcreiZ4o9CKL2b05NLFRY3mrB_CatD11taXnf5rgQEM4TVHx2LUjTaS_okfNPe-iXB_83s2TQDEOr6VYnSy579ObB7vKrU6YtzsYt-2oF9ckMZ7OTVmgzLFlvvc9iyL_EevVg-ehWSMUXrLrqbiqjqR30_VNtryhfg9FfK3-xWy)

Class diagram menggambarkan struktur kelas utama, atribut, operasi, serta hubungan antarkelas. Kelas yang digunakan meliputi `Trip`, `Visit`, `Destination`, `Expense`, `FixedExpense`, `UnitExpense`, `ItineraryService`, `BudgetService`, `RecommendationService`, `TripRepository`, dan `LocalTripRepository`.

## 3. Activity Diagram – Validasi Jadwal Kunjungan

![Activity Diagram Validasi Jadwal](https://www.plantuml.com/plantuml/svg/XP6zQWCn48HxFSMMvy8lu0F7HIf3810t1ZTpQEtRwCT2FvYyVLOsXBWvLxjej3FVIhjIaMiBtjmRi_b0QSuXakLI9QB8-E-m8buky6Ir_qOOZPnfU8T7eCongrIpfAwVebwWq3o42a_iMz3gkK3ULbHdZZGSiJBKBVQmDxMTr2DVtIacMD2CBFJJFGi2deTeSq18uZkKnXSjJgqzPiInov-S9uYJFsHKj0SpqNgzfOMbY7rX6WvYuUvPNnAIYebpctg2Pkak_Mc8evMpUHvOPbj4Uq7sI2lrcinEU_stNm)

Activity diagram ini menjelaskan proses penambahan kunjungan. Sistem memeriksa apakah tanggal kunjungan berada dalam rentang perjalanan dan apakah waktu mulai lebih awal daripada waktu selesai. Setelah itu, sistem memeriksa bentrok jadwal pada hari yang sama. Jika valid, perubahan disimpan ke sesi perjalanan; jika tidak, sistem menampilkan alasan kesalahan dan pengguna dapat memperbaiki input.

## 4. Activity Diagram – Mencari Alternatif Destinasi

![Activity Diagram Mencari Alternatif](https://www.plantuml.com/plantuml/svg/LP0nRWCn30HxlOBb-Gld8dQJneqBDoata4wY9LC7YKAGtuTA01jfY0Kvt2Luwegcur7Sht3hbGidoaFkGoA4lY6HD3JJCOwZMyyw6cLeYBKnUKC-eUYKO0mfvw16lNEnfScXr4W-T6L1PnjTGXbesHQVtR-KFZpIpBh3Vw4S7M-qd3tCHJnxA66Q2fItjmDf2aBB1mwErXiUEvVf-KAcqsZ3hWcb1rfkPf7_mtleLfDTK2ZNNYKQR5cRVQFkxcJQNlC3)

Activity diagram ini menjelaskan proses pencarian alternatif ketika kunjungan mengalami gangguan. Pengguna memilih kunjungan yang terganggu serta menentukan kategori dan batas harga tiket. Sistem menyaring katalog berdasarkan preferensi dan destinasi yang belum terjadwal. Jika kandidat tersedia, sistem menampilkan alternatif yang telah diurutkan. Jika tidak ada kandidat, sistem menampilkan pesan bahwa hasil pencarian kosong.

## 5. Sequence Diagram

Sequence diagram menunjukkan urutan komunikasi antara aktor dan objek sistem ketika suatu fitur dijalankan.

### 5.1 Sequence Diagram – Tambah dan Simpan Kunjungan

![Sequence Diagram Tambah dan Simpan Kunjungan](https://www.plantuml.com/plantuml/svg/ZPB1ReCm38RlUGghfrLQNu33LEsqhHTKK7VsYBLwX10bWOgtdqbfeLCtBOV48Pz__mxPXeW-TerHaQCXAB7vm2Dej51musJPTVQhivze5LQnzV3E0IEUPEyaaoiMACBgDR8bZtw072sP5M0uHxzX1VcUAqhW5D-YfMSd9o5mQoSgnNUeFRasiBWR4ZXlbRhQXStJsL1sQNBkB7qVWSb81gZrWKNZ8Oh-8_HZl5OAJOGtr2SqS433Me6CAGasYmgZgsVqNG8Mygc333mvWnKbzNLYxldS6Qwdtt2hCpUOGS1-gJCVBVqK4MCNxcW9SgsSBiQngSN42mOsa9CTKeeaaGbqwRraZVNVDv1J61-Fp0QF_wlvCuMiLbkPv7L-0m)

Diagram ini menggambarkan interaksi Wisatawan dengan `Itinerary Panel`, `Itinerary Service`, `Trip Session`, dan `Trip Repository`. Proses dimulai ketika Wisatawan memilih Tambah Kunjungan. Sistem melakukan validasi jadwal. Jika valid, data perjalanan diperbarui dan dapat disimpan melalui Trip Repository. Jika tidak valid, sistem menampilkan pesan kesalahan.

### 5.2 Sequence Diagram – Hitung Biaya

![Sequence Diagram Hitung Biaya](https://www.plantuml.com/plantuml/svg/RP7FQiCm38VlVWhHKmlj2-HGsi9W6piCah6pvcYfLjS9jhm_Rp_5SRCLwfEmF__yITv5mI3fx8omE89xbkGxE33-e44hVO1NZYZuXTuCYhBb0Rt0uf3QZWIUqPDR0CQfkcQQm0FK52FtFZEblfbKK_XaIuNBzJLtzpsGZnDGQcDcEzXi9uNgqiGJdrcWrQEfdNmwOiMY0fj282_BbIbRiFbBoVBxa_3x_vlPgmAAmcSKQjYUIE9I55x3XmuIZsDQnlwdPGLeMEaRSHQTJKxpbcwKNiFRYA-CSNq_m8kNT898mZY0zjsHInZqGq3N_DRsCfGAf1Tq3stGnaQax6UT-Sd7x5f6GxurjwoRCIYFi2R7aOyNTqNcoLTG2qgAiFTTbxrscgVnlm)

Diagram ini menggambarkan proses perhitungan anggaran melalui `Budget Panel`, `Trip Session`, `Budget Service`, dan `Expense`. Sistem mengambil data perjalanan, menghitung biaya tiket dan pengeluaran tambahan, kemudian menampilkan total biaya serta status anggaran kepada Wisatawan.

### 5.3 Sequence Diagram – Cari Alternatif

![Sequence Diagram Cari Alternatif](https://www.plantuml.com/plantuml/svg/ZP91IyGm48Nl-HN3dXJg7-X1Tb5Ks4jP2vw7T5g7fab9fjs_lzDkhEj5BQG4yjxxNeRias2KQN16M1p14qQ6WnEA7eLRWrP2X0zEA7X6RqPLi-KHlS3kH3OC0_b6fS53XPxS3Z1TTxzgtodER6bLvxqn6mOU7gyP9LJi-1DUqNVTf0UDhYfIIv5yOhEA5dNEA06_ki-Kxgp6kT0L89770cPEB0MCsM_ftcJVZuWNNZ9kCKPJuOY-OQqFDSL43QC1_RQ0xyhFsEfGRwQuEAOuoMh8bLM-NRU46eUHNQ-NUyF43axKXtLO2YUN26ebzt1eSAln1_qOKl3TVuWLfOsRNKesU_tfkxW0)

Diagram ini menggambarkan proses pencarian destinasi alternatif melalui `Recommendation Panel` dan `Recommendation Service`. Sistem menyaring katalog berdasarkan preferensi Wisatawan dan menampilkan daftar alternatif yang sesuai. Jika tidak ditemukan kandidat, sistem menampilkan pesan hasil kosong.

## 6. Kesimpulan

Ketujuh diagram di atas saling melengkapi dalam menjelaskan sistem Travena. Use Case Diagram menunjukkan fungsi yang dapat digunakan Wisatawan, Class Diagram menjelaskan struktur kelas, Activity Diagram menggambarkan alur proses dan validasi, sedangkan Sequence Diagram menjelaskan urutan komunikasi antaraktor dan objek pada fitur tambah dan simpan kunjungan, hitung biaya, serta cari alternatif destinasi.
