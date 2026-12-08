# THE NIGHT’S WATCH: THE SHADOW BEYOND THE WALL (`Mini_Game`)

Game petualangan berbasis teks (*text-based adventure game*) berbahasa Indonesia yang ditulis menggunakan **Java**. Kamu berperan sebagai rekrutan baru di **Night's Watch** yang bertugas pada malam pertama di balik dinding es, menghadapi pilihan bercabang, bahaya makhluk malam seperti *wight* dan *White Walker*, serta mengelola stat karakter (`Health` dan `XP`).

---

## Fitur Utama

* **Alur Cerita Bercabang (`Story.java` & `Scene.java`):** Setiap *scene* menampilkan pilihan aksi (`A`, `B`, `C`) dengan konsekuensi berbeda—mulai dari melapor ke *ranger*, menyelidiki sendiri, mengabaikan suara, menyusuri hutan, memasuki reruntuhan, hingga berjaga di luar.
* **Sistem Status Karakter (`Character.java`):**
  * **Health:** Dimulai dari `100` dan dibatasi pada rentang `0–100` (dapat berkurang akibat serangan atau dipulihkan ke `100` pada kondisi tertentu).
  * **XP:** Dimulai dari `100` dan bertambah berdasarkan keputusan serta eksplorasi pemain.
  * **Status Hidup/Mati:** Menentukan apakah karakter selamat atau gugur di akhir petualangan.
* **Cek Status Kapan Saja (`INFO`):** Pemain dapat mengetik `INFO` saat memilih aksi untuk melihat nama, `XP`, `Health`, dan status karakter tanpa kehilangan giliran *scene*.
* **Replay Loop (`Main.java`):** Setelah satu putaran selesai dan ringkasan akhir ditampilkan, pemain bisa langsung memulai ulang permainan (`Y/N`).

---

## Struktur File Proyek

Semua kelas berada di dalam `package game;`:

| File | Peran dalam Game |
| :--- | :--- |
| `Main.java` | Titik masuk program (`main`), meminta nama karakter, memulai alur cerita, dan mengatur *loop* main lagi (`Y/N`). |
| `Character.java` | Menyimpan dan mengatur atribut `name`, `health`, serta `XP`, termasuk *method* `takeDamage`, `addXp`, `setHealth`, dan `isAlive`. |
| `Scene.java` | Merepresentasikan satu tahapan cerita berisi deskripsi, daftar opsi (`A`, `B`, `C`), dan aksi `Runnable` yang dijalankan sesuai pilihan. |
| `Story.java` | Menyusun seluruh alur skenario, percabangan keputusan, efek *damage*/*XP*, perintah `INFO`, serta layar akhir (`end()`). |
| `Scene.class` | Berkas hasil kompilasi kelas `Scene` yang ada di repositori. |

---

## Cara Menjalankan di Lokal

Pastikan **JDK (Java Development Kit)** sudah terpasang di perangkat kamu. Karena berkas sumber menggunakan `package game;`, kompilasi dan jalankan dari folder induk yang memuat folder `game`:

1. **Clone repositori**
   ```bash
   git clone [https://github.com/Liandani/Mini_Game.git](https://github.com/Liandani/Mini_Game.git)
   cd Mini_Game
mkdir -p game
cp Main.java Character.java Scene.java Story.java game/
javac game/*.java

java game.Main

Cara Bermain
Masukkan nama karakter saat permainan dimulai.

Pada setiap scene, ketik A, B, atau C untuk menentukan langkahmu.

Ketik INFO kapan saja di prompt pilihan untuk memeriksa kondisi karakter saat ini.

Setelah petualangan berakhir, ketik Y untuk bermain lagi atau N untuk keluar.


---

### Catatan Kecil dari Hasil Baca Kode
* Di repositori saat ini, seluruh file `.java` (`Character.java`, `Main.java`, `Scene.java`, `Story.java`) berada langsung di *root* repositori dengan deklarasi `package game;`. Kalau kamu merapikannya ke dalam folder `game/` saat menjalankan di lokal, perintah `javac game/*.java` dan `java game.Main` di atas langsung berjalan mulus.

<FollowUp label="Mau sekalian dibantu rapikan struktur folder game/ atau perbaiki bug kecil di Story.java?" query="Rapikan struktur folder package game di repositori Mini_Game ini dan periksa potensi bug di Story.java."/>
