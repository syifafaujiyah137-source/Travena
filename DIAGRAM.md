# UML DIAGRAM – TRAVENA

## 1. Pendahuluan

Dokumen ini berisi kumpulan diagram UML dari aplikasi **TRAVENA (Smart Travel Planner and Budget Management)**. Diagram digunakan untuk menggambarkan kebutuhan sistem, struktur kelas, alur aktivitas, serta interaksi antarobjek dalam menjalankan fitur aplikasi.

Travena merupakan aplikasi desktop berbasis Java Swing yang membantu pengguna merencanakan perjalanan, mengelola jadwal kunjungan, menghitung anggaran, serta mencari rekomendasi dan alternatif destinasi wisata.

Dokumentasi ini terdiri dari dua bagian utama:

- **Object-Oriented Analysis (OOA):** menggambarkan kebutuhan sistem dan konsep objek berdasarkan permasalahan yang ada.
- **Object-Oriented Design (OOD):** menggambarkan rancangan kelas dan interaksi antarobjek yang digunakan dalam implementasi sistem.

---

# 2. Object-Oriented Analysis (OOA)

## 2.1 Use Case Diagram

![Use Case Diagram Travena](https://www.plantuml.com/plantuml/svg/TP9RQy9048NVzrSCURUOU6qHmUfBAGMn5P_7E6wsRZQobnOf_UzTDPgIJVAmp7A-FMTcY1LM4gmDmHpziH38DURGWG-DNwIGITfRi0LemJCBEw4fjQ9GZ65g2mtHHXYq-8qg0ZImOUmCeEBUDIezlDjxZjfUFIKi9If5Ee8V1lvpXj9pTlH6YfCi9CAB5Hv0VRgOhkTn7Sot3iz-ubWIIM25-HOpU7NgqobUjhUUzyB838_E160_04yYFw8AUXiqz7O8HnWs10lh4s6cE4Tz3nw585gduTclsTJXSTi6bvVA_KCVwwWKcT_XIYX-GEC7grd7tS0xHIrWHOSY9xL38s11ne_fgzkRkFdDJ5hI2gtOXq-IbdcNclQaILLaZ_qoje5EPthv9MxLu5uDxzMeuYhGHp5_miFvai0JJ2P2fTBjQ3gjX5wRq0-4qLKOjmcFRKBS3KFAbBWXFscM_W00)

**Penjelasan:**

Use Case Diagram menggambarkan hubungan antara aktor dengan fungsi-fungsi yang tersedia pada aplikasi Travena. Sistem memiliki satu aktor utama, yaitu **Wisatawan**.

Wisatawan dapat mengelola itinerary dengan membuat trip, menambah dan menghapus kunjungan, serta menyimpan atau membuka itinerary. Selain itu, wisatawan dapat menghitung anggaran, mengatur batas anggaran, mengelola pengeluaran, melihat ringkasan anggaran, mencari rekomendasi destinasi, mencari alternatif destinasi, dan mengatur preferensi.

Diagram ini menunjukkan fitur-fitur utama yang dapat digunakan wisatawan dalam merencanakan perjalanan melalui Travena.

## 2.2 Conceptual Class Diagram

![Conceptual Class Diagram Travena](https://www.plantuml.com/plantuml/svg/RL2x3i8m3Dpx5LP7f5ImCY0Xs5WOa9YjoaIcgK5vWFXxqhHD8yGKtVdkx8jdRmWE3sdfwGCQE1Xq3ewCsc8F2YuMNoHOLMqQNDcXnpVAXCzaxsXGCd4ASW-YCpwIyopeUC9xqHfjuHTD9fICfHjPakYeyZQeDpKejODwtJIhkbWBM-W7UHj15qEAoU1PAJLxycN9qhFXZgk5d5HfIJJckvDQzAZZt_nPFjSgipCt21xB8KNdCRp5BZp_bOtlyXsZbiI7r7FXcsRtU-u7BOl-0W00)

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

![Design Class Diagram Travena](https://www.plantuml.com/plantuml/svg/dLJRRjim37ttLmX-IXhOsDw306dJ0S6o2v9qm1uPcp64wk99Sf2YpRzFbY-HOXV5vWVRuY5u3acHXXg6P8MQ5e8yCD2Qh2WK2ZX9o5x12GL4KGdPCnH8OYvpP35vZOXzCkU-LxHi3VMJx8oYeY0q7vW4SBmQDp83jWA3H1jGPWn0uGNPK6tclwYcPa5EzKSxx19vMXpiYx696Ih0K2b8VlqV8yljwyQ-ftnSdGCwTO42d_0_Yj8Q5HQ1oWUhhP3gXMJjpnLYqleRcZsZMUTgAEYdmYCg51dwUZuAoE6y7ui91sqKPAOD_dWkKMWSoPJ10LbldRdZP4eQjBU_Tl4kP6Qa0MRfh5SjOPZ95th6V8JH2GOkAz6hTPmV1dmIrBmNhrGqGpzSGeKXVoeGXfgNVo2vh_82pQxY76ovRsaOvJHGtVQpZNfZFW034SgQoHEgXiDAE4Z948Il0aN5IT_kA_zoi_pM7-wVLilVo_xuzMcp_lwuRSDSlFdNg4wsCE46MDiRZygcjslGOVO3-nOpoRcT83Sf7UupAIob7MOhkYEp3K1r17kHwvMpxN4lgPcs2sjYxrWv9IVfJTliI4K-eVcK_2XhHc3pEiXYsAzclWE2G5T5X-jlXrhNyshzt3QCFyVaBab8_2bDx-9cAqNDRagIXRyZ8dzVr5ZNgSYRsy0UTJTs_cOP_9a84UzoDwgyWitVqdGqqUYsbIHD5ox5AEYaCtVHXqXmvwFHNZi_ln3lUrqhqIJILjkLfJx_1G00)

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

![Activity Diagram Pengelolaan Itinerary](https://www.plantuml.com/plantuml/svg/XL9DJyCm3BtdL_Wu3lo1xO10ku24XBG9nD6bNkVbOrNYCEtVuwpTrj8XSaYJ-FdrsNx2uWWUluI_MOwmP6mYUhY7DmeDkRr33F0i72XYF1gJ1AEO-GSd53nep9EliaNzXWny1YxCVCL9o9Ttz2qxgzZDFlhiE49BSOSE0mO5lcBAjeGLY53hGJ0q3Renx1qTrvXO4OAZaE4Dp9RbzRjW7kv0jXHWzebt1dJDdp8AIEHsOSWbWjbQcMmVN5_ajPHqjxext1RY4a-oRms5cZTc8BMcfALsQWBii3weN9l3BeTchFPSIuVplTfr_veePMI850fkKDMaY9BrefFH1cf2eefSzeLHpqubyoJZcdLILr4Kh2BQ0VcW3-TL-b7XjXGvg6U4UADOOSnyQYcW5TwC4UMlA_QjSbmSSLFUXR97Mz8MXEFfebUtj-WMK_HrP6f7oQdKjjLc_y9EPlq7oS2re_JJqCTalyLFtBERDFjAUYMygUm6bmSfcCxN7L57yh-DpxuR4VG-Bfx-0G00)

**Penjelasan:**

Activity Diagram ini menggambarkan alur pengelolaan itinerary yang dilakukan oleh wisatawan.

Proses dimulai ketika wisatawan membuka menu itinerary. Sistem menampilkan formulir perjalanan, kemudian wisatawan memasukkan nama dan tanggal perjalanan. Sistem melakukan validasi terhadap data tersebut. Jika data tidak valid, sistem menampilkan pesan kesalahan. Jika valid, sistem membuat trip.

Selanjutnya, wisatawan memasukkan destinasi dan jadwal kunjungan. Sistem melakukan beberapa pemeriksaan, yaitu memastikan tanggal kunjungan sesuai dengan rentang perjalanan, waktu mulai lebih awal daripada waktu selesai, serta tidak terdapat jadwal yang bertabrakan.

Apabila seluruh pemeriksaan berhasil, sistem menambahkan kunjungan dan memperbarui trip aktif. Wisatawan kemudian dapat memilih untuk menyimpan itinerary. Jika penyimpanan dilakukan, sistem menyimpan data ke penyimpanan lokal dan menampilkan status berhasil. Jika tidak, sistem tetap menampilkan itinerary yang sedang dikelola.

## 3.3 Activity Diagram – Pencarian Alternatif Destinasi

![Activity Diagram Pencarian Alternatif Destinasi](https://www.plantuml.com/plantuml/svg/VLB1ReCm3Btp5JwsX_r0TvWgzJgfqYPDEvh613SXeCHfrR-V0wEWTHi7YEpt_9vV41PFi3y9NrXkS62q4JjuWYE54qR607il50CADt2W91mmSLKbmIZLxeCJ2buLrb5NPuVw3HaYkLuFHg7FrUwLElRSWilXd8DLy0s31HshPslp6e92jeyCPfQQcfYoSqgiLIr1Yye4OKUYxJTEGbqnS47FHHE6I0r52eLUgV7DyLw04VIo1MafmEOJjnNeeoBghAlP5m_eUxksy0DXiD7r5u0MlAOcaOS5UzFuTCkQebh2MDpFs_qBMgsu4YQVf_OYEeQOii6sH7b6SqM_OkIOfH1QnMfzR9GeLlTfM8FJImiFSSnJi1lOZxBJodWdJqha4y7cNLDtVn07IhC9lJ75BQhV8uBXfdeOzCiGfs-FRI5E9FqB--4B)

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

![Sequence Diagram Menambah dan Menyimpan Kunjungan](https://www.plantuml.com/plantuml/svg/dPB1JiCm38RlVGeVGM8lq0CI20vZGamKmTbhhSvhceN4xTZRurIZ8sMQD7AeqYI__--F8oo6eA3FZcn9yC1OUsnX1izaiLtX6YgqyMVFhTFPehERpjPeimnBsNhuu822Errmw8LBrbC2Ss5B7lr-YPRCwQs2VCyb9Pjldbr18V3M_bb_9RSDh9xxB1jTONOxCSiZRSs1bLmGcX4uFPO83oWvO5MzgrIkH0rle8_pQurg19wmsg617WrN6UYOgc5sWYM2mmfzbqf6X5-1S_3a39OqcAjhL9mDkZ3SG34qvapvuxtb4B1FoiTWov_cgicA_1e3cs4pZhJ0oOZtKyqKGpLZ3BqHR1sRHiqSXQabcK09K8qrNaGpVtdyAib9V47_0pfQagsoWUZGU-4AcqjVmDmOqe9tlkvQifBINKRMwDVWMhkjPDy0)

**Penjelasan:**

Sequence Diagram ini menggambarkan interaksi ketika wisatawan menambahkan dan menyimpan jadwal kunjungan.

Proses dimulai ketika wisatawan mengisi data kunjungan melalui `ItineraryPanel`. Panel kemudian mengirimkan data ke `ItineraryService` melalui method `addVisit(trip, visit)`.

Jika jadwal valid, service mengembalikan trip baru. Selanjutnya, `ItineraryPanel` memperbarui data perjalanan melalui `TripSession.replace(trip)`.

Ketika wisatawan menekan tombol Simpan, panel memanggil method `save(trip)` pada `TripRepository`. Jika penyimpanan berhasil, sistem menampilkan pesan berhasil. Jika terjadi kesalahan penyimpanan, sistem menerima `IOException` dan menampilkan pesan kegagalan.

Apabila jadwal tidak valid, sistem menghasilkan `IllegalArgumentException` dan menampilkan pesan kesalahan kepada wisatawan.

## 4.2 Sequence Diagram – Menghitung Anggaran

![Sequence Diagram Menghitung Anggaran](https://www.plantuml.com/plantuml/svg/ZLF1Ri8m3BtdAtm42Nw00z8c9csQDaq2QMUJcjHhadQ90-FlbvPHjO2szHJPBtulpw_2OWdMz9d8Qu8LemdeO0ulv4t9aho1EsyC1lHAePOwm3j753paGeD1M7E3Nk0-5ORa3JtPKNqJk5bJZ5pVmgyfx5dJgFFmrP2FT0kTdCDmLAgN0FFba7cHTJkCgQfoox9ZWIAVFfApMCAX5_wl-rl68uAWssBvwvrdonKyTcOfDUYqmC7p5w1J2EHbCbM3CimlvxLDm4fuTpLkvDe2A0ex5DgmhaZYHFBD6KZ0FLaASQf6-6kc5Uu4m_cbd6VynQZHwcGpvQIpTmPqsbRcKhQkcvmbOMmW5mtPrEK6ydSXP7dUyWAa5hHFHSYkjC2V-a1hp_rQE_PeJt8L-KAfgx6Ze7Jht2OK2EnDXJ6B6G5kiMnQFLriOjuuu3dzVrXvaT2HYndRfwVLvD4rRDkCbHZPPhF2wLz3_mq0)

**Penjelasan:**

Sequence Diagram ini menggambarkan proses perhitungan anggaran perjalanan melalui interaksi antara wisatawan, `BudgetPanel`, `TripSession`, `BudgetService`, `Expense`, dan `BudgetSummary`.

Proses dimulai ketika wisatawan memasukkan batas anggaran dan jumlah wisatawan. Wisatawan juga dapat memasukkan biaya tambahan sebelum menekan tombol Hitung.

`BudgetPanel` mengambil data perjalanan aktif melalui method `current()` pada `TripSession`. Selanjutnya, panel memanggil method `estimateTickets(trip, travelers)` pada `BudgetService` untuk menghitung estimasi biaya tiket berdasarkan jumlah wisatawan.

Setelah biaya tiket diperoleh, sistem memanggil method `calculate(limit, expenses)` untuk menghitung keseluruhan pengeluaran. Dalam proses tersebut, setiap objek `Expense` dihitung menggunakan method `totalIdr()`.

Hasil perhitungan kemudian digunakan untuk membuat objek `BudgetSummary` yang berisi total dan sisa anggaran. Ringkasan tersebut dikembalikan kepada `BudgetPanel` untuk ditampilkan kepada wisatawan.

## 4.3 Sequence Diagram – Mencari Alternatif Destinasi

![Sequence Diagram Mencari Alternatif Destinasi](https://www.plantuml.com/plantuml/svg/hLDDRy8m3BtdLrWxWGH_WCEaQTocITD0sjcqRZ1DqovnGFltS_aePQ9iGkkbIkpt_Fpi28iZMD1d8fyHp1bjm0gcyAfd30nFJYXu52vWJb7OOsHZC9Cwm0T75DoXDmq6uOmRz0BlbDLLHJvNKEtVq9ExY2y3DmkAKOCtS0iAMyxe8kFXHSkvsfwLF016U3xS6jFfWUdZDHapxQfYnsieazyaRpLJkzEVjUblQ8ofB3MbH25Rgp-v7bQAYx16PJBc2h8bx7KzWoo5G5v6OzExXkbGtJO9iDGP3D8VFMWrQblLYbqhSM_BCJHCFyT2C41-7kz0aQiJcW6ULcHBSPGTgar0LFG4SeuXDKBv19f01OLspSO_AnofRjJGjhvq7RszTFxW-Hrabbp2q4woQxjTXGtcEtHt4QQGfDnBYkpqXJZflvsSXQgaSGFw3V3_Cg3Ev-8AoN58Ij7jyLuNLWsxLbSFJIuIB3d7ybzqbNMilRr7KqFnvDY9HR7V)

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
