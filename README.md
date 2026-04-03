# Historia Szóstki

Historia Szóstki to autorska, refleksyjna gra mobilna na Androida (Jetpack Compose), która porównuje wybrane przez gracza 6 liczb z lokalnym archiwum historycznych losowań.

> To nie jest oficjalna aplikacja loteryjna i nie ma żadnego powiązania z markami loterii.

## Stack

- Kotlin
- Android + Jetpack Compose
- Material 3
- MVVM
- Dane lokalne z `assets/lotto_draws.json`

## Uruchomienie

1. Otwórz projekt w Android Studio (Hedgehog lub nowszy).
2. Poczekaj na synchronizację Gradle.
3. Uruchom konfigurację `app` na emulatorze lub urządzeniu.

## Gdzie podmienić dane historyczne

Plik danych znajduje się tutaj:

- `app/src/main/assets/lotto_draws.json`

Każdy rekord powinien mieć pola:

- `date` (ISO, np. `2022-01-25`)
- `drawNumber` (int)
- `numbers` (dokładnie 6 liczb)
- `jackpotLabel` (string)
- `whatItCouldBuy` (string)
- `reflection` (string)

## Architektura

- `data/model` — modele danych.
- `data/repository` — ładowanie danych z assets + walidacja.
- `domain` — logika analizy trafień.
- `ui/viewmodel` — stan i przepływy UI.
- `ui/screen` — composables i ekranowe stany MVP.

