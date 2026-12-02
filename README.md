# Sistem Manajemen Playlist Musik (OOP & Array)
**Tugas Kelompok ke-1 — Data Structures and Algorithm Analysis (COSC6025)**

Implementasi sistem manajemen playlist musik sederhana berbasis Java menggunakan struktur data **Array** dan konsep **Object-Oriented Programming (OOP)** (Enkapsulasi, Inheritance, dan Polymorphism).

## Anggota Kelompok 5
1. **Mangampu Silalahi** — 2902869670
2. **Rizky Abet Panjaitan** — 2902868996
3. **Muhammad Larby El Haddi** — 2902853350
4. **Diwan Ziyan** — 2902868264
5. **Syam Chaidayatullah** — 2902849580

## Struktur Program (`PlaylistOOP.java`)
- **`Class Lagu`:** Merepresentasikan entitas lagu (`judul`, `artis`, `durasi`) dengan atribut `private`, constructor, getter/setter, serta method `tampilkanInfo()`.
- **`Class User` (Parent Class):** Kelas induk untuk pengguna sistem.
- **`Class Admin` (Child Class):** Mewarisi `User`, dapat menambahkan lagu baru ke array playlist dan melihat daftar lagu.
- **`Class Member` (Child Class):** Mewarisi `User`, dapat melihat daftar lagu, mencari lagu berdasarkan judul, dan menghitung rata-rata durasi lagu.

## Cara Menjalankan
Pastikan Java (JDK) sudah terinstal, lalu jalankan perintah berikut di terminal:

```bash
javac PlaylistOOP.java
java PlaylistOOP
