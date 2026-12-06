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

[![Use Case Diagram Travena](./use-case.svg)](./use-case.svg)

**Penjelasan:**

Use Case Diagram menggambarkan hubungan antara aktor dengan fungsi-fungsi yang tersedia pada aplikasi Travena. Sistem memiliki satu aktor utama, yaitu **Wisatawan**, yang menggunakan aplikasi untuk mengelola rencana perjalanannya.

Wisatawan dapat membuat perjalanan, menambahkan dan menghapus jadwal kunjungan, menyimpan atau membuka data perjalanan, mengatur anggaran, mencatat pengeluaran tambahan, melihat rekomendasi destinasi, serta mencari alternatif destinasi apabila terjadi perubahan rencana.

Diagram ini menjadi gambaran awal mengenai fitur yang harus disediakan oleh aplikasi.

## 2.2 Conceptual Class Diagram

[![Conceptual Class Diagram Travena](./conceptual-class.svg)](./conceptual-class.svg)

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

[![Design Class Diagram Travena](./design-class.svg)](./design-class.svg)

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

[![Activity Diagram Validasi Kunjungan](./activity-itinerary.svg)](./activity-itinerary.svg)

**Penjelasan:**

Activity Diagram ini menggambarkan proses penambahan jadwal kunjungan pada suatu perjalanan. Proses dimulai ketika wisatawan memasukkan destinasi, tanggal, waktu mulai, dan waktu selesai.

Sistem kemudian melakukan validasi untuk memastikan tanggal kunjungan masih berada dalam rentang tanggal perjalanan dan waktu mulai lebih awal daripada waktu selesai. Setelah itu, sistem memeriksa apakah terdapat jadwal lain yang bertabrakan pada hari yang sama.

Jika data tidak memenuhi ketentuan, sistem menampilkan pesan kesalahan dan wisatawan dapat memperbaiki data. Jika seluruh validasi berhasil, kunjungan ditambahkan ke dalam data perjalanan.

## 3.3 Activity Diagram – Pencarian Alternatif Destinasi

[![Activity Diagram Alternatif Destinasi](./activity-alternative.svg)](./activity-alternative.svg)

**Penjelasan:**

Activity Diagram ini menggambarkan proses pencarian alternatif destinasi ketika wisatawan ingin mengganti suatu kunjungan. Wisatawan memilih kunjungan yang terganggu, kemudian menentukan kategori destinasi dan batas harga tiket.

Sistem melakukan penyaringan berdasarkan kategori dan batas harga yang telah ditentukan. Destinasi yang sudah terdapat dalam jadwal perjalanan juga dikecualikan agar tidak muncul sebagai alternatif.

Jika ditemukan destinasi yang sesuai, sistem menampilkan daftar alternatif yang telah diurutkan. Jika tidak ditemukan, sistem menampilkan informasi bahwa alternatif destinasi belum tersedia.

---

# 4. Sequence Diagram

Sequence Diagram digunakan untuk menggambarkan urutan komunikasi antara aktor, antarmuka, service, dan objek lain ketika suatu fitur dijalankan.

## 4.1 Sequence Diagram – Tambah dan Simpan Kunjungan

[![Sequence Diagram Tambah dan Simpan Kunjungan](./sequence-itinerary.svg)](./sequence-itinerary.svg)

**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan menambahkan jadwal kunjungan. Wisatawan mengisi data melalui Itinerary Panel, kemudian sistem meneruskan data ke ItineraryService untuk diperiksa.

ItineraryService melakukan validasi terhadap tanggal dan waktu kunjungan. Apabila data valid dan tidak terjadi bentrok jadwal, data kunjungan ditambahkan ke dalam Trip. Setelah itu, TripRepository digunakan untuk menyimpan perubahan perjalanan.

Jika validasi gagal, sistem mengembalikan informasi kesalahan dan menampilkannya kepada wisatawan.

## 4.2 Sequence Diagram – Hitung Anggaran

[![Sequence Diagram Hitung Anggaran](./sequence-budget.svg)](./sequence-budget.svg)

**Penjelasan:**

Sequence Diagram ini menggambarkan proses perhitungan anggaran perjalanan. Wisatawan membuka halaman Anggaran, kemudian Budget Panel mengambil informasi perjalanan dan pengeluaran yang tersimpan.

Data tersebut diteruskan kepada BudgetService untuk dihitung. Sistem menghitung biaya tiket dan seluruh pengeluaran tambahan dengan memanggil method `totalIdr()` pada setiap objek Expense.

Setelah seluruh biaya dijumlahkan, BudgetService menghitung sisa anggaran dan menentukan status anggaran. Hasil perhitungan kemudian ditampilkan kepada wisatawan melalui Budget Panel.

## 4.3 Sequence Diagram – Cari Alternatif Destinasi

[![Sequence Diagram Cari Alternatif Destinasi](./sequence-recommendation.svg)](./sequence-recommendation.svg)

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
