# UML DIAGRAM – TRAVENA

## 1. Pendahuluan

Dokumen ini berisi kumpulan diagram UML dari aplikasi **TRAVENA (Smart Travel Planner and Budget Management)**. Diagram digunakan untuk menggambarkan kebutuhan sistem, struktur kelas, alur aktivitas, serta interaksi antarobjek dalam menjalankan fitur aplikasi.

Travena merupakan aplikasi desktop berbasis Java Swing yang membantu pengguna merencanakan perjalanan, mengatur jadwal kunjungan, menghitung estimasi anggaran, serta memperoleh rekomendasi dan alternatif destinasi wisata.

Dokumentasi ini dibagi menjadi dua bagian utama:

- **Object-Oriented Analysis (OOA):** menggambarkan kebutuhan sistem dan konsep objek berdasarkan permasalahan yang ada.
- **Object-Oriented Design (OOD):** menggambarkan rancangan kelas dan interaksi objek yang digunakan dalam implementasi sistem.

---

# 2. Object-Oriented Analysis (OOA)

## 2.1 Use Case Diagram

![Use Case Diagram Travena](https://www.plantuml.com/plantuml/svg/NP3BYW9134NtzHMXzox6nrxjZOCRyK5lPXFQM1EiJaagvJ28_purqWsDkmFtS6_8CXcgvIwuG1S3Yw3ilmtEhDGQHt7OMbIe6ave-8DI0IPet7-CuWD1TUXA1HmLxnHW5r24j8A7WvoenLICBOKO43wDIuJw--eurHyZvS3T3GNAHePrlkANlDlJaRrXo-9X9TwZzZUTwjd8g54PzdID7SaP4_VA_5rP1ICLDBxqni8zNGEJoUk-7gO3p0QO3x1mop9G7lW7)

**Penjelasan:**

Use Case Diagram menggambarkan hubungan antara aktor dengan fungsi-fungsi yang tersedia pada aplikasi Travena. Sistem memiliki satu aktor utama, yaitu **Wisatawan**.

Wisatawan dapat mengelola itinerary, menyimpan atau membuka perjalanan, menghitung anggaran, mencari rekomendasi destinasi, serta mencari alternatif destinasi ketika rencana perjalanan terganggu.

Diagram ini menjadi gambaran awal mengenai kebutuhan fungsional yang harus disediakan oleh aplikasi.

## 2.2 Conceptual Class Diagram

![Conceptual Class Diagram Travena](https://www.plantuml.com/plantuml/svg/PL5DRy8m3BtdL_WygMZd7IOGNAPT9Z69izUQO9ewLUA0sAzVMbWQRSVtuUVdP1qLWwR16MLr15ilBOsQqC7MOOomOxG11_WCU2514tkM4IUcdVIDQk2lfFJMUjdpDy5pPN4ifBUHm0Sz-Kg89-pybSN24LqaCsV1WICgNb4U-8F26HrA8TwJd9FOWdSKbGKZF_16hCtvoxnOSgbc0XqfaEI9iWoQvhLQ1IymJ9OsWpuFLifJqomLPj_0Zdis2pbbbLQpHUnTv3ffilsMpQwEC-iuSZI5zNbPTS0zgysLzM_rSbDTgM9Ngt-TRXZouvirIPV__WS0)

**Penjelasan:**

Conceptual Class Diagram menggambarkan objek-objek utama dalam sistem Travena beserta hubungan antarobjeknya. Diagram ini berfokus pada konsep bisnis dan informasi yang dikelola oleh aplikasi, bukan pada detail teknis pemrograman.

Terdapat tujuh kelas konseptual, yaitu:

1. **Wisatawan:** pengguna yang merencanakan dan mengelola perjalanan.
2. **Perjalanan:** menyimpan informasi rencana perjalanan.
3. **Kunjungan:** menyimpan jadwal kunjungan ke destinasi.
4. **Destinasi:** menyimpan informasi tempat wisata.
5. **Anggaran:** menggambarkan pengelolaan batas dan total biaya perjalanan.
6. **Pengeluaran:** mencatat biaya yang dikeluarkan selama perjalanan.
7. **Preferensi:** menjadi dasar penyaringan dan rekomendasi destinasi.

Hubungan antarkelas menunjukkan bahwa wisatawan dapat merencanakan perjalanan dan memiliki preferensi. Setiap perjalanan memiliki beberapa kunjungan dan berkaitan dengan anggaran. Kunjungan mengarah pada destinasi tertentu, sedangkan anggaran mencatat pengeluaran.

---

# 3. Object-Oriented Design (OOD)

## 3.1 Design Class Diagram

![Design Class Diagram Travena](https://www.plantuml.com/plantuml/svg/bLPDRzim3BtxLmWv9Sq7kdiGT6ite4215KstEsCpZb1PyYGvIxVclu-Ix5ZAHujTMeka-CYdHo8tneAsJIKoowr0TeU6bvBT2Z26tN4eDLJiMSCM9MJcXSiQd2Lt_i_MQhvgBDxdIYxv7sJNKOZW4krhZKnfkr6HmsoWKB-vBDaQXC6iXlm5IcI3IXKe1knl5j8JBA_TYKsN14Jnl8WE4YfqnmULWxW3YyotaffG-YiFtDZvJswuNR2j-sV8EWvVmn6Bt1dRT_3U4F295SibMAuaA_hl5AkWFmVBCw-E2_8cNz018ixxOQFjKMFPGjyIOAdqAylR3sSKYc8ipr_GtXSwmdhKk4QDCiS0TVbs1Rld906iZDMGspRJrrsDqc1IiO0L2aUg_o1EWzrPhB8WA1KPNVgef6zyXqMIpUD3fHePmD-x_KDoUtgvrZp7S7VAfMM_6f0axTVtStrfYXBjigag84RwR89NlAsaPRPDSJ2iG83i4CTgYpha8eoLKW91EfXzhtA3UaibHZg_9msW9k1bS7dySQwH7iRDm90N4w-2IL3KnAbevCV31K9HUAaEYV5w4lJTUpLML5GSm6M1koxWc86a0X1v8wY8OKS38GV2pIYbp8KxBLUkPAyTqw9Pjpi4QjEEMVjYyQ0zOQwgYdhoWv2Ke3lNa5GAGfKJUk1Enst6Q8WMdWzXKRlp5ar_BLHJSAERscBnOPxapJJMYWYa8V7FHhf2lGOgqf7uT726cWqrx9iViQtoapnU4-VqYYFslNRfGSpTnPY3i25EiqqVmMweR2B2XXdzp_nH5mq_MgvBDEQmUlospHjDb5Z_-k5p64kf5jJqiAdTgYjwU2LlDo1BfnDZaRJSkVOd4dy4wVP4hBd4b6eXkFQPhstmQS2kfbCsk9xDhWPXFMTXIK-dYtYNPjrQcBzHVBnbKa-qGR8ZxkTlizcvHybEXdKsMmI6qWbwnzn1ddhIcJe_5oukxlLoLB_ni_Yr7Lc-ilHHlFsuktCnKQvBxeYlw8szEsdwn1ldFYC57tEsuOlHSSORSjDFdNy0)

**Penjelasan:**

Design Class Diagram merupakan pengembangan dari Conceptual Class Diagram ke bentuk rancangan teknis yang sesuai dengan implementasi program Java.

Kelas-kelas utama dalam rancangan ini dikelompokkan berdasarkan paket:

**1. Model**

- `Trip`: menyimpan identitas, nama, tanggal perjalanan, dan daftar kunjungan.
- `Visit`: menyimpan destinasi, tanggal, waktu mulai, dan waktu selesai.
- `Destination`: menyimpan informasi destinasi, kategori, wilayah, dan harga tiket.
- `Preference`: menyimpan kategori pilihan dan batas harga tiket.
- `Expense`: abstract class untuk jenis pengeluaran.
- `FixedExpense`: menangani biaya dengan nominal tetap.
- `UnitExpense`: menghitung biaya berdasarkan harga satuan dan jumlah.
- `BudgetSummary`: menyimpan batas anggaran, total biaya, dan sisa anggaran.

**2. Service**

- `ItineraryService`: menangani pembuatan perjalanan, penambahan, dan penghapusan kunjungan.
- `BudgetService`: menghitung biaya tiket dan total anggaran.
- `RecommendationService`: menangani rekomendasi dan pencarian alternatif destinasi.

**3. Repository**

- `TripRepository`: interface untuk proses penyimpanan dan pencarian perjalanan.
- `LocalTripRepository`: implementasi penyimpanan itinerary menggunakan file lokal.

**4. UI**

- `TripSession`: mengelola data perjalanan aktif dan perubahan sesi.
- `ItineraryPanel`: menangani tampilan dan pengelolaan itinerary.
- `BudgetPanel`: menangani tampilan dan perhitungan anggaran.
- `RecommendationPanel`: menangani rekomendasi serta alternatif destinasi.

Rancangan ini menerapkan encapsulation melalui atribut privat, inheritance melalui `FixedExpense` dan `UnitExpense`, polymorphism melalui method `totalIdr()`, serta abstraction melalui `Expense` dan `TripRepository`.

## 3.2 Activity Diagram – Validasi dan Penambahan Kunjungan

![Activity Diagram Validasi Kunjungan](https://www.plantuml.com/plantuml/svg/XP6zQWCn48HxFSMMvy8lu0F7HIf3810t1ZTpQEtRwCT2FvYyVLOsXBWvLxjej3FVIhjIaMiBtjmRi_b0QSuXakLI9QB8-E-m8buky6Ir_qOOZPnfU8T7eCongrIpfAwVebwWq3o42a_iMz3gkK3ULbHdZZGSiJBKBVQmDxMTr2DVtIacMD2CBFJJFGi2deTeSq18uZkKnXSjJgqzPiInov-S9uYJFsHKj0SpqNgzfOMbY7rX6WvYuUvPNnAIYebpctg2Pkak_Mc8evMpUHvOPbj4Uq7sI2lrcinEU_stNm)

**Penjelasan:**

Activity Diagram ini menggambarkan proses penambahan jadwal kunjungan pada suatu perjalanan. Proses dimulai ketika wisatawan memasukkan destinasi, tanggal, waktu mulai, dan waktu selesai.

Sistem memeriksa apakah tanggal kunjungan masih berada dalam rentang perjalanan dan waktu mulai lebih awal daripada waktu selesai. Selanjutnya, sistem memeriksa apakah terdapat jadwal lain yang bertabrakan pada hari yang sama.

Jika data tidak memenuhi ketentuan, sistem menampilkan pesan kesalahan. Jika seluruh validasi berhasil, kunjungan ditambahkan ke dalam data perjalanan dan perubahan diteruskan ke `TripSession`.

## 3.3 Activity Diagram – Pencarian Alternatif Destinasi

![Activity Diagram Alternatif Destinasi](https://www.plantuml.com/plantuml/svg/LP0nRWCn30HxlOBb-Gld8dQJneqBDoata4wY9LC7YKAGtuTA01jfY0Kvt2Luwegcur7Sht3hbGidoaFkGoA4lY6HD3JJCOwZMyyw6cLeYBKnUKC-eUYKO0mfvw16lNEnfScXr4W-T6L1PnjTGXbesHQVtR-KFZpIpBh3Vw4S7M-qd3tCHJnxA66Q2fItjmDf2aBB1mwErXiUEvVf-KAcqsZ3hWcb1rfkPf7_mtleLfDTK2ZNNYKQR5cRVQFkxcJQNlC3)

**Penjelasan:**

Activity Diagram ini menggambarkan proses pencarian alternatif destinasi ketika wisatawan ingin mengganti suatu kunjungan.

Wisatawan memilih kunjungan yang terganggu, kemudian menentukan kategori destinasi dan batas harga tiket. Sistem mengambil katalog dan data perjalanan aktif, lalu mengecualikan destinasi yang sudah dijadwalkan.

Selanjutnya, sistem menyaring destinasi berdasarkan kategori dan batas harga tiket serta mengurutkan hasil berdasarkan harga tiket dan nama destinasi.

Jika ditemukan destinasi yang sesuai, sistem menampilkan daftar alternatif. Jika tidak ditemukan, sistem menampilkan informasi bahwa tidak ada destinasi yang sesuai.

---

# 4. Sequence Diagram

Sequence Diagram digunakan untuk menggambarkan urutan komunikasi antara aktor, antarmuka, service, dan objek lain ketika suatu fitur dijalankan.

## 4.1 Sequence Diagram – Tambah dan Simpan Kunjungan

![Sequence Diagram Tambah dan Simpan Kunjungan](https://www.plantuml.com/plantuml/svg/ZLB1JiCm3BttAtna4XFt7j10ur0DYOaEE9lMAgPf6XAti1l_m1_o9JZjMZG14XVNYP-VttEw2e9UkiOamc88Sdhfo1O4QyRAOmEVxn-mm-OHdw142patJZ-RpZvtjaARO26jXmSEAFYgPwTqNB22139XInxzVekM3620k-ntG4w-Pvsga4DwXDjvTZc5mAqT8KDw1Bbk2pGHTqkk3QoYzX4QJyci3fRdAW5Io0Ah7K6ePoDwhzL9I0fOblUiH2UYfAVGntoHe15OnyOU3PV9Z5zEp542F65W0uvyftjJRfZ8HmifU7862ngu5ybSc5csKoi42fp0JmSRm_NXDIRww5Kh0VkPUBYQMI_9ZyhE8BkvUYl8ILpZqAwOxo5fV7B7feu21AKB4CPHP0AD2n0kiVvp3PanLA6vy5NNa9N_3dCKDDOQpR0uicMoqg0_w1S0)

**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan menambahkan dan menyimpan jadwal kunjungan.

Wisatawan memasukkan data melalui `ItineraryPanel`. Data kemudian diteruskan kepada `ItineraryService` melalui method `addVisit()` untuk diperiksa.

Jika data valid, service mengembalikan objek `Trip` hasil perubahan. `ItineraryPanel` kemudian memperbarui data perjalanan melalui `TripSession.replace()`.

Ketika wisatawan menekan tombol Simpan, `ItineraryPanel` memanggil `LocalTripRepository.save()` untuk menyimpan itinerary ke file lokal. Jika terjadi kesalahan validasi atau penyimpanan, sistem menampilkan pesan kepada wisatawan.

## 4.2 Sequence Diagram – Hitung Anggaran

![Sequence Diagram Hitung Anggaran](https://www.plantuml.com/plantuml/svg/RPB1JiCm38RlUGeVDsbxWHtGG20nWSIa3N4sgIbUapGa3h0Rxy0RyYIuNLSqZPlxs_xyvrUNMJ19ySu8YoFOq5kXO0ck6Uk47dw-lk6MfOGQBaDTOy9Wq4gRu8ap2dxeTrG4MuuO1AvALPEiCP03pF2uEkbk4ySDvSnjwBf3-GzWG-cTrKO_r9SdGpUVaK8cCtg0-ONUWWNSEMu6mqO5bO_t5c1BIXHaCZL7RNvSwum1Di8luzR1m08e2tiKsh9jIF94T7G6EyqCNnyqZhh37OP7t3rdWMV6FOAmRfr1BJfRd58dZZtB33BvWciADRdIXJmrhcsZRWXZ7Dyx4XGsQ0gJLj2jggGF6zNvoRdGUWxe3fOCXUhSyf1xyHxJllUhdRzyDIBqaLsZTNzFBMjp1fKA-XD9oMQfO8tb5m00)

**Penjelasan:**

Sequence Diagram ini menggambarkan proses perhitungan anggaran berdasarkan implementasi `BudgetPanel` dan `BudgetService`.

Proses dimulai ketika wisatawan menekan tombol Hitung. `BudgetPanel` mengambil perjalanan aktif melalui `TripSession.current()`.

Selanjutnya, `BudgetPanel` memanggil method `estimateTickets()` pada `BudgetService` untuk menghitung biaya tiket berdasarkan harga tiket destinasi dan jumlah wisatawan.

Hasil biaya tiket kemudian digabungkan dengan pengeluaran tambahan yang telah dimasukkan. Seluruh biaya diteruskan ke method `calculate()` untuk memperoleh total pengeluaran, sisa anggaran, dan status anggaran.

Di dalam proses perhitungan, `BudgetService` memanggil method `totalIdr()` pada setiap objek `Expense`. Setelah perhitungan selesai, sistem menghasilkan objek `BudgetSummary` yang kemudian ditampilkan kepada wisatawan melalui `BudgetPanel`.

## 4.3 Sequence Diagram – Cari Alternatif Destinasi

![Sequence Diagram Cari Alternatif Destinasi](https://www.plantuml.com/plantuml/svg/VP9DQW9148NtSufQAamk844C6G9Y5X8ZMLTcoh6S_ajtjMvpXzmm9qcDEj60PD7GDEzzhtZLioGO9LjJ28iXMD579bSJL8njH0lVdr_mY97XmGX5Xy8Rg2W9EqnSO2q-mXid53oWAuB2kEQ0Jk25QcyjkKOztYtHaG5Ci9x_erfHtBEcg-vyBNxXS3TLCqnWoOQtq6MtowxLzqPFYBIXI4vdKeqg1z84S1XyJsdKASlujWI97CeBfBmYZ8l1_8Upo3PaqsdOl89cg00KliFcWEQswudxUD1SQhtMs0_xhaCas69iyRPf7RFqGKS963GP7DehyL35CoUvFw-ZxsyAemO32dG-UTUEZsMe-5BY15xH1ZOdV6BTYM26G4aVJgvYfklGB_43)

**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan mencari alternatif destinasi.

Wisatawan memilih kunjungan yang terganggu serta menentukan kategori dan batas harga tiket melalui `RecommendationPanel`. Panel kemudian memanggil method `alternatives()` pada `RecommendationService` dengan membawa katalog, perjalanan aktif, kunjungan yang terganggu, dan preferensi wisatawan.

`RecommendationService` mengumpulkan ID destinasi yang sudah digunakan dalam itinerary. Selanjutnya, sistem menyaring katalog berdasarkan kategori, batas harga tiket, dan destinasi yang belum digunakan.

Hasil penyaringan diurutkan berdasarkan harga tiket dan nama destinasi. Daftar hasil kemudian dikembalikan kepada `RecommendationPanel` untuk ditampilkan kepada wisatawan. Jika daftar kosong, sistem menampilkan pesan bahwa tidak ada destinasi yang sesuai.

---

# 5. Keterkaitan Antar Diagram

Seluruh diagram dibuat agar saling berhubungan dan menggambarkan sistem Travena secara konsisten.

| Diagram | Tujuan |
|---|---|
| Use Case Diagram | Menggambarkan fungsi yang dapat digunakan wisatawan. |
| Conceptual Class Diagram | Menggambarkan objek utama dan hubungan konsep dalam sistem. |
| Design Class Diagram | Menggambarkan rancangan kelas sesuai implementasi Java. |
| Activity Diagram Validasi | Menggambarkan alur penambahan dan validasi kunjungan. |
| Activity Diagram Alternatif | Menggambarkan alur pencarian destinasi pengganti. |
| Sequence Diagram Kunjungan | Menggambarkan komunikasi objek saat menambah dan menyimpan kunjungan. |
| Sequence Diagram Anggaran | Menggambarkan komunikasi objek saat menghitung biaya perjalanan. |
| Sequence Diagram Alternatif | Menggambarkan komunikasi objek saat mencari alternatif destinasi. |

Use Case Diagram menjadi dasar dalam menentukan fungsi aplikasi. Conceptual Class Diagram menggambarkan objek bisnis yang dibutuhkan, kemudian dikembangkan menjadi Design Class Diagram yang lebih teknis.

Activity Diagram menjelaskan alur proses dari sisi aktivitas pengguna dan sistem, sedangkan Sequence Diagram menjelaskan komunikasi antarobjek dalam menjalankan proses tersebut.

Dengan demikian, seluruh diagram menjadi satu kesatuan dokumentasi analisis dan perancangan aplikasi **TRAVENA – Smart Travel Planner and Budget Management**.
