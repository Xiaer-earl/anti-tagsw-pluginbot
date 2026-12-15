# antitagsw

Remake plugin `antitagsw` untuk bot WhatsApp, ditulis ulang dalam C++. Plugin ini mengatur fitur anti tag status di grup: kalau aktif, pesan tag status (`groupStatusMentionMessage`) akan dihapus.

Versi ini berjalan standalone di terminal dengan database in-memory, jadi bisa dites tanpa bot. Untuk dipakai di bot sungguhan, `Msg` dan `Db` perlu disambungkan ke library WhatsApp yang dipakai.

## Perintah

```
.antitagsw on
.antitagsw off
.antitagsw
```

Alias: `.antitag`, `.antistatustag`

Tanpa argumen, bot menampilkan status saat ini.

## Syarat

- Admin grup
- Bot harus admin
- Hanya di grup

## Build

Butuh compiler dengan dukungan C++17.

```
g++ -std=c++17 antitagsw.cpp -o antitagsw
./antitagsw
```

Di Termux:

```
pkg install clang
clang++ -std=c++17 antitagsw.cpp -o antitagsw
./antitagsw
```

## Contoh

```
> .antitagsw
Anti Tag Status

Status: Nonaktif

> .antitagsw on
Anti Tag Status Aktif

Pesan tag status akan dihapus otomatis.
```

Ketik `exit` untuk keluar.

## Struktur

- `Config`: metadata plugin (nama, alias, cooldown, dll)
- `Db`: penyimpanan status per grup
- `Msg`: objek pesan dan fungsi `reply`
- `handler`: logika perintah on/off



