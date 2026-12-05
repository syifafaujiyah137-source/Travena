# UML DIAGRAM – TRAVENA

## 1. Pendahuluan

Dokumen ini berisi kumpulan diagram UML dari aplikasi **TRAVENA (Smart Travel Planner and Budget Management)**. Diagram dibuat untuk menggambarkan kebutuhan sistem, struktur kelas, alur aktivitas, serta interaksi antarobjek dalam menjalankan fitur aplikasi.

Travena merupakan aplikasi desktop berbasis Java yang membantu pengguna merencanakan perjalanan, mengatur jadwal kunjungan, menghitung anggaran, serta memperoleh rekomendasi destinasi dan alternatif tempat wisata.

Diagram dalam dokumen ini dibagi menjadi dua bagian utama:

- **Object-Oriented Analysis (OOA):** menggambarkan kebutuhan sistem dan konsep objek berdasarkan permasalahan yang ada.
- **Object-Oriented Design (OOD):** menggambarkan rancangan kelas dan interaksi objek yang digunakan untuk membangun sistem.

---

# 2. Object-Oriented Analysis (OOA)

## 2.1 Use Case Diagram

![Use Case Diagram Travena](https://www.plantuml.com/plantuml/svg/NP3BYW9134NtzHMXzox6nrxjZOCRyK5lPXFQM1EiJaagvJ28_purqWsDkmFtS6_8CXcgvIwuG1S3Yw3ilmtEhDGQHt7OMbIe6ave-8DI0IPet7-CuWD1TUXA1HmLxnHW5r24j8A7WvoenLICBOKO43wDIuJw--eurHyZvS3T3GNAHePrlkANlDlJaRrXo-9X9TwZzZUTwjd8g54PzdID7SaP4_VA_5rP1ICLDBxqni8zNGEJoUk-7gO3p0QO3x1mop9G7lW7)

**Penjelasan:**

Use Case Diagram menggambarkan hubungan antara aktor dengan fungsi-fungsi yang tersedia pada aplikasi Travena. Sistem memiliki satu aktor utama, yaitu **Wisatawan**, yang menggunakan aplikasi untuk mengelola rencana perjalanannya.

Wisatawan dapat membuat perjalanan, menambahkan dan menghapus jadwal kunjungan, menyimpan atau membuka data perjalanan, mengatur anggaran, mencatat pengeluaran tambahan, melihat rekomendasi destinasi, serta mencari alternatif destinasi apabila terjadi perubahan rencana.

Diagram ini menjadi gambaran awal mengenai fitur yang harus disediakan oleh aplikasi.

## 2.2 Conceptual Class Diagram

![Conceptual Class Diagram Travena](https://www.plantuml.com/plantuml/svg/RL9DRzim3BtxLmWv5aZGNNie-eLXGp6iG0hipCIimaYM38bgq0xxxwCSMnA2NaphyVdfyT5taI5m6cp7n1RLetTx73c1LOyMObHF13h0e5u3lAE3BXfo8sHad_ltp85sYV7dthijVQAwRYYM7FB7YCe7FlYc4G_G-nCvhTx0HkmcBVM78Z2SmAc_dL8E1f1o57Dm-1t0wUxVJ7p1S0GBhc5MI00MiWRxArcWUjoYnJW1rXk8LEIUapicfsUrcIrl9p2S5f7fK2KaDqwnI3nXP78YMWmLfDwdb056xKD-FK3Gy4e6MGuzHXDeR3pTPnDXjhIJMEA2P8kUmJuGVEI0egJMzCx62b0ZSnfjAfBdp0gMWqP7yGAQib_CRaMuNjyoooK1tp2WcsDOflqEx_BaPP0VxUHZeDo376NT_-hRIgtNQdMzsLojsdNVg067NGBk6Z2phogzhdDYaoL3NGLdrdfzEtrODvVPJfzvTAcVvQMKjJJI1RlmqKO-QUzbElvYIYbDSXCL7ISZoJRuPdDxQVO8FQaU8WGLq7X1-loVtKcLpVq7)

**Penjelasan:**

Conceptual Class Diagram menggambarkan objek-objek utama yang terdapat dalam sistem Travena beserta hubungan antarobjeknya. Diagram ini berfokus pada konsep bisnis dan informasi yang dikelola oleh aplikasi, bukan pada detail teknis pemrograman.

Kelas-kelas yang digunakan terdiri dari:

1. **Wisatawan:** pengguna yang membuat dan mengelola perjalanan.
2. **Perjalanan:** menyimpan informasi rencana perjalanan, seperti nama, tanggal, dan lokasi.
3. **Kunjungan:** menyimpan jadwal kunjungan wisatawan ke suatu destinasi.
4. **Destinasi:** menyimpan informasi tempat wisata, kategori, lokasi, dan harga tiket.
5. **Anggaran:** mengelola batas anggaran, total biaya, sisa anggaran, dan status anggaran.
6. **Pengeluaran:** mencatat biaya tambahan selama perjalanan.
7. **Preferensi:** menyimpan kategori destinasi dan batas harga yang menjadi dasar rekomendasi.

Hubungan antarkelas menunjukkan bahwa satu wisatawan dapat membuat beberapa perjalanan. Setiap perjalanan memiliki beberapa kunjungan dan satu anggaran. Anggaran dapat mencatat beberapa pengeluaran, sedangkan preferensi wisatawan digunakan sebagai dasar pencarian rekomendasi destinasi.

---

# 3. Object-Oriented Design (OOD)

## 3.1 Design Class Diagram

![Design Class Diagram Travena](https://www.plantuml.com/plantuml/svg/VLDDJ-Gm3BttLrXpOa2jTky8eLr0Gbg95HzxDubdY4ZJahWZHdpyTknqMjeTnAL9RR_dvpxtD356xcfV68yfmMrqBRmKKC8DHnVMuAo-_769t_-vvFWTDdga0evsjuDbJXTlEufSrdESKM8Na5qJm7xUCsDZq9yX4rXvZ95RLnDaJVCG1JiscBBkI_qjTEicRi7iBXhqZUJPcKVYInk52UyJHpGCFUNvSqiXqOpEuprv7PCRHYym6LHvHXqNxfdi39dRODrq8RVv1diN7Ez3s-WCPMG9BZ0yTHZOyVOxfalv5XGnRcyeRWIkT4TW8iduwgRKww51j3QRCuG6Yb-TNHFFyUXDvuL2QdVfhgwbomYw9jFKjVYIZPY1uv0QLaDxUwQefcreiZ4o9CKL2b05NLFRY3mrB_CatD11taXnf5rgQEM4TVHx2LUjTaS_okfNPe-iXB_83s2TQDEOr6VYnSy579ObB7vKrU6YtzsYt-2oF9ckMZ7OTVmgzLFlvvc9iyL_EevVg-ehWSMUXrLrqbiqjqR30_VNtryhfg9FfK3-xWy)

**Penjelasan:**

Design Class Diagram merupakan pengembangan dari Conceptual Class Diagram ke bentuk rancangan yang lebih teknis. Diagram ini menunjukkan kelas yang digunakan dalam implementasi aplikasi, termasuk atribut, method, interface, abstract class, serta hubungan antarkelas.

Beberapa kelas utama dalam rancangan ini adalah:

- **Trip:** mengelola data perjalanan dan daftar kunjungan.
- **Visit:** menyimpan informasi destinasi, tanggal, serta waktu kunjungan.
- **Destination:** menyimpan informasi destinasi wisata.
- **Expense:** abstract class yang menjadi induk jenis pengeluaran.
- **FixedExpense:** menangani pengeluaran dengan nominal tetap.
- **UnitExpense:** menangani pengeluaran berdasarkan harga dan jumlah.
- **ItineraryService:** menangani proses pembuatan perjalanan dan pengelolaan kunjungan.
- **BudgetService:** menghitung total biaya dan ringkasan anggaran.
- **RecommendationService:** menangani rekomendasi dan pencarian alternatif destinasi.
- **TripRepository:** interface untuk proses penyimpanan dan pencarian perjalanan.
- **LocalTripRepository:** implementasi penyimpanan perjalanan menggunakan direktori lokal.

Diagram ini memperlihatkan pemisahan tanggung jawab antarkelas agar setiap bagian sistem dapat menjalankan fungsi sesuai tugasnya.

## 3.2 Activity Diagram – Validasi dan Penambahan Kunjungan

![Activity Diagram Validasi Kunjungan](https://www.plantuml.com/plantuml/svg/XP6zQWCn48HxFSMMvy8lu0F7HIf3810t1ZTpQEtRwCT2FvYyVLOsXBWvLxjej3FVIhjIaMiBtjmRi_b0QSuXakLI9QB8-E-m8buky6Ir_qOOZPnfU8T7eCongrIpfAwVebwWq3o42a_iMz3gkK3ULbHdZZGSiJBKBVQmDxMTr2DVtIacMD2CBFJJFGi2deTeSq18uZkKnXSjJgqzPiInov-S9uYJFsHKj0SpqNgzfOMbY7rX6WvYuUvPNnAIYebpctg2Pkak_Mc8evMpUHvOPbj4Uq7sI2lrcinEU_stNm)

**Penjelasan:**

Activity Diagram ini menggambarkan proses penambahan jadwal kunjungan pada suatu perjalanan. Proses dimulai ketika wisatawan memasukkan destinasi, tanggal, waktu mulai, dan waktu selesai.

Sistem kemudian melakukan validasi untuk memastikan tanggal kunjungan masih berada dalam rentang tanggal perjalanan dan waktu mulai lebih awal daripada waktu selesai. Setelah itu, sistem memeriksa apakah terdapat jadwal lain yang bertabrakan pada hari yang sama.

Jika data tidak memenuhi ketentuan, sistem menampilkan pesan kesalahan dan wisatawan dapat memperbaiki data. Jika seluruh validasi berhasil, kunjungan ditambahkan ke dalam data perjalanan.

## 3.3 Activity Diagram – Pencarian Alternatif Destinasi

![Activity Diagram Alternatif Destinasi](https://www.plantuml.com/plantuml/svg/LP0nRWCn30HxlOBb-Gld8dQJneqBDoata4wY9LC7YKAGtuTA01jfY0Kvt2Luwegcur7Sht3hbGidoaFkGoA4lY6HD3JJCOwZMyyw6cLeYBKnUKC-eUYKO0mfvw16lNEnfScXr4W-T6L1PnjTGXbesHQVtR-KFZpIpBh3Vw4S7M-qd3tCHJnxA66Q2fItjmDf2aBB1mwErXiUEvVf-KAcqsZ3hWcb1rfkPf7_mtleLfDTK2ZNNYKQR5cRVQFkxcJQNlC3)

**Penjelasan:**

Activity Diagram ini menggambarkan proses pencarian alternatif destinasi ketika wisatawan ingin mengganti suatu kunjungan. Wisatawan memilih kunjungan yang terganggu, kemudian menentukan kategori destinasi dan batas harga tiket.

Sistem melakukan penyaringan berdasarkan kategori dan batas harga yang telah ditentukan. Destinasi yang sudah terdapat dalam jadwal perjalanan juga dikecualikan agar tidak muncul sebagai alternatif.

Jika ditemukan destinasi yang sesuai, sistem menampilkan daftar alternatif yang telah diurutkan. Jika tidak ditemukan, sistem menampilkan informasi bahwa alternatif destinasi belum tersedia.

---

# 4. Sequence Diagram

Sequence Diagram digunakan untuk menggambarkan urutan komunikasi antara aktor, antarmuka, service, dan objek lain ketika suatu fitur dijalankan.

## 4.1 Sequence Diagram – Tambah dan Simpan Kunjungan

![Sequence Diagram Tambah dan Simpan Kunjungan](https://www.plantuml.com/plantuml/svg/XLFBJiCm4BpxArOzKOd-00V4WGlYWcY1ywPUKXF72VQwg7_FsA4ljH8NP-sPtPrPEmz9EMhklL6dNcWftrd2MkZHSHkvfmMjk6zuGvO3BLq_ulESmrSEBGV3MOUG-qQYuRKEaJvSOkKVGCsGW-MuezcJkY2nX2ySnC-84xqzcVKGD0x-15zAtBgrLC9VR2H068gieXihK09ZqQJX9DFvgun3ScY_guooDGSXjBX7DxgZNaBhagEIIzt1mYMnywxRkpvQ1GJ2doomsDftbDCRXO9RsfPuRlOug4KPU1L8DtDJzukp6fO_CVuJCIVfHzQMlRCCvSgXRTdNg_ZXJhDXhvEVogc0WjjH8sMudI6wLAJLMWTkrGRE5Md55LatIcmuPdTQQ3-d3JHvT8er06CQKHa_qCHRgREP0wbdXqIyESs9HWcx-g1WV4e6uNWTLUZeV17Q3U7JnHvzZ7XSU_KyEPsSOv-lcJxNsl9-VEmv_Tzsb5IQO_My0Ls2DGzOyB_y0W)

**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan menambahkan jadwal kunjungan. Wisatawan mengisi data melalui Itinerary Panel, kemudian sistem meneruskan data ke ItineraryService untuk diperiksa.

ItineraryService melakukan validasi terhadap tanggal dan waktu kunjungan. Apabila data valid dan tidak terjadi bentrok jadwal, data kunjungan ditambahkan ke dalam Trip. Setelah itu, TripRepository digunakan untuk menyimpan perubahan perjalanan.

Jika validasi gagal, sistem mengembalikan informasi kesalahan dan menampilkannya kepada wisatawan.

## 4.2 Sequence Diagram – Hitung Anggaran

![Sequence Diagram Hitung Anggaran](https://www.plantuml.com/plantuml/svg/VLB1JiCm3BtdAwmT49Es7-2008441mJIaBXmSLlJPKlSaZY3_JrUsgxT3il9YP-Vd_Dy5mM39E-CM744A_f9n2N1eyKwe8SbF5j9NCCzrpK6PFW8k2D6WqaQJhwWO0oMqWJuj145Vv5DqIIkCEnXzf2gcWJUaSdD06CNcR9X2OqRyYiAErjI1lIn8LP9ol0HR9iJX-3u-lJN4iUkee-DEGg0vMtN26xWbNoHjWXhTEWrDGnYEe0Y3yGAzCGr-i8wg9G5MWeRBM55Pi1omda6q3lhbMjowPIw7qPBIdHbSYXqBSgsW48fug1b0Hlr0DTl6jTpOuQoKTpEHYlnUZvg6Qah_5ONOPjueqvfUzSqhUR5OZjv1JqJuh5-tJbSMDmZYDsIw3TNveHcEjqPKV_zIYIDe7kfWieyO8R4gTeCEk7BpIufwqgolekugFu3zd_wnLUWsoqf7f_6uecN_GOcxtLX1-SqFovJNWtqhNLRlMKnYznhyTLPVzx6tEb8QkW_)

**Penjelasan:**

Sequence Diagram ini menggambarkan proses perhitungan anggaran perjalanan. Wisatawan membuka halaman Anggaran, kemudian Budget Panel mengambil informasi perjalanan dan pengeluaran yang tersimpan.

Data tersebut diteruskan kepada BudgetService untuk dihitung. Sistem menghitung biaya tiket dan seluruh pengeluaran tambahan dengan memanggil method `totalIdr()` pada setiap objek Expense.

Setelah seluruh biaya dijumlahkan, BudgetService menghitung sisa anggaran dan menentukan status anggaran. Hasil perhitungan kemudian ditampilkan kepada wisatawan melalui Budget Panel.

## 4.3 Sequence Diagram – Cari Alternatif Destinasi

![Sequence Diagram Cari Alternatif Destinasi](https://www.plantuml.com/plantuml/svg/XLFBJWCn3BpdAwoUgDJ-G0y8L2w82-8XpkwkDvZDeoHEKVyUPzjj2nIuH4uodXbFTg-oO9BYdH4MH_18xuL2Gt33Q1DwcCCI4yEr4qe1XJkueImSCBF18Z4Klw9ai96Ou8Kp2dvWCAjOGejf2vC7QgBtf3lX6E0U0xa9O8RdMzF482cwxw17IXjkQ43jQuKwHqszpJ2vKnKNxT7A05tkJWq5dKMLdnAlXujQc8Ctc5-gDYp0asV7hz2Ny5Q2rPij1WiwgDRMbhCjGTbBhqSz2jceqRIwMIakmojgfr6WmlU-jGV7w3QKBvgTnnc8Ufh1XZFB3DQ9EaerzwaP6vMZ-bQ20PGlfcROpx-GjzZf0q8x1b7Tls7xWUwKQ9_CRW2BViNkHwSPGTy51EkiGx8db4T4ntN0t_CusrHzK5FGSStod7sDxHXT1oqB-HgyWGFDV7oM_ImdS2rAAgBW-XoAExxb0WJzcbqLJjJ7uRFJ-Sbb0k4MUy0MJyZ-KEnZZi7-fxAchEjPQjKsLxhe7_W9)

**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan mencari alternatif destinasi. Wisatawan memilih kunjungan yang ingin diganti dan menentukan kategori serta batas harga tiket.

Recommendation Panel meneruskan permintaan kepada RecommendationService. Service mengambil daftar kunjungan dari Trip dan data destinasi dari katalog. Selanjutnya, sistem menyaring destinasi berdasarkan preferensi wisatawan serta mengecualikan destinasi yang sudah dijadwalkan.

Jika terdapat destinasi yang sesuai, daftar alternatif dikembalikan dan ditampilkan kepada wisatawan. Jika tidak ada hasil yang sesuai, sistem menampilkan informasi bahwa alternatif tidak ditemukan.

---

# 5. Keterkaitan Antar Diagram

Seluruh diagram di atas dibuat agar saling berhubungan dan menggambarkan sistem Travena secara konsisten.

| Diagram | Tujuan |
|---|---|
| Use Case Diagram | Menggambarkan fitur yang dapat digunakan wisatawan. |
| Conceptual Class Diagram | Menggambarkan objek utama dan hubungan konsep dalam sistem. |
| Design Class Diagram | Menggambarkan rancangan kelas untuk implementasi program. |
| Activity Diagram Validasi | Menggambarkan alur penambahan dan validasi kunjungan. |
| Activity Diagram Alternatif | Menggambarkan alur pencarian destinasi pengganti. |
| Sequence Diagram Kunjungan | Menggambarkan komunikasi objek saat menambahkan dan menyimpan kunjungan. |
| Sequence Diagram Anggaran | Menggambarkan komunikasi objek saat menghitung biaya perjalanan. |
| Sequence Diagram Alternatif | Menggambarkan komunikasi objek saat mencari alternatif destinasi. |

Use Case Diagram menjadi dasar dalam menentukan fungsi aplikasi. Conceptual Class Diagram menggambarkan objek bisnis yang dibutuhkan, kemudian dikembangkan menjadi Design Class Diagram yang lebih teknis.

Activity Diagram menjelaskan alur proses dari sisi aktivitas pengguna dan sistem, sedangkan Sequence Diagram menjelaskan komunikasi antarobjek dalam menjalankan proses tersebut.

Dengan demikian, seluruh diagram menjadi satu kesatuan dokumentasi analisis dan perancangan aplikasi TRAVENA.
