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


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="367pt" height="682pt"
 viewBox="0.00 0.00 367.00 682.00" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(18 664)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-18,18 -18,-664 349,-664 349,18 -18,18"/>
<text text-anchor="middle" x="165.5" y="-626" font-family="Arial" font-size="20.00">USE CASE DIAGRAM – TRAVENA</text>
<g id="clust1" class="cluster">
<title>cluster_system</title>
<path fill="white" stroke="#2563eb" stroke-width="1.5" d="M137.6,-8C137.6,-8 289.4,-8 289.4,-8 295.4,-8 301.4,-14 301.4,-20 301.4,-20 301.4,-596 301.4,-596 301.4,-602 295.4,-608 289.4,-608 289.4,-608 137.6,-608 137.6,-608 131.6,-608 125.6,-602 125.6,-596 125.6,-596 125.6,-20 125.6,-20 125.6,-14 131.6,-8 137.6,-8"/>
<text text-anchor="middle" x="213.5" y="-588" font-family="Arial" font-size="20.00">Sistem Travena</text>
</g>
<g id="node1" class="node">
<title>actor</title>
<text text-anchor="middle" x="54.1" y="-299" font-family="Arial" font-size="10.00">Wisatawan</text>
<text text-anchor="middle" x="54.1" y="-288" font-family="Arial" font-size="10.00">👤</text>
</g>
<g id="node2" class="node">
<title>buat</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-552" rx="61.44" ry="18"/>
<text text-anchor="middle" x="213.5" y="-549.5" font-family="Arial" font-size="10.00">Membuat perjalanan</text>
</g>
<g id="edge1" class="edge">
<title>actor&#45;&gt;buat</title>
<path fill="none" stroke="#475569" d="M55.48,-314.29C57.36,-356.68 67.92,-462.57 125.6,-522 132.68,-529.3 141.63,-534.83 151.07,-539.01"/>
<polygon fill="#475569" stroke="#475569" points="150.04,-542.36 160.62,-542.76 152.59,-535.85 150.04,-542.36"/>
</g>
<g id="node3" class="node">
<title>tambah</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-488" rx="67.35" ry="21.43"/>
<text text-anchor="middle" x="213.5" y="-491" font-family="Arial" font-size="10.00">Menambah jadwal</text>
<text text-anchor="middle" x="213.5" y="-480" font-family="Arial" font-size="10.00">kunjungan</text>
</g>
<g id="edge2" class="edge">
<title>actor&#45;&gt;tambah</title>
<path fill="none" stroke="#475569" d="M58.38,-314.13C65.18,-346.71 83.83,-415.45 125.6,-455 132.55,-461.59 140.96,-466.9 149.77,-471.16"/>
<polygon fill="#475569" stroke="#475569" points="148.48,-474.42 159.05,-475.24 151.3,-468.01 148.48,-474.42"/>
</g>
<g id="node4" class="node">
<title>hapus</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-421" rx="69.09" ry="21.43"/>
<text text-anchor="middle" x="213.5" y="-424" font-family="Arial" font-size="10.00">Menghapus jadwal</text>
<text text-anchor="middle" x="213.5" y="-413" font-family="Arial" font-size="10.00">kunjungan</text>
</g>
<g id="edge3" class="edge">
<title>actor&#45;&gt;hapus</title>
<path fill="none" stroke="#475569" d="M64.96,-314.35C76.85,-334.9 98.64,-367.93 125.6,-388 133.56,-393.93 142.71,-398.91 152.02,-403.06"/>
<polygon fill="#475569" stroke="#475569" points="150.77,-406.33 161.35,-406.94 153.46,-399.87 150.77,-406.33"/>
</g>
<g id="node5" class="node">
<title>simpan</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-357" rx="67.22" ry="18"/>
<text text-anchor="middle" x="213.5" y="-354.5" font-family="Arial" font-size="10.00">Menyimpan perjalanan</text>
</g>
<g id="edge4" class="edge">
<title>actor&#45;&gt;simpan</title>
<path fill="none" stroke="#475569" d="M86.8,-310.6C98.86,-315.98 112.77,-321.98 125.6,-327 136.86,-331.41 149.07,-335.84 160.68,-339.89"/>
<polygon fill="#475569" stroke="#475569" points="159.66,-343.24 170.25,-343.19 161.94,-336.62 159.66,-343.24"/>
</g>
<g id="node6" class="node">
<title>buka</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-296" rx="62.97" ry="18"/>
<text text-anchor="middle" x="213.5" y="-293.5" font-family="Arial" font-size="10.00">Membuka perjalanan</text>
</g>
<g id="edge5" class="edge">
<title>actor&#45;&gt;buka</title>
<path fill="none" stroke="#475569" d="M86.95,-296C102.41,-296 121.66,-296 140.4,-296"/>
<polygon fill="#475569" stroke="#475569" points="140.43,-299.5 150.43,-296 140.43,-292.5 140.43,-299.5"/>
</g>
<g id="node7" class="node">
<title>anggaran</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-235" rx="58.73" ry="18"/>
<text text-anchor="middle" x="213.5" y="-232.5" font-family="Arial" font-size="10.00">Mengatur anggaran</text>
</g>
<g id="edge6" class="edge">
<title>actor&#45;&gt;anggaran</title>
<path fill="none" stroke="#475569" d="M86.87,-282C98.93,-276.82 112.84,-270.99 125.6,-266 137.84,-261.22 151.16,-256.31 163.62,-251.86"/>
<polygon fill="#475569" stroke="#475569" points="165.13,-255.04 173.38,-248.4 162.79,-248.44 165.13,-255.04"/>
</g>
<g id="node8" class="node">
<title>expense</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-171" rx="79.81" ry="21.43"/>
<text text-anchor="middle" x="213.5" y="-174" font-family="Arial" font-size="10.00">Mencatat pengeluaran</text>
<text text-anchor="middle" x="213.5" y="-163" font-family="Arial" font-size="10.00">tambahan</text>
</g>
<g id="edge7" class="edge">
<title>actor&#45;&gt;expense</title>
<path fill="none" stroke="#475569" d="M65.05,-277.9C77.01,-257.63 98.87,-224.99 125.6,-205 132.93,-199.51 141.27,-194.79 149.8,-190.76"/>
<polygon fill="#475569" stroke="#475569" points="151.37,-193.9 159.1,-186.66 148.54,-187.49 151.37,-193.9"/>
</g>
<g id="node9" class="node">
<title>rekom</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-104" rx="75.82" ry="21.43"/>
<text text-anchor="middle" x="213.5" y="-107" font-family="Arial" font-size="10.00">Melihat rekomendasi</text>
<text text-anchor="middle" x="213.5" y="-96" font-family="Arial" font-size="10.00">destinasi</text>
</g>
<g id="edge8" class="edge">
<title>actor&#45;&gt;rekom</title>
<path fill="none" stroke="#475569" d="M58.38,-277.87C65.18,-245.29 83.83,-176.55 125.6,-137 131.75,-131.18 139.02,-126.36 146.71,-122.37"/>
<polygon fill="#475569" stroke="#475569" points="148.32,-125.48 155.88,-118.06 145.34,-119.15 148.32,-125.48"/>
</g>
<g id="node10" class="node">
<title>alternatif</title>
<ellipse fill="none" stroke="black" cx="213.5" cy="-37" rx="65.11" ry="21.43"/>
<text text-anchor="middle" x="213.5" y="-40" font-family="Arial" font-size="10.00">Mencari alternatif</text>
<text text-anchor="middle" x="213.5" y="-29" font-family="Arial" font-size="10.00">destinasi</text>
</g>
<g id="edge9" class="edge">
<title>actor&#45;&gt;alternatif</title>
<path fill="none" stroke="#475569" d="M55.6,-277.83C57.75,-235.69 68.83,-130.31 125.6,-70 132.25,-62.94 140.57,-57.37 149.4,-52.99"/>
<polygon fill="#475569" stroke="#475569" points="151.03,-56.09 158.75,-48.83 148.19,-49.69 151.03,-56.09"/>
</g>
</g>
</svg>


**Penjelasan:**

Use Case Diagram menggambarkan hubungan antara aktor dengan fungsi-fungsi yang tersedia pada aplikasi Travena. Sistem memiliki satu aktor utama, yaitu **Wisatawan**, yang menggunakan aplikasi untuk mengelola rencana perjalanannya.

Wisatawan dapat membuat perjalanan, menambahkan dan menghapus jadwal kunjungan, menyimpan atau membuka data perjalanan, mengatur anggaran, mencatat pengeluaran tambahan, melihat rekomendasi destinasi, serta mencari alternatif destinasi apabila terjadi perubahan rencana.

Diagram ini menjadi gambaran awal mengenai fitur yang harus disediakan oleh aplikasi.

## 2.2 Conceptual Class Diagram


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="758pt" height="404pt"
 viewBox="0.00 0.00 757.80 403.80" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 389.4)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-389.4 743.4,-389.4 743.4,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="364.5" y="-355" font-family="Arial" font-size="20.00">CONCEPTUAL CLASS DIAGRAM – TRAVENA</text>
<g id="node1" class="node">
<title>Wisatawan</title>
<path fill="#eff6ff" stroke="#2563eb" d="M417.5,-306.5C417.5,-306.5 498.5,-306.5 498.5,-306.5 504.5,-306.5 510.5,-312.5 510.5,-318.5 510.5,-318.5 510.5,-332.5 510.5,-332.5 510.5,-338.5 504.5,-344.5 498.5,-344.5 498.5,-344.5 417.5,-344.5 417.5,-344.5 411.5,-344.5 405.5,-338.5 405.5,-332.5 405.5,-332.5 405.5,-318.5 405.5,-318.5 405.5,-312.5 411.5,-306.5 417.5,-306.5"/>
<text text-anchor="middle" x="458" y="-332.5" font-family="Arial" font-size="10.00">Wisatawan</text>
<polyline fill="none" stroke="#2563eb" points="405.5,-325.5 510.5,-325.5 "/>
<text text-anchor="middle" x="458" y="-313.5" font-family="Arial" font-size="10.00">idWisatawan\nnama</text>
</g>
<g id="node2" class="node">
<title>Perjalanan</title>
<path fill="#eff6ff" stroke="#2563eb" d="M247.5,-212.5C247.5,-212.5 494.5,-212.5 494.5,-212.5 500.5,-212.5 506.5,-218.5 506.5,-224.5 506.5,-224.5 506.5,-238.5 506.5,-238.5 506.5,-244.5 500.5,-250.5 494.5,-250.5 494.5,-250.5 247.5,-250.5 247.5,-250.5 241.5,-250.5 235.5,-244.5 235.5,-238.5 235.5,-238.5 235.5,-224.5 235.5,-224.5 235.5,-218.5 241.5,-212.5 247.5,-212.5"/>
<text text-anchor="middle" x="371" y="-238.5" font-family="Arial" font-size="10.00">Perjalanan</text>
<polyline fill="none" stroke="#2563eb" points="235.5,-231.5 506.5,-231.5 "/>
<text text-anchor="middle" x="371" y="-219.5" font-family="Arial" font-size="10.00">idPerjalanan\nnama\ntanggalMulai\ntanggalSelesai\nlokasi</text>
</g>
<g id="edge1" class="edge">
<title>Wisatawan&#45;&gt;Perjalanan</title>
<path fill="none" stroke="black" d="M440.81,-306.32C427.82,-292.59 409.82,-273.55 395.35,-258.25"/>
<polygon fill="black" stroke="black" points="397.57,-255.5 388.15,-250.64 392.48,-260.31 397.57,-255.5"/>
<text text-anchor="middle" x="449.5" y="-274.8" font-family="Times,serif" font-size="14.00">1 &#160;&#160;&#160;&#160;&#160;0..*</text>
</g>
<g id="node7" class="node">
<title>Preferensi</title>
<path fill="#eff6ff" stroke="#2563eb" d="M502,-153.5C502,-153.5 588,-153.5 588,-153.5 594,-153.5 600,-159.5 600,-165.5 600,-165.5 600,-179.5 600,-179.5 600,-185.5 594,-191.5 588,-191.5 588,-191.5 502,-191.5 502,-191.5 496,-191.5 490,-185.5 490,-179.5 490,-179.5 490,-165.5 490,-165.5 490,-159.5 496,-153.5 502,-153.5"/>
<text text-anchor="middle" x="545" y="-179.5" font-family="Arial" font-size="10.00">Preferensi</text>
<polyline fill="none" stroke="#2563eb" points="490,-172.5 600,-172.5 "/>
<text text-anchor="middle" x="545" y="-160.5" font-family="Arial" font-size="10.00">kategori\nbatasHarga</text>
</g>
<g id="edge6" class="edge">
<title>Wisatawan&#45;&gt;Preferensi</title>
<path fill="none" stroke="black" d="M476.42,-306.29C489.78,-292.22 507.46,-271.72 519,-251 527.64,-235.49 534.05,-216.62 538.34,-201.39"/>
<polygon fill="black" stroke="black" points="541.78,-202.08 540.97,-191.51 535.01,-200.27 541.78,-202.08"/>
<text text-anchor="middle" x="528" y="-274.8" font-family="Times,serif" font-size="14.00">1 &#160;&#160;&#160;&#160;&#160;1</text>
</g>
<g id="node3" class="node">
<title>Kunjungan</title>
<path fill="#eff6ff" stroke="#2563eb" d="M273,-94.5C273,-94.5 483,-94.5 483,-94.5 489,-94.5 495,-100.5 495,-106.5 495,-106.5 495,-120.5 495,-120.5 495,-126.5 489,-132.5 483,-132.5 483,-132.5 273,-132.5 273,-132.5 267,-132.5 261,-126.5 261,-120.5 261,-120.5 261,-106.5 261,-106.5 261,-100.5 267,-94.5 273,-94.5"/>
<text text-anchor="middle" x="378" y="-120.5" font-family="Arial" font-size="10.00">Kunjungan</text>
<polyline fill="none" stroke="#2563eb" points="261,-113.5 495,-113.5 "/>
<text text-anchor="middle" x="378" y="-101.5" font-family="Arial" font-size="10.00">idKunjungan\ntanggal\nwaktuMulai\nwaktuSelesai</text>
</g>
<g id="edge2" class="edge">
<title>Perjalanan&#45;&gt;Kunjungan</title>
<path fill="none" stroke="black" d="M372.09,-212.38C373.21,-193.84 374.97,-164.78 376.27,-143.13"/>
<polygon fill="black" stroke="black" points="379.78,-143.07 376.89,-132.88 372.79,-142.65 379.78,-143.07"/>
<text text-anchor="middle" x="405.5" y="-168.8" font-family="Times,serif" font-size="14.00">1 &#160;&#160;&#160;&#160;&#160;0..*</text>
</g>
<g id="node5" class="node">
<title>Anggaran</title>
<path fill="#eff6ff" stroke="#2563eb" d="M12,-94.5C12,-94.5 224,-94.5 224,-94.5 230,-94.5 236,-100.5 236,-106.5 236,-106.5 236,-120.5 236,-120.5 236,-126.5 230,-132.5 224,-132.5 224,-132.5 12,-132.5 12,-132.5 6,-132.5 0,-126.5 0,-120.5 0,-120.5 0,-106.5 0,-106.5 0,-100.5 6,-94.5 12,-94.5"/>
<text text-anchor="middle" x="118" y="-120.5" font-family="Arial" font-size="10.00">Anggaran</text>
<polyline fill="none" stroke="#2563eb" points="0,-113.5 236,-113.5 "/>
<text text-anchor="middle" x="118" y="-101.5" font-family="Arial" font-size="10.00">batasAnggaran\ntotalBiaya\nsisaAnggaran\nstatus</text>
</g>
<g id="edge4" class="edge">
<title>Perjalanan&#45;&gt;Anggaran</title>
<path fill="none" stroke="black" d="M331.47,-212.38C287.04,-192 214.87,-158.91 166.92,-136.93"/>
<polygon fill="black" stroke="black" points="168.22,-133.68 157.67,-132.69 165.3,-140.04 168.22,-133.68"/>
<text text-anchor="middle" x="304" y="-168.8" font-family="Times,serif" font-size="14.00">1 &#160;&#160;&#160;&#160;&#160;1</text>
</g>
<g id="node4" class="node">
<title>Destinasi</title>
<path fill="#eff6ff" stroke="#2563eb" d="M382,-0.5C382,-0.5 586,-0.5 586,-0.5 592,-0.5 598,-6.5 598,-12.5 598,-12.5 598,-26.5 598,-26.5 598,-32.5 592,-38.5 586,-38.5 586,-38.5 382,-38.5 382,-38.5 376,-38.5 370,-32.5 370,-26.5 370,-26.5 370,-12.5 370,-12.5 370,-6.5 376,-0.5 382,-0.5"/>
<text text-anchor="middle" x="484" y="-26.5" font-family="Arial" font-size="10.00">Destinasi</text>
<polyline fill="none" stroke="#2563eb" points="370,-19.5 598,-19.5 "/>
<text text-anchor="middle" x="484" y="-7.5" font-family="Arial" font-size="10.00">idDestinasi\nnama\nkategori\nlokasi\nhargaTiket</text>
</g>
<g id="edge3" class="edge">
<title>Kunjungan&#45;&gt;Destinasi</title>
<path fill="none" stroke="black" d="M398.94,-94.32C415.06,-80.34 437.51,-60.85 455.3,-45.41"/>
<polygon fill="black" stroke="black" points="457.84,-47.84 463.1,-38.64 453.25,-42.55 457.84,-47.84"/>
<text text-anchor="middle" x="467.5" y="-62.8" font-family="Times,serif" font-size="14.00">0..* &#160;&#160;&#160;&#160;&#160;1</text>
</g>
<g id="node6" class="node">
<title>Pengeluaran</title>
<path fill="#eff6ff" stroke="#2563eb" d="M42,-0.5C42,-0.5 194,-0.5 194,-0.5 200,-0.5 206,-6.5 206,-12.5 206,-12.5 206,-26.5 206,-26.5 206,-32.5 200,-38.5 194,-38.5 194,-38.5 42,-38.5 42,-38.5 36,-38.5 30,-32.5 30,-26.5 30,-26.5 30,-12.5 30,-12.5 30,-6.5 36,-0.5 42,-0.5"/>
<text text-anchor="middle" x="118" y="-26.5" font-family="Arial" font-size="10.00">Pengeluaran</text>
<polyline fill="none" stroke="#2563eb" points="30,-19.5 206,-19.5 "/>
<text text-anchor="middle" x="118" y="-7.5" font-family="Arial" font-size="10.00">idPengeluaran\nketerangan\nnominal</text>
</g>
<g id="edge5" class="edge">
<title>Anggaran&#45;&gt;Pengeluaran</title>
<path fill="none" stroke="black" d="M118,-94.32C118,-81.35 118,-63.63 118,-48.81"/>
<polygon fill="black" stroke="black" points="121.5,-48.64 118,-38.64 114.5,-48.64 121.5,-48.64"/>
<text text-anchor="middle" x="148.5" y="-62.8" font-family="Times,serif" font-size="14.00">1 &#160;&#160;&#160;&#160;&#160;0..*</text>
</g>
<g id="edge7" class="edge">
<title>Preferensi&#45;&gt;Destinasi</title>
<path fill="none" stroke="black" stroke-dasharray="5,2" d="M539.17,-153.29C531.8,-130.8 518.31,-91.54 504,-59 502.38,-55.3 500.55,-51.47 498.69,-47.71"/>
<polygon fill="black" stroke="black" points="501.73,-45.98 494.06,-38.67 495.5,-49.17 501.73,-45.98"/>
<text text-anchor="middle" x="630" y="-109.8" font-family="Times,serif" font-size="14.00">menjadi dasar rekomendasi</text>
</g>
</g>
</svg>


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


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="1402pt" height="408pt"
 viewBox="0.00 0.00 1401.80 407.80" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 393.4)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-393.4 1387.4,-393.4 1387.4,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="686.5" y="-359" font-family="Arial" font-size="20.00">DESIGN CLASS DIAGRAM – TRAVENA</text>
<g id="clust1" class="cluster">
<title>cluster_model</title>
<polygon fill="white" stroke="#93c5fd" points="320,-147 320,-341 1365,-341 1365,-147 320,-147"/>
<text text-anchor="middle" x="842.5" y="-321" font-family="Arial" font-size="20.00">Model</text>
</g>
<g id="clust2" class="cluster">
<title>cluster_service</title>
<polygon fill="white" stroke="#86efac" points="8,-100 8,-294 303,-294 303,-100 8,-100"/>
<text text-anchor="middle" x="155.5" y="-274" font-family="Arial" font-size="20.00">Service</text>
</g>
<g id="clust3" class="cluster">
<title>cluster_repo</title>
<polygon fill="white" stroke="#c4b5fd" points="37.5,-8 37.5,-92 584,-92 584,-8 37.5,-8"/>
<text text-anchor="middle" x="310.75" y="-72" font-family="Arial" font-size="20.00">Repository</text>
</g>
<g id="node1" class="node">
<title>Trip</title>
<path fill="#f8fafc" stroke="#334155" d="M369.5,-159C369.5,-159 539.5,-159 539.5,-159 545.5,-159 551.5,-165 551.5,-171 551.5,-171 551.5,-183 551.5,-183 551.5,-189 545.5,-195 539.5,-195 539.5,-195 369.5,-195 369.5,-195 363.5,-195 357.5,-189 357.5,-183 357.5,-183 357.5,-171 357.5,-171 357.5,-165 363.5,-159 369.5,-159"/>
<text text-anchor="middle" x="372.5" y="-175.1" font-family="Arial" font-size="8.00">Trip</text>
<polyline fill="none" stroke="#334155" points="387.5,-159 387.5,-195 "/>
<polyline fill="none" stroke="#334155" points="387.5,-159 387.5,-195 "/>
<text text-anchor="middle" x="469.5" y="-175.1" font-family="Arial" font-size="8.00">+ addVisit(v): void\l+ removeVisit(v): void\l</text>
</g>
<g id="node2" class="node">
<title>Visit</title>
<path fill="#f8fafc" stroke="#334155" d="M638,-156C638,-156 981,-156 981,-156 987,-156 993,-162 993,-168 993,-168 993,-180 993,-180 993,-186 987,-192 981,-192 981,-192 638,-192 638,-192 632,-192 626,-186 626,-180 626,-180 626,-168 626,-168 626,-162 632,-156 638,-156"/>
<text text-anchor="middle" x="641.5" y="-172.1" font-family="Arial" font-size="8.00">Visit</text>
<polyline fill="none" stroke="#334155" points="657,-156 657,-192 "/>
<text text-anchor="middle" x="825" y="-172.1" font-family="Arial" font-size="8.00">&#45; destination: Destination\l&#45; date: LocalDate\l&#45; startTime: LocalTime\l&#45; endTime: LocalTime\l</text>
</g>
<g id="edge1" class="edge">
<title>Trip&#45;&gt;Visit</title>
<path fill="none" stroke="#475569" d="M551.96,-176.18C572.86,-176 595.67,-175.81 618.78,-175.61"/>
<polygon fill="#475569" stroke="#475569" points="618.98,-178.06 625.96,-175.55 618.94,-173.16 618.98,-178.06"/>
<text text-anchor="middle" x="603.5" y="-178.6" font-family="Arial" font-size="8.00">1 &#160;*</text>
</g>
<g id="node3" class="node">
<title>Destination</title>
<path fill="#f8fafc" stroke="#334155" d="M1050,-156C1050,-156 1345,-156 1345,-156 1351,-156 1357,-162 1357,-168 1357,-168 1357,-180 1357,-180 1357,-186 1351,-192 1345,-192 1345,-192 1050,-192 1050,-192 1044,-192 1038,-186 1038,-180 1038,-180 1038,-168 1038,-168 1038,-162 1044,-156 1050,-156"/>
<text text-anchor="middle" x="1066" y="-172.1" font-family="Arial" font-size="8.00">Destination</text>
<polyline fill="none" stroke="#334155" points="1094,-156 1094,-192 "/>
<text text-anchor="middle" x="1225.5" y="-172.1" font-family="Arial" font-size="8.00">&#45; name: String\l&#45; category: String\l&#45; location: String\l&#45; ticketPrice: long\l</text>
</g>
<g id="edge2" class="edge">
<title>Visit&#45;&gt;Destination</title>
<path fill="none" stroke="#475569" d="M993.04,-174C1005.6,-174 1018.21,-174 1030.67,-174"/>
<polygon fill="#475569" stroke="#475569" points="1030.99,-176.45 1037.99,-174 1030.99,-171.55 1030.99,-176.45"/>
<text text-anchor="middle" x="1015.5" y="-176.6" font-family="Arial" font-size="8.00">* &#160;1</text>
</g>
<g id="node4" class="node">
<title>Expense</title>
<path fill="#f8fafc" stroke="#334155" d="M340,-219C340,-219 569,-219 569,-219 575,-219 581,-225 581,-231 581,-231 581,-243 581,-243 581,-249 575,-255 569,-255 569,-255 340,-255 340,-255 334,-255 328,-249 328,-243 328,-243 328,-231 328,-231 328,-225 334,-219 340,-219"/>
<text text-anchor="middle" x="371.5" y="-235.1" font-family="Arial" font-size="8.00">«abstract» Expense</text>
<polyline fill="none" stroke="#334155" points="415,-219 415,-255 "/>
<text text-anchor="middle" x="459.5" y="-235.1" font-family="Arial" font-size="8.00">&#45; description: String\l</text>
<polyline fill="none" stroke="#334155" points="504,-219 504,-255 "/>
<text text-anchor="middle" x="542.5" y="-235.1" font-family="Arial" font-size="8.00">+ totalIdr(): long\l</text>
</g>
<g id="node5" class="node">
<title>FixedExpense</title>
<path fill="#f8fafc" stroke="#334155" d="M713.5,-211C713.5,-211 905.5,-211 905.5,-211 911.5,-211 917.5,-217 917.5,-223 917.5,-223 917.5,-235 917.5,-235 917.5,-241 911.5,-247 905.5,-247 905.5,-247 713.5,-247 713.5,-247 707.5,-247 701.5,-241 701.5,-235 701.5,-235 701.5,-223 701.5,-223 701.5,-217 707.5,-211 713.5,-211"/>
<text text-anchor="middle" x="735" y="-227.1" font-family="Arial" font-size="8.00">FixedExpense</text>
<polyline fill="none" stroke="#334155" points="768.5,-211 768.5,-247 "/>
<text text-anchor="middle" x="804.5" y="-227.1" font-family="Arial" font-size="8.00">&#45; amount: long\l</text>
<polyline fill="none" stroke="#334155" points="840.5,-211 840.5,-247 "/>
<text text-anchor="middle" x="879" y="-227.1" font-family="Arial" font-size="8.00">+ totalIdr(): long\l</text>
</g>
<g id="edge3" class="edge">
<title>Expense&#45;&gt;FixedExpense</title>
<path fill="none" stroke="#475569" d="M581.45,-234.15C618.2,-233.31 658.15,-232.41 694.14,-231.59"/>
<polygon fill="none" stroke="#475569" points="694.34,-234.04 701.29,-231.43 694.23,-229.14 694.34,-234.04"/>
</g>
<g id="node6" class="node">
<title>UnitExpense</title>
<path fill="#f8fafc" stroke="#334155" d="M696,-266C696,-266 923,-266 923,-266 929,-266 935,-272 935,-278 935,-278 935,-290 935,-290 935,-296 929,-302 923,-302 923,-302 696,-302 696,-302 690,-302 684,-296 684,-290 684,-290 684,-278 684,-278 684,-272 690,-266 696,-266"/>
<text text-anchor="middle" x="715" y="-282.1" font-family="Arial" font-size="8.00">UnitExpense</text>
<polyline fill="none" stroke="#334155" points="746,-266 746,-302 "/>
<text text-anchor="middle" x="802" y="-282.1" font-family="Arial" font-size="8.00">&#45; price: long\l&#45; quantity: int\l</text>
<polyline fill="none" stroke="#334155" points="858,-266 858,-302 "/>
<text text-anchor="middle" x="896.5" y="-282.1" font-family="Arial" font-size="8.00">+ totalIdr(): long\l</text>
</g>
<g id="edge4" class="edge">
<title>Expense&#45;&gt;UnitExpense</title>
<path fill="none" stroke="#475569" d="M581.45,-253.77C612.37,-257.89 645.56,-262.31 676.75,-266.46"/>
<polygon fill="none" stroke="#475569" points="676.53,-268.9 683.79,-267.4 677.17,-264.04 676.53,-268.9"/>
</g>
<g id="node7" class="node">
<title>ItineraryService</title>
<path fill="#f8fafc" stroke="#334155" d="M28,-164C28,-164 283,-164 283,-164 289,-164 295,-170 295,-176 295,-176 295,-188 295,-188 295,-194 289,-200 283,-200 283,-200 28,-200 28,-200 22,-200 16,-194 16,-188 16,-188 16,-176 16,-176 16,-170 22,-164 28,-164"/>
<text text-anchor="middle" x="52" y="-180.1" font-family="Arial" font-size="8.00">ItineraryService</text>
<polyline fill="none" stroke="#334155" points="88,-164 88,-200 "/>
<text text-anchor="middle" x="191.5" y="-180.1" font-family="Arial" font-size="8.00">+ addVisit(trip, visit): Result\l+ validateVisit(): boolean\l</text>
</g>
<g id="edge6" class="edge">
<title>ItineraryService&#45;&gt;Trip</title>
<path fill="none" stroke="#475569" stroke-dasharray="5,2" d="M295,-179.67C313.56,-179.36 332.32,-179.04 350.13,-178.74"/>
<polygon fill="#475569" stroke="#475569" points="350.22,-181.19 357.17,-178.62 350.13,-176.29 350.22,-181.19"/>
</g>
<g id="node10" class="node">
<title>TripRepository</title>
<path fill="#f8fafc" stroke="#334155" d="M345,-17C345,-17 564,-17 564,-17 570,-17 576,-23 576,-29 576,-29 576,-41 576,-41 576,-47 570,-53 564,-53 564,-53 345,-53 345,-53 339,-53 333,-47 333,-41 333,-41 333,-29 333,-29 333,-23 339,-17 345,-17"/>
<text text-anchor="middle" x="388" y="-33.1" font-family="Arial" font-size="8.00">«interface» TripRepository</text>
<polyline fill="none" stroke="#334155" points="443,-17 443,-53 "/>
<text text-anchor="middle" x="509.5" y="-33.1" font-family="Arial" font-size="8.00">+ save(trip): void\l+ find(id): Trip\l</text>
</g>
<g id="edge7" class="edge">
<title>ItineraryService&#45;&gt;TripRepository</title>
<path fill="none" stroke="#475569" stroke-dasharray="5,2" d="M276.72,-163.98C285.78,-161.12 294.64,-157.82 303,-154 316.75,-147.71 386.7,-90.48 426.22,-57.73"/>
<polygon fill="#475569" stroke="#475569" points="427.99,-59.44 431.82,-53.09 424.87,-55.67 427.99,-59.44"/>
</g>
<g id="node8" class="node">
<title>BudgetService</title>
<path fill="#f8fafc" stroke="#334155" d="M63.5,-219C63.5,-219 247.5,-219 247.5,-219 253.5,-219 259.5,-225 259.5,-231 259.5,-231 259.5,-243 259.5,-243 259.5,-249 253.5,-255 247.5,-255 247.5,-255 63.5,-255 63.5,-255 57.5,-255 51.5,-249 51.5,-243 51.5,-243 51.5,-231 51.5,-231 51.5,-225 57.5,-219 63.5,-219"/>
<text text-anchor="middle" x="85.5" y="-235.1" font-family="Arial" font-size="8.00">BudgetService</text>
<polyline fill="none" stroke="#334155" points="119.5,-219 119.5,-255 "/>
<text text-anchor="middle" x="189.5" y="-235.1" font-family="Arial" font-size="8.00">+ calculate(trip): BudgetSummary\l</text>
</g>
<g id="edge8" class="edge">
<title>BudgetService&#45;&gt;Expense</title>
<path fill="none" stroke="#475569" stroke-dasharray="5,2" d="M259.54,-237C279.25,-237 300.14,-237 320.63,-237"/>
<polygon fill="#475569" stroke="#475569" points="320.86,-239.45 327.86,-237 320.86,-234.55 320.86,-239.45"/>
</g>
<g id="node9" class="node">
<title>RecommendationService</title>
<path fill="#f8fafc" stroke="#334155" d="M114.5,-109C114.5,-109 196.5,-109 196.5,-109 202.5,-109 208.5,-115 208.5,-121 208.5,-121 208.5,-133 208.5,-133 208.5,-139 202.5,-145 196.5,-145 196.5,-145 114.5,-145 114.5,-145 108.5,-145 102.5,-139 102.5,-133 102.5,-133 102.5,-121 102.5,-121 102.5,-115 108.5,-109 114.5,-109"/>
<text text-anchor="middle" x="155.5" y="-125.1" font-family="Arial" font-size="8.00">RecommendationService</text>
<polyline fill="none" stroke="#334155" points="208.5,-109 208.5,-145 "/>
</g>
<g id="edge9" class="edge">
<title>RecommendationService&#45;&gt;Destination</title>
<path fill="none" stroke="#475569" stroke-dasharray="5,2" d="M208.97,-126.12C340.94,-124.35 697.24,-122.37 993,-146 1019.68,-148.13 1048.2,-151.42 1075.2,-155"/>
<polygon fill="#475569" stroke="#475569" points="1075.13,-157.47 1082.4,-155.97 1075.78,-152.61 1075.13,-157.47"/>
</g>
<g id="node11" class="node">
<title>LocalTripRepository</title>
<path fill="#f8fafc" stroke="#334155" d="M57.5,-17C57.5,-17 253.5,-17 253.5,-17 259.5,-17 265.5,-23 265.5,-29 265.5,-29 265.5,-41 265.5,-41 265.5,-47 259.5,-53 253.5,-53 253.5,-53 57.5,-53 57.5,-53 51.5,-53 45.5,-47 45.5,-41 45.5,-41 45.5,-29 45.5,-29 45.5,-23 51.5,-17 57.5,-17"/>
<text text-anchor="middle" x="89" y="-33.1" font-family="Arial" font-size="8.00">LocalTripRepository</text>
<polyline fill="none" stroke="#334155" points="132.5,-17 132.5,-53 "/>
<text text-anchor="middle" x="199" y="-33.1" font-family="Arial" font-size="8.00">+ save(trip): void\l+ find(id): Trip\l</text>
</g>
<g id="edge5" class="edge">
<title>LocalTripRepository&#45;&gt;TripRepository</title>
<path fill="none" stroke="#475569" stroke-dasharray="5,2" d="M265.83,-35C285.36,-35 305.86,-35 325.85,-35"/>
<polygon fill="none" stroke="#475569" points="325.9,-37.45 332.9,-35 325.9,-32.55 325.9,-37.45"/>
</g>
</g>
</svg>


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


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="517pt" height="571pt"
 viewBox="0.00 0.00 516.80 570.80" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 556.4)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-556.4 502.4,-556.4 502.4,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="244" y="-523.6" font-family="Arial" font-size="18.00">ACTIVITY – VALIDASI DAN PENAMBAHAN KUNJUNGAN</text>
<g id="node1" class="node">
<title>start</title>
<ellipse fill="#111827" stroke="#111827" cx="320" cy="-507.5" rx="6.5" ry="6.5"/>
</g>
<g id="node2" class="node">
<title>input</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="407,-474 233,-474 233,-438 407,-438 407,-474"/>
<text text-anchor="middle" x="320" y="-459" font-family="Arial" font-size="10.00">Wisatawan memasukkan destinasi,</text>
<text text-anchor="middle" x="320" y="-448" font-family="Arial" font-size="10.00">tanggal, waktu mulai, dan selesai</text>
</g>
<g id="edge1" class="edge">
<title>start&#45;&gt;input</title>
<path fill="none" stroke="#475569" d="M320,-500.82C320,-496.66 320,-490.66 320,-484.44"/>
<polygon fill="#475569" stroke="#475569" points="323.5,-484.04 320,-474.04 316.5,-484.04 323.5,-484.04"/>
</g>
<g id="node3" class="node">
<title>range</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="245,-411 128,-377 245,-343 362,-377 245,-411"/>
<text text-anchor="middle" x="245" y="-380" font-family="Arial" font-size="10.00">Tanggal dalam rentang</text>
<text text-anchor="middle" x="245" y="-369" font-family="Arial" font-size="10.00">perjalanan?</text>
</g>
<g id="edge2" class="edge">
<title>input&#45;&gt;range</title>
<path fill="none" stroke="#475569" d="M303.36,-437.91C295.66,-430.01 286.25,-420.35 277.24,-411.1"/>
<polygon fill="#475569" stroke="#475569" points="279.64,-408.55 270.15,-403.82 274.62,-413.43 279.64,-408.55"/>
</g>
<g id="node4" class="node">
<title>time</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="216,-307 132,-273 216,-239 300,-273 216,-307"/>
<text text-anchor="middle" x="216" y="-276" font-family="Arial" font-size="10.00">Waktu mulai &lt;</text>
<text text-anchor="middle" x="216" y="-265" font-family="Arial" font-size="10.00">waktu selesai?</text>
</g>
<g id="edge3" class="edge">
<title>range&#45;&gt;time</title>
<path fill="none" stroke="#475569" d="M236.3,-345.4C233.47,-335.44 230.28,-324.23 227.29,-313.7"/>
<polygon fill="#475569" stroke="#475569" points="230.6,-312.54 224.5,-303.88 223.86,-314.46 230.6,-312.54"/>
<text text-anchor="middle" x="236.5" y="-322.8" font-family="Arial" font-size="9.00">Ya</text>
</g>
<g id="node6" class="node">
<title>error</title>
<polygon fill="#fee2e2" stroke="#dc2626" points="361.5,-99 222.5,-99 222.5,-63 361.5,-63 361.5,-99"/>
<text text-anchor="middle" x="292" y="-78.5" font-family="Arial" font-size="10.00">Tampilkan pesan kesalahan</text>
</g>
<g id="edge4" class="edge">
<title>range&#45;&gt;error</title>
<path fill="none" stroke="#475569" d="M276.9,-352.05C290.1,-340.14 303.96,-324.54 311,-307 338.03,-239.64 316.02,-152.02 301.77,-108.68"/>
<polygon fill="#475569" stroke="#475569" points="305.06,-107.48 298.52,-99.14 298.43,-109.74 305.06,-107.48"/>
<text text-anchor="middle" x="334.5" y="-218.8" font-family="Arial" font-size="9.00">Tidak</text>
</g>
<g id="node5" class="node">
<title>clash</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="142,-203 51,-169 142,-135 233,-169 142,-203"/>
<text text-anchor="middle" x="142" y="-172" font-family="Arial" font-size="10.00">Ada jadwal yang</text>
<text text-anchor="middle" x="142" y="-161" font-family="Arial" font-size="10.00">bertabrakan?</text>
</g>
<g id="edge5" class="edge">
<title>time&#45;&gt;clash</title>
<path fill="none" stroke="#475569" d="M197.33,-246.26C188.11,-233.55 176.86,-218.05 166.92,-204.34"/>
<polygon fill="#475569" stroke="#475569" points="169.63,-202.12 160.92,-196.09 163.96,-206.24 169.63,-202.12"/>
<text text-anchor="middle" x="186.5" y="-218.8" font-family="Arial" font-size="9.00">Ya</text>
</g>
<g id="edge6" class="edge">
<title>time&#45;&gt;error</title>
<path fill="none" stroke="#475569" d="M227.63,-243.49C232.68,-231.06 238.66,-216.32 244,-203 257.02,-170.56 271.83,-133.14 281.51,-108.61"/>
<polygon fill="#475569" stroke="#475569" points="284.79,-109.84 285.21,-99.25 278.28,-107.27 284.79,-109.84"/>
<text text-anchor="middle" x="281.5" y="-166.8" font-family="Arial" font-size="9.00">Tidak</text>
</g>
<g id="edge7" class="edge">
<title>clash&#45;&gt;error</title>
<path fill="none" stroke="#475569" d="M177.17,-147.84C200.05,-134.72 229.9,-117.6 253.43,-104.11"/>
<polygon fill="#475569" stroke="#475569" points="255.18,-107.15 262.11,-99.14 251.69,-101.07 255.18,-107.15"/>
<text text-anchor="middle" x="244.5" y="-114.8" font-family="Arial" font-size="9.00">Ya</text>
</g>
<g id="node8" class="node">
<title>add</title>
<polygon fill="#dcfce7" stroke="#16a34a" points="200,-99 52,-99 52,-63 200,-63 200,-99"/>
<text text-anchor="middle" x="126" y="-78.5" font-family="Arial" font-size="10.00">Tambahkan kunjungan ke Trip</text>
</g>
<g id="edge8" class="edge">
<title>clash&#45;&gt;add</title>
<path fill="none" stroke="#475569" d="M136.22,-136.95C134.54,-127.92 132.72,-118.13 131.09,-109.34"/>
<polygon fill="#475569" stroke="#475569" points="134.48,-108.44 129.21,-99.25 127.6,-109.72 134.48,-108.44"/>
<text text-anchor="middle" x="145.5" y="-114.8" font-family="Arial" font-size="9.00">Tidak</text>
</g>
<g id="node7" class="node">
<title>fix</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="437,-36 289,-36 289,0 437,0 437,-36"/>
<text text-anchor="middle" x="363" y="-15.5" font-family="Arial" font-size="10.00">Wisatawan memperbaiki data</text>
</g>
<g id="edge9" class="edge">
<title>error&#45;&gt;fix</title>
<path fill="none" stroke="#475569" d="M312.16,-62.68C319.26,-56.58 327.38,-49.6 335.02,-43.04"/>
<polygon fill="#475569" stroke="#475569" points="337.74,-45.32 343.04,-36.15 333.17,-40.01 337.74,-45.32"/>
</g>
<g id="edge10" class="edge">
<title>fix&#45;&gt;input</title>
<path fill="none" stroke="#475569" d="M378.15,-36.11C386.82,-47.67 396,-63.75 396,-80 396,-378 396,-378 396,-378 396,-400.44 379.45,-418.7 361.8,-431.8"/>
<polygon fill="#475569" stroke="#475569" points="359.34,-429.24 353.11,-437.81 363.33,-435 359.34,-429.24"/>
</g>
<g id="node9" class="node">
<title>end</title>
<ellipse fill="#111827" stroke="#111827" cx="126" cy="-18" rx="7" ry="7"/>
<ellipse fill="none" stroke="#111827" cx="126" cy="-18" rx="11" ry="11"/>
</g>
<g id="edge11" class="edge">
<title>add&#45;&gt;end</title>
<path fill="none" stroke="#475569" d="M126,-62.68C126,-55.39 126,-46.86 126,-39.28"/>
<polygon fill="#475569" stroke="#475569" points="129.5,-39.11 126,-29.11 122.5,-39.11 129.5,-39.11"/>
</g>
</g>
</svg>


**Penjelasan:**

Activity Diagram ini menggambarkan proses penambahan jadwal kunjungan pada suatu perjalanan. Proses dimulai ketika wisatawan memasukkan destinasi, tanggal, waktu mulai, dan waktu selesai.

Sistem kemudian melakukan validasi untuk memastikan tanggal kunjungan masih berada dalam rentang tanggal perjalanan dan waktu mulai lebih awal daripada waktu selesai. Setelah itu, sistem memeriksa apakah terdapat jadwal lain yang bertabrakan pada hari yang sama.

Jika data tidak memenuhi ketentuan, sistem menampilkan pesan kesalahan dan wisatawan dapat memperbaiki data. Jika seluruh validasi berhasil, kunjungan ditambahkan ke dalam data perjalanan.

## 3.3 Activity Diagram – Pencarian Alternatif Destinasi


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="464pt" height="520pt"
 viewBox="0.00 0.00 463.80 519.80" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 505.4)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-505.4 449.4,-505.4 449.4,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="217.5" y="-472.6" font-family="Arial" font-size="18.00">ACTIVITY – PENCARIAN ALTERNATIF DESTINASI</text>
<g id="node1" class="node">
<title>start</title>
<ellipse fill="#111827" stroke="#111827" cx="216" cy="-456.5" rx="6.5" ry="6.5"/>
</g>
<g id="node2" class="node">
<title>choose</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="291.5,-421 140.5,-421 140.5,-385 291.5,-385 291.5,-421"/>
<text text-anchor="middle" x="216" y="-406" font-family="Arial" font-size="10.00">Wisatawan memilih kunjungan</text>
<text text-anchor="middle" x="216" y="-395" font-family="Arial" font-size="10.00">yang ingin diganti</text>
</g>
<g id="edge1" class="edge">
<title>start&#45;&gt;choose</title>
<path fill="none" stroke="#475569" d="M216,-449.99C216,-445.39 216,-438.45 216,-431.36"/>
<polygon fill="#475569" stroke="#475569" points="219.5,-431.1 216,-421.1 212.5,-431.1 219.5,-431.1"/>
</g>
<g id="node3" class="node">
<title>pref</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="280,-356 152,-356 152,-320 280,-320 280,-356"/>
<text text-anchor="middle" x="216" y="-341" font-family="Arial" font-size="10.00">Menentukan kategori dan</text>
<text text-anchor="middle" x="216" y="-330" font-family="Arial" font-size="10.00">batas harga tiket</text>
</g>
<g id="edge2" class="edge">
<title>choose&#45;&gt;pref</title>
<path fill="none" stroke="#475569" d="M216,-384.78C216,-379.09 216,-372.61 216,-366.34"/>
<polygon fill="#475569" stroke="#475569" points="219.5,-366.19 216,-356.19 212.5,-366.19 219.5,-366.19"/>
</g>
<g id="node4" class="node">
<title>filter</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="284.5,-291 147.5,-291 147.5,-255 284.5,-255 284.5,-291"/>
<text text-anchor="middle" x="216" y="-276" font-family="Arial" font-size="10.00">Saring katalog berdasarkan</text>
<text text-anchor="middle" x="216" y="-265" font-family="Arial" font-size="10.00">kategori dan batas harga</text>
</g>
<g id="edge3" class="edge">
<title>pref&#45;&gt;filter</title>
<path fill="none" stroke="#475569" d="M216,-319.78C216,-314.09 216,-307.61 216,-301.34"/>
<polygon fill="#475569" stroke="#475569" points="219.5,-301.19 216,-291.19 212.5,-301.19 219.5,-301.19"/>
</g>
<g id="node5" class="node">
<title>exclude</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="282.5,-226 149.5,-226 149.5,-190 282.5,-190 282.5,-226"/>
<text text-anchor="middle" x="216" y="-211" font-family="Arial" font-size="10.00">Kecualikan destinasi yang</text>
<text text-anchor="middle" x="216" y="-200" font-family="Arial" font-size="10.00">sudah ada di jadwal</text>
</g>
<g id="edge4" class="edge">
<title>filter&#45;&gt;exclude</title>
<path fill="none" stroke="#475569" d="M216,-254.78C216,-249.09 216,-242.61 216,-236.34"/>
<polygon fill="#475569" stroke="#475569" points="219.5,-236.19 216,-226.19 212.5,-236.19 219.5,-236.19"/>
</g>
<g id="node6" class="node">
<title>found</title>
<polygon fill="#eff6ff" stroke="#2563eb" points="216,-161 113.95,-143 216,-125 318.05,-143 216,-161"/>
<text text-anchor="middle" x="216" y="-140.5" font-family="Arial" font-size="10.00">Alternatif ditemukan?</text>
</g>
<g id="edge5" class="edge">
<title>exclude&#45;&gt;found</title>
<path fill="none" stroke="#475569" d="M216,-189.78C216,-184.09 216,-177.61 216,-171.34"/>
<polygon fill="#475569" stroke="#475569" points="219.5,-171.19 216,-161.19 212.5,-171.19 219.5,-171.19"/>
</g>
<g id="node7" class="node">
<title>show</title>
<polygon fill="#dcfce7" stroke="#16a34a" points="203.5,-87 86.5,-87 86.5,-51 203.5,-51 203.5,-87"/>
<text text-anchor="middle" x="145" y="-72" font-family="Arial" font-size="10.00">Urutkan dan tampilkan</text>
<text text-anchor="middle" x="145" y="-61" font-family="Arial" font-size="10.00">daftar alternatif</text>
</g>
<g id="edge6" class="edge">
<title>found&#45;&gt;show</title>
<path fill="none" stroke="#475569" d="M201.63,-127.43C192.28,-117.95 179.86,-105.35 169.03,-94.37"/>
<polygon fill="#475569" stroke="#475569" points="171.36,-91.74 161.84,-87.08 166.37,-96.66 171.36,-91.74"/>
<text text-anchor="middle" x="190.5" y="-103.8" font-family="Arial" font-size="9.00">Ya</text>
</g>
<g id="node8" class="node">
<title>none</title>
<polygon fill="#fee2e2" stroke="#dc2626" points="348.5,-87 225.5,-87 225.5,-51 348.5,-51 348.5,-87"/>
<text text-anchor="middle" x="287" y="-72" font-family="Arial" font-size="10.00">Tampilkan informasi</text>
<text text-anchor="middle" x="287" y="-61" font-family="Arial" font-size="10.00">alternatif belum tersedia</text>
</g>
<g id="edge7" class="edge">
<title>found&#45;&gt;none</title>
<path fill="none" stroke="#475569" d="M230.37,-127.43C239.72,-117.95 252.14,-105.35 262.97,-94.37"/>
<polygon fill="#475569" stroke="#475569" points="265.63,-96.66 270.16,-87.08 260.64,-91.74 265.63,-96.66"/>
<text text-anchor="middle" x="266.5" y="-103.8" font-family="Arial" font-size="9.00">Tidak</text>
</g>
<g id="node9" class="node">
<title>end</title>
<ellipse fill="#111827" stroke="#111827" cx="215" cy="-11" rx="7" ry="7"/>
<ellipse fill="none" stroke="#111827" cx="215" cy="-11" rx="11" ry="11"/>
</g>
<g id="edge8" class="edge">
<title>show&#45;&gt;end</title>
<path fill="none" stroke="#475569" d="M166.38,-50.89C176.85,-42.52 189.24,-32.61 198.89,-24.89"/>
<polygon fill="#475569" stroke="#475569" points="201.23,-27.5 206.85,-18.52 196.86,-22.03 201.23,-27.5"/>
</g>
<g id="edge9" class="edge">
<title>none&#45;&gt;end</title>
<path fill="none" stroke="#475569" d="M265.01,-50.89C254.24,-42.52 241.5,-32.61 231.57,-24.89"/>
<polygon fill="#475569" stroke="#475569" points="233.42,-21.89 223.38,-18.52 229.12,-27.42 233.42,-21.89"/>
</g>
</g>
</svg>


**Penjelasan:**

Activity Diagram ini menggambarkan proses pencarian alternatif destinasi ketika wisatawan ingin mengganti suatu kunjungan. Wisatawan memilih kunjungan yang terganggu, kemudian menentukan kategori destinasi dan batas harga tiket.

Sistem melakukan penyaringan berdasarkan kategori dan batas harga yang telah ditentukan. Destinasi yang sudah terdapat dalam jadwal perjalanan juga dikecualikan agar tidak muncul sebagai alternatif.

Jika ditemukan destinasi yang sesuai, sistem menampilkan daftar alternatif yang telah diurutkan. Jika tidak ditemukan, sistem menampilkan informasi bahwa alternatif destinasi belum tersedia.

---

# 4. Sequence Diagram

Sequence Diagram digunakan untuk menggambarkan urutan komunikasi antara aktor, antarmuka, service, dan objek lain ketika suatu fitur dijalankan.

## 4.1 Sequence Diagram – Tambah dan Simpan Kunjungan


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="840pt" height="93pt"
 viewBox="0.00 0.00 840.30 92.80" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 78.4)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-78.4 825.9,-78.4 825.9,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="405.75" y="-45.6" font-family="Arial" font-size="18.00">SEQUENCE – TAMBAH DAN SIMPAN KUNJUNGAN</text>
<g id="node1" class="node">
<title>w</title>
<path fill="#eff6ff" stroke="#2563eb" d="M50,-36C50,-36 12,-36 12,-36 6,-36 0,-30 0,-24 0,-24 0,-12 0,-12 0,-6 6,0 12,0 12,0 50,0 50,0 56,0 62,-6 62,-12 62,-12 62,-24 62,-24 62,-30 56,-36 50,-36"/>
<text text-anchor="middle" x="31" y="-15.8" font-family="Arial" font-size="9.00">Wisatawan</text>
</g>
<g id="node2" class="node">
<title>ui</title>
<path fill="#eff6ff" stroke="#2563eb" d="M222,-36C222,-36 170,-36 170,-36 164,-36 158,-30 158,-24 158,-24 158,-12 158,-12 158,-6 164,0 170,0 170,0 222,0 222,0 228,0 234,-6 234,-12 234,-12 234,-24 234,-24 234,-30 228,-36 222,-36"/>
<text text-anchor="middle" x="196" y="-15.8" font-family="Arial" font-size="9.00">Itinerary Panel</text>
</g>
<g id="edge1" class="edge">
<title>w&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M62.04,-18C86.12,-18 119.96,-18 147.6,-18"/>
<polygon fill="#475569" stroke="#475569" points="147.85,-21.5 157.85,-18 147.85,-14.5 147.85,-21.5"/>
<text text-anchor="middle" x="110" y="-23.6" font-family="Arial" font-size="8.00">1. Isi data kunjungan</text>
</g>
<g id="edge9" class="edge">
<title>ui&#45;&gt;w</title>
<path fill="none" stroke="#475569" d="M157.76,-8.49C152.33,-7.46 146.8,-6.58 141.5,-6 113.66,-2.97 106.29,-2.54 78.5,-6 76.42,-6.26 74.31,-6.58 72.18,-6.94"/>
<polygon fill="#475569" stroke="#475569" points="71.33,-3.54 62.22,-8.95 72.71,-10.41 71.33,-3.54"/>
<text text-anchor="middle" x="110" y="-8.6" font-family="Arial" font-size="8.00">9. Tampilkan hasil</text>
</g>
<g id="node3" class="node">
<title>svc</title>
<path fill="#eff6ff" stroke="#2563eb" d="M406,-36C406,-36 350,-36 350,-36 344,-36 338,-30 338,-24 338,-24 338,-12 338,-12 338,-6 344,0 350,0 350,0 406,0 406,0 412,0 418,-6 418,-12 418,-12 418,-24 418,-24 418,-30 412,-36 406,-36"/>
<text text-anchor="middle" x="378" y="-15.8" font-family="Arial" font-size="9.00">ItineraryService</text>
</g>
<g id="edge2" class="edge">
<title>ui&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M234.24,-9.24C241.59,-7.89 249.25,-6.71 256.5,-6 282.6,-3.44 289.4,-3.52 315.5,-6 319.47,-6.38 323.56,-6.89 327.67,-7.48"/>
<polygon fill="#475569" stroke="#475569" points="327.39,-10.98 337.82,-9.12 328.5,-4.07 327.39,-10.98"/>
<text text-anchor="middle" x="286" y="-8.6" font-family="Arial" font-size="8.00">2. addVisit(data)</text>
</g>
<g id="edge8" class="edge">
<title>svc&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M337.69,-18C310.18,-18 273.61,-18 244.51,-18"/>
<polygon fill="#475569" stroke="#475569" points="244.15,-14.5 234.15,-18 244.15,-21.5 244.15,-14.5"/>
<text text-anchor="middle" x="286" y="-23.6" font-family="Arial" font-size="8.00">8. sukses / pesan error</text>
</g>
<g id="edge3" class="edge">
<title>svc&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M418.25,-24.74C430.46,-24.57 440,-22.32 440,-18 440,-14.96 435.28,-12.95 428.24,-11.96"/>
<polygon fill="#475569" stroke="#475569" points="428.47,-8.47 418.25,-11.26 427.98,-15.45 428.47,-8.47"/>
<text text-anchor="middle" x="486" y="-20.6" font-family="Arial" font-size="8.00">3. Validasi tanggal, waktu,</text>
<text text-anchor="middle" x="486" y="-11.6" font-family="Arial" font-size="8.00">dan bentrok jadwal</text>
</g>
<g id="node4" class="node">
<title>trip</title>
<path fill="#eff6ff" stroke="#2563eb" d="M648,-36C648,-36 618,-36 618,-36 612,-36 606,-30 606,-24 606,-24 606,-12 606,-12 606,-6 612,0 618,0 618,0 648,0 648,0 654,0 660,-6 660,-12 660,-12 660,-24 660,-24 660,-30 654,-36 648,-36"/>
<text text-anchor="middle" x="633" y="-15.8" font-family="Arial" font-size="9.00">Trip</text>
</g>
<g id="edge4" class="edge">
<title>svc&#45;&gt;trip</title>
<path fill="none" stroke="#475569" stroke-dasharray="5,2" d="M418.12,-18C466.76,-18 548.08,-18 595.51,-18"/>
<polygon fill="#475569" stroke="#475569" points="595.66,-21.5 605.66,-18 595.66,-14.5 595.66,-21.5"/>
<text text-anchor="middle" x="512" y="-23.6" font-family="Arial" font-size="8.00">4. addVisit(visit)</text>
</g>
<g id="edge7" class="edge">
<title>trip&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M605.87,-14.16C583.96,-11.26 552.32,-7.53 524.5,-6 492.39,-4.23 456.39,-7.11 428.11,-10.49"/>
<polygon fill="#475569" stroke="#475569" points="427.55,-7.03 418.07,-11.75 428.42,-13.98 427.55,-7.03"/>
<text text-anchor="middle" x="512" y="-8.6" font-family="Arial" font-size="8.00">7. hasil</text>
</g>
<g id="node5" class="node">
<title>repo</title>
<path fill="#eff6ff" stroke="#2563eb" d="M799.5,-36C799.5,-36 746.5,-36 746.5,-36 740.5,-36 734.5,-30 734.5,-24 734.5,-24 734.5,-12 734.5,-12 734.5,-6 740.5,0 746.5,0 746.5,0 799.5,0 799.5,0 805.5,0 811.5,-6 811.5,-12 811.5,-12 811.5,-24 811.5,-24 811.5,-30 805.5,-36 799.5,-36"/>
<text text-anchor="middle" x="773" y="-15.8" font-family="Arial" font-size="9.00">TripRepository</text>
</g>
<g id="edge5" class="edge">
<title>trip&#45;&gt;repo</title>
<path fill="none" stroke="#475569" d="M660.36,-9.13C665.43,-7.83 670.71,-6.69 675.75,-6 694.68,-3.39 699.75,-3.92 718.75,-6 720.5,-6.19 722.27,-6.42 724.06,-6.67"/>
<polygon fill="#475569" stroke="#475569" points="723.91,-10.19 734.35,-8.38 725.06,-3.29 723.91,-10.19"/>
<text text-anchor="middle" x="697.25" y="-8.6" font-family="Arial" font-size="8.00">5. save(trip)</text>
</g>
<g id="edge6" class="edge">
<title>repo&#45;&gt;trip</title>
<path fill="none" stroke="#475569" d="M734.36,-18C714.44,-18 690.25,-18 670.49,-18"/>
<polygon fill="#475569" stroke="#475569" points="670.33,-14.5 660.33,-18 670.33,-21.5 670.33,-14.5"/>
<text text-anchor="middle" x="697.25" y="-23.6" font-family="Arial" font-size="8.00">6. hasil simpan</text>
</g>
</g>
</svg>


**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan menambahkan jadwal kunjungan. Wisatawan mengisi data melalui Itinerary Panel, kemudian sistem meneruskan data ke ItineraryService untuk diperiksa.

ItineraryService melakukan validasi terhadap tanggal dan waktu kunjungan. Apabila data valid dan tidak terjadi bentrok jadwal, data kunjungan ditambahkan ke dalam Trip. Setelah itu, TripRepository digunakan untuk menyimpan perubahan perjalanan.

Jika validasi gagal, sistem mengembalikan informasi kesalahan dan menampilkannya kepada wisatawan.

## 4.2 Sequence Diagram – Hitung Anggaran


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="769pt" height="132pt"
 viewBox="0.00 0.00 769.30 131.80" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 117.4)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-117.4 754.9,-117.4 754.9,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="370.25" y="-84.6" font-family="Arial" font-size="18.00">SEQUENCE – HITUNG ANGGARAN</text>
<g id="node1" class="node">
<title>w</title>
<path fill="#eff6ff" stroke="#2563eb" d="M50,-36C50,-36 12,-36 12,-36 6,-36 0,-30 0,-24 0,-24 0,-12 0,-12 0,-6 6,0 12,0 12,0 50,0 50,0 56,0 62,-6 62,-12 62,-12 62,-24 62,-24 62,-30 56,-36 50,-36"/>
<text text-anchor="middle" x="31" y="-15.8" font-family="Arial" font-size="9.00">Wisatawan</text>
</g>
<g id="node2" class="node">
<title>ui</title>
<path fill="#eff6ff" stroke="#2563eb" d="M241,-36C241,-36 193,-36 193,-36 187,-36 181,-30 181,-24 181,-24 181,-12 181,-12 181,-6 187,0 193,0 193,0 241,0 241,0 247,0 253,-6 253,-12 253,-12 253,-24 253,-24 253,-30 247,-36 241,-36"/>
<text text-anchor="middle" x="217" y="-15.8" font-family="Arial" font-size="9.00">Budget Panel</text>
</g>
<g id="edge1" class="edge">
<title>w&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M62.13,-18C91.84,-18 136.97,-18 170.86,-18"/>
<polygon fill="#475569" stroke="#475569" points="170.98,-21.5 180.98,-18 170.98,-14.5 170.98,-21.5"/>
<text text-anchor="middle" x="121.5" y="-23.6" font-family="Arial" font-size="8.00">1. Buka halaman Anggaran</text>
</g>
<g id="edge9" class="edge">
<title>ui&#45;&gt;w</title>
<path fill="none" stroke="#475569" d="M180.83,-8.89C174.75,-7.69 168.47,-6.65 162.5,-6 126.27,-2.06 116.69,-1.68 80.5,-6 77.79,-6.32 75.02,-6.74 72.24,-7.23"/>
<polygon fill="#475569" stroke="#475569" points="71.33,-3.84 62.22,-9.24 72.71,-10.71 71.33,-3.84"/>
<text text-anchor="middle" x="121.5" y="-8.6" font-family="Arial" font-size="8.00">9. Tampilkan ringkasan</text>
</g>
<g id="node3" class="node">
<title>trip</title>
<path fill="#eff6ff" stroke="#2563eb" d="M728.5,-36C728.5,-36 677.5,-36 677.5,-36 671.5,-36 665.5,-30 665.5,-24 665.5,-24 665.5,-12 665.5,-12 665.5,-6 671.5,0 677.5,0 677.5,0 728.5,0 728.5,0 734.5,0 740.5,-6 740.5,-12 740.5,-12 740.5,-24 740.5,-24 740.5,-30 734.5,-36 728.5,-36"/>
<text text-anchor="middle" x="703" y="-15.8" font-family="Arial" font-size="9.00">Trip / Expense</text>
</g>
<g id="edge2" class="edge">
<title>ui&#45;&gt;trip</title>
<path fill="none" stroke="#475569" d="M253.03,-24.71C333.64,-39.3 526.55,-71.69 591,-60 613.04,-56 636.39,-47.92 656.03,-39.9"/>
<polygon fill="#475569" stroke="#475569" points="657.48,-43.09 665.35,-35.99 654.78,-36.63 657.48,-43.09"/>
<text text-anchor="middle" x="548" y="-59.6" font-family="Arial" font-size="8.00">2. Ambil data perjalanan</text>
<text text-anchor="middle" x="548" y="-50.6" font-family="Arial" font-size="8.00">&amp; pengeluaran</text>
</g>
<g id="node4" class="node">
<title>svc</title>
<path fill="#eff6ff" stroke="#2563eb" d="M409.5,-36C409.5,-36 356.5,-36 356.5,-36 350.5,-36 344.5,-30 344.5,-24 344.5,-24 344.5,-12 344.5,-12 344.5,-6 350.5,0 356.5,0 356.5,0 409.5,0 409.5,0 415.5,0 421.5,-6 421.5,-12 421.5,-12 421.5,-24 421.5,-24 421.5,-30 415.5,-36 409.5,-36"/>
<text text-anchor="middle" x="383" y="-15.8" font-family="Arial" font-size="9.00">BudgetService</text>
</g>
<g id="edge4" class="edge">
<title>ui&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M253.14,-8.66C258.67,-7.56 264.34,-6.61 269.75,-6 295.37,-3.12 302.12,-3.25 327.75,-6 329.85,-6.23 331.98,-6.5 334.13,-6.81"/>
<polygon fill="#475569" stroke="#475569" points="333.79,-10.3 344.23,-8.49 334.94,-3.39 333.79,-10.3"/>
<text text-anchor="middle" x="298.75" y="-8.6" font-family="Arial" font-size="8.00">4. calculate(trip)</text>
</g>
<g id="edge3" class="edge">
<title>trip&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M665.35,-35.99C644.06,-45.17 616.64,-55.35 591,-60 529.07,-71.23 348.52,-41.77 262.97,-26.5"/>
<polygon fill="#475569" stroke="#475569" points="263.49,-23.04 253.03,-24.71 262.25,-29.93 263.49,-23.04"/>
<text text-anchor="middle" x="548" y="-55.1" font-family="Arial" font-size="8.00">3. Data perjalanan</text>
</g>
<g id="edge6" class="edge">
<title>trip&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M665.25,-13.77C637.99,-10.94 600.27,-7.46 567,-6 521.1,-3.98 468.84,-7.99 431.78,-11.91"/>
<polygon fill="#475569" stroke="#475569" points="431.3,-8.45 421.74,-13.01 432.06,-15.4 431.3,-8.45"/>
<text text-anchor="middle" x="543.5" y="-8.6" font-family="Arial" font-size="8.00">6. Total biaya</text>
</g>
<g id="edge8" class="edge">
<title>svc&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M344.45,-18C320.21,-18 288.8,-18 263.22,-18"/>
<polygon fill="#475569" stroke="#475569" points="263.02,-14.5 253.02,-18 263.02,-21.5 263.02,-14.5"/>
<text text-anchor="middle" x="298.75" y="-23.6" font-family="Arial" font-size="8.00">8. BudgetSummary</text>
</g>
<g id="edge5" class="edge">
<title>svc&#45;&gt;trip</title>
<path fill="none" stroke="#475569" d="M421.6,-18C480.18,-18 591.42,-18 655.08,-18"/>
<polygon fill="#475569" stroke="#475569" points="655.26,-21.5 665.26,-18 655.26,-14.5 655.26,-21.5"/>
<text text-anchor="middle" x="543.5" y="-23.6" font-family="Arial" font-size="8.00">5. totalIdr() tiap Expense</text>
</g>
<g id="edge7" class="edge">
<title>svc&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M421.69,-24.75C433.88,-24.64 443.5,-22.39 443.5,-18 443.5,-14.91 438.75,-12.88 431.69,-11.91"/>
<polygon fill="#475569" stroke="#475569" points="431.9,-8.42 421.69,-11.25 431.44,-15.4 431.9,-8.42"/>
<text text-anchor="middle" x="501.5" y="-16.1" font-family="Arial" font-size="8.00">7. Hitung sisa &amp; status anggaran</text>
</g>
</g>
</svg>


**Penjelasan:**

Sequence Diagram ini menggambarkan proses perhitungan anggaran perjalanan. Wisatawan membuka halaman Anggaran, kemudian Budget Panel mengambil informasi perjalanan dan pengeluaran yang tersimpan.

Data tersebut diteruskan kepada BudgetService untuk dihitung. Sistem menghitung biaya tiket dan seluruh pengeluaran tambahan dengan memanggil method `totalIdr()` pada setiap objek Expense.

Setelah seluruh biaya dijumlahkan, BudgetService menghitung sisa anggaran dan menentukan status anggaran. Hasil perhitungan kemudian ditampilkan kepada wisatawan melalui Budget Panel.

## 4.3 Sequence Diagram – Cari Alternatif Destinasi


<!DOCTYPE svg PUBLIC "-//W3C//DTD SVG 1.1//EN"
 "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd">
<svg width="980pt" height="126pt"
 viewBox="0.00 0.00 980.30 126.30" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink">
<g id="graph0" class="graph" transform="scale(1 1) rotate(0) translate(14.4 111.9)">
<title>G</title>
<polygon fill="white" stroke="transparent" points="-14.4,14.4 -14.4,-111.9 965.9,-111.9 965.9,14.4 -14.4,14.4"/>
<text text-anchor="middle" x="475.75" y="-79.1" font-family="Arial" font-size="18.00">SEQUENCE – CARI ALTERNATIF DESTINASI</text>
<g id="node1" class="node">
<title>w</title>
<path fill="#eff6ff" stroke="#2563eb" d="M50,-36C50,-36 12,-36 12,-36 6,-36 0,-30 0,-24 0,-24 0,-12 0,-12 0,-6 6,0 12,0 12,0 50,0 50,0 56,0 62,-6 62,-12 62,-12 62,-24 62,-24 62,-30 56,-36 50,-36"/>
<text text-anchor="middle" x="31" y="-15.8" font-family="Arial" font-size="9.00">Wisatawan</text>
</g>
<g id="node2" class="node">
<title>ui</title>
<path fill="#eff6ff" stroke="#2563eb" d="M284,-36C284,-36 192,-36 192,-36 186,-36 180,-30 180,-24 180,-24 180,-12 180,-12 180,-6 186,0 192,0 192,0 284,0 284,0 290,0 296,-6 296,-12 296,-12 296,-24 296,-24 296,-30 290,-36 284,-36"/>
<text text-anchor="middle" x="238" y="-15.8" font-family="Arial" font-size="9.00">Recommendation Panel</text>
</g>
<g id="edge1" class="edge">
<title>w&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M62.44,-18C90.87,-18 133.7,-18 169.94,-18"/>
<polygon fill="#475569" stroke="#475569" points="169.97,-21.5 179.97,-18 169.97,-14.5 169.97,-21.5"/>
<text text-anchor="middle" x="121" y="-32.6" font-family="Arial" font-size="8.00">1. Pilih kunjungan, kategori,</text>
<text text-anchor="middle" x="121" y="-23.6" font-family="Arial" font-size="8.00">dan batas harga</text>
</g>
<g id="edge9" class="edge">
<title>ui&#45;&gt;w</title>
<path fill="none" stroke="#475569" d="M179.77,-8.4C152.35,-5.13 119.22,-2.98 89.5,-6 83.89,-6.57 78.03,-7.44 72.27,-8.45"/>
<polygon fill="#475569" stroke="#475569" points="71.25,-5.08 62.09,-10.41 72.57,-11.96 71.25,-5.08"/>
<text text-anchor="middle" x="121" y="-8.6" font-family="Arial" font-size="8.00">9. Tampilkan hasil</text>
</g>
<g id="node3" class="node">
<title>svc</title>
<path fill="#eff6ff" stroke="#2563eb" d="M533,-36C533,-36 437,-36 437,-36 431,-36 425,-30 425,-24 425,-24 425,-12 425,-12 425,-6 431,0 437,0 437,0 533,0 533,0 539,0 545,-6 545,-12 545,-12 545,-24 545,-24 545,-30 539,-36 533,-36"/>
<text text-anchor="middle" x="485" y="-15.8" font-family="Arial" font-size="9.00">RecommendationService</text>
</g>
<g id="edge2" class="edge">
<title>ui&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M296.22,-18C331.55,-18 376.88,-18 414.27,-18"/>
<polygon fill="#475569" stroke="#475569" points="414.59,-21.5 424.59,-18 414.59,-14.5 414.59,-21.5"/>
<text text-anchor="middle" x="360.5" y="-23.6" font-family="Arial" font-size="8.00">2. findAlternatives(preference)</text>
</g>
<g id="edge8" class="edge">
<title>svc&#45;&gt;ui</title>
<path fill="none" stroke="#475569" d="M424.95,-7.63C419.57,-6.97 414.19,-6.41 409,-6 366.02,-2.63 354.97,-2.54 312,-6 310.05,-6.16 308.08,-6.34 306.09,-6.54"/>
<polygon fill="#475569" stroke="#475569" points="305.6,-3.07 296.06,-7.68 306.39,-10.02 305.6,-3.07"/>
<text text-anchor="middle" x="360.5" y="-8.6" font-family="Arial" font-size="8.00">8. Daftar alternatif / kosong</text>
</g>
<g id="edge7" class="edge">
<title>svc&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M545.01,-24.45C556.7,-23.7 565,-21.55 565,-18 565,-15.61 561.25,-13.86 555.25,-12.74"/>
<polygon fill="#475569" stroke="#475569" points="555.35,-9.23 545.01,-11.55 554.54,-16.18 555.35,-9.23"/>
<text text-anchor="middle" x="616.5" y="-20.6" font-family="Arial" font-size="8.00">7. Filter kategori &amp; harga;</text>
<text text-anchor="middle" x="616.5" y="-11.6" font-family="Arial" font-size="8.00">keluarkan destinasi terjadwal</text>
</g>
<g id="node4" class="node">
<title>trip</title>
<path fill="#eff6ff" stroke="#2563eb" d="M830,-36C830,-36 800,-36 800,-36 794,-36 788,-30 788,-24 788,-24 788,-12 788,-12 788,-6 794,0 800,0 800,0 830,0 830,0 836,0 842,-6 842,-12 842,-12 842,-24 842,-24 842,-30 836,-36 830,-36"/>
<text text-anchor="middle" x="815" y="-15.8" font-family="Arial" font-size="9.00">Trip</text>
</g>
<g id="edge3" class="edge">
<title>svc&#45;&gt;trip</title>
<path fill="none" stroke="#475569" d="M545.14,-18C612.91,-18 720.96,-18 777.59,-18"/>
<polygon fill="#475569" stroke="#475569" points="777.87,-21.5 787.87,-18 777.87,-14.5 777.87,-21.5"/>
<text text-anchor="middle" x="666.5" y="-23.6" font-family="Arial" font-size="8.00">3. Ambil kunjungan terjadwal</text>
</g>
<g id="node5" class="node">
<title>cat</title>
<path fill="#eff6ff" stroke="#2563eb" d="M939.5,-36C939.5,-36 874.5,-36 874.5,-36 868.5,-36 862.5,-30 862.5,-24 862.5,-24 862.5,-12 862.5,-12 862.5,-6 868.5,0 874.5,0 874.5,0 939.5,0 939.5,0 945.5,0 951.5,-6 951.5,-12 951.5,-12 951.5,-24 951.5,-24 951.5,-30 945.5,-36 939.5,-36"/>
<text text-anchor="middle" x="907" y="-15.8" font-family="Arial" font-size="9.00">Katalog Destinasi</text>
</g>
<g id="edge5" class="edge">
<title>svc&#45;&gt;cat</title>
<path fill="none" stroke="#475569" d="M545.04,-28.64C593.13,-36.59 662.41,-46.79 723.5,-51 762.96,-53.72 773.5,-57.61 812.5,-51 826.7,-48.59 841.61,-44.28 855.28,-39.56"/>
<polygon fill="#475569" stroke="#475569" points="856.77,-42.74 864.99,-36.07 854.4,-36.16 856.77,-42.74"/>
<text text-anchor="middle" x="768" y="-49.6" font-family="Arial" font-size="8.00">5. Ambil katalog destinasi</text>
</g>
<g id="edge4" class="edge">
<title>trip&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M787.78,-13.86C767.61,-11.01 739.41,-7.48 714.5,-6 661.18,-2.83 600.87,-6.26 555.45,-10.25"/>
<polygon fill="#475569" stroke="#475569" points="555.06,-6.77 545.41,-11.16 555.69,-13.74 555.06,-6.77"/>
<text text-anchor="middle" x="666.5" y="-8.6" font-family="Arial" font-size="8.00">4. Daftar destinasi terpakai</text>
</g>
<g id="edge6" class="edge">
<title>cat&#45;&gt;svc</title>
<path fill="none" stroke="#475569" d="M864.99,-36.07C848.89,-42.08 830.15,-48.01 812.5,-51 773.5,-57.61 762.96,-53.72 723.5,-51 666.58,-47.08 602.56,-37.96 555.19,-30.3"/>
<polygon fill="#475569" stroke="#475569" points="555.48,-26.8 545.04,-28.64 554.35,-33.71 555.48,-26.8"/>
<text text-anchor="middle" x="768" y="-49.6" font-family="Arial" font-size="8.00">6. Daftar destinasi</text>
</g>
</g>
</svg>


**Penjelasan:**

Sequence Diagram ini menjelaskan interaksi ketika wisatawan mencari alternatif destinasi. Wisatawan memilih kunjungan yang ingin diganti dan menentukan kategori serta batas harga tiket.

Recommendation Panel meneruskan permintaan kepada RecommendationService. Service mengambil daftar kunjungan dari Trip dan data destinasi dari katalog. Selanjutnya, sistem menyaring destinasi berdasarkan preferensi wisatawan serta mengecualikan destinasi yang sudah dijadwalkan.

Jika terdapat destinasi yang sesuai, daftar alternatif dikembalikan dan ditampilkan kepada wisatawan. Jika tidak ada hasil yang sesuai, sistem menampilkan informasi bahwa alternatif tidak ditemukan.

---

# 5. Keterkaitan Antar Diagram

Seluruh diagram di atas dibuat agar saling berhubungan dan menggambarkan sistem Travena secara konsisten.

| Diagram | Tujuan |
| --- | --- |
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
