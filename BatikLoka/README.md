# BatikLoka — Skeleton Code (Teori PBO → Praktikum PBO)

Sanggar batik tradisional Kudus dengan arsitektur OOP modern (Strategy + Observer). Bahasa: Java 17+.

## Kompilasi (bukti lulus javac)
```
javac -d out $(find src -name '*.java')
```
## Demo ilustrasi polimorfisme (di luar skeleton)
```
javac -d demo-out demo/DemoBatikLoka.java && java -cp demo-out DemoBatikLoka
```
Struktur: `exception/` `capability/` `strategy/` `model/` `controller/` di bawah `src/com/batikloka/`.
Aturan: logika bisnis = `throw new UnsupportedOperationException("TODO: Implementasi di Praktikum")`.
