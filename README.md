# Magiczna Fuzja (Magical Fusion)

![Java](https://img.shields.io/badge/Java-17-orange)
![Maven](https://img.shields.io/badge/Maven-Project-blue)
![License](https://img.shields.io/badge/License-MIT-green)

**Bohaterowie Magicznej Fuzji** to tekstowa gra RPG w języku Java, w której wcielasz się w maga odkrywającego tajniki magicznej fuzji składników w potężne zaklęcia.

## 📖 Opis

Gra oferuje immersyjne doświadczenie fantasy z systemem eksploracji, walki i craftingu zaklęć. Podróżuj przez tajemnicze krainy, zbieraj magiczne składniki, twórz potężne zaklęcia i walcz z wrogami, aby udowodnić swoją wartość jako mistrz magicznej fuzji.

## ✨ Główne funkcje

- **System Walki** - Turowy system walki z przeciwnikami, wykorzystujący zaklęcia i efekty statusu
- **Magiczny Crafting** - Łącz różne składniki, aby tworzyć unikalne zaklęcia
- **System Eksploracji** - Odkrywaj świat przez określoną liczbę tur eksploracji
- **Progresja Postaci** - System poziomów, rozwój statystyk gracza
- **Ekwipunek** - Zarządzaj swoimi składnikami i zaklęciami
- **Księga Zaklęć** - Poznawaj i przechowuj odkryte zaklęcia
- **Efekty Statusu** - Zatrucie, obrażenia od ognia, regeneracja i inne efekty wpływające na walkę
- **System Zapisu** - Zapisz i wczytaj swój postęp w grze
- **Interfejs Konsolowy** - Przyjazny interfejs tekstowy z kolorową grafiką ASCII

## 🎮 Jak grać

### Wymagania systemowe

- **Java**: JDK 17 lub nowszy
- **Maven**: Do budowania projektu

### Instalacja

1. Sklonuj repozytorium:
```bash
git clone <repository-url>
cd MagicznaFuzja
```

2. Zbuduj projekt używając Maven:
```bash
mvn clean compile
```

3. Uruchom grę:
```bash
mvn exec:java -Dexec.mainClass="magicznafuzja.Main"
```

### Komendy w grze

Podczas gry możesz używać następujących komend:

- **`eksploruj`** - Rozpocznij eksplorację i szukaj przygód
- **`craftuj`** - Otwórz interfejs tworzenia zaklęć
- **`ekwipunek`** - Zobacz swoje składniki
- **`zaklecia`** - Zobacz księgę zaklęć
- **`status`** - Sprawdź swoje statystyki
- **`zapisz`** - Zapisz grę
- **`wczytaj`** - Wczytaj zapisaną grę
- **`pomoc`** - Wyświetl listę dostępnych komend
- **`koniec`** - Zakończ grę

## 🏗️ Struktura projektu

```
MagicznaFuzja/
├── src/magicznafuzja/
│   ├── Main.java              # Punkt wejścia aplikacji
│   ├── Game.java              # Główna pętla gry
│   ├── combat/                # System walki
│   │   ├── Combatant.java
│   │   ├── CombatSystem.java
│   │   ├── StatusEffect.java
│   │   └── StatusEffectType.java
│   ├── entity/                # Encje gry
│   │   ├── Player.java
│   │   └── Enemy.java
│   ├── exploration/           # System eksploracji
│   │   ├── ExplorationSystem.java
│   │   └── EncounterGenerator.java
│   ├── inventory/             # System ekwipunku
│   │   └── Inventory.java
│   ├── io/                    # Interfejs użytkownika
│   │   ├── CommandProcessor.java
│   │   ├── ConsoleUI.java
│   │   └── ConsoleArt.java
│   ├── magic/                 # System magii
│   │   ├── CraftingSystem.java
│   │   ├── Spell.java
│   │   ├── SpellBook.java
│   │   └── Ingredient.java
│   ├── progression/           # System progresji
│   │   └── ProgressionSystem.java
│   ├── resources/             # Dane JSON
│   │   ├── spells.json
│   │   ├── ingredients.json
│   │   └── enemies.json
│   └── util/                  # Narzędzia pomocnicze
│       ├── DataLoader.java
│       └── SaveManager.java
└── pom.xml                    # Konfiguracja Maven
```

## 🔧 Technologie

- **Java 17** - Język programowania
- **Maven** - Zarządzanie projektem i zależnościami
- **Jackson** (2.15.2) - Parsowanie i serializacja JSON
- **IntelliJ IDEA** - Środowisko programistyczne

## 📊 Mechaniki gry

### System Craftingu

Łącz składniki, aby tworzyć zaklęcia. Każde zaklęcie wymaga określonej kombinacji składników. Eksperymentuj z różnymi fuzjami, aby odkryć nowe, potężne zaklęcia!

### Walka

System walki jest turowy. Używaj swoich zaklęć i strategii, aby pokonać wrogów. Zaklęcia mogą nakładać efekty statusu, które zmieniają przebieg walki.

### Eksploracja

Każda sesja eksploracji trwa określoną liczbę tur. Podczas eksploracji możesz napotkać:
- Wrogów do pokonania
- Składniki do zebrania
- Inne wydarzenia

### Progresja

Zdobywaj doświadczenie w walkach, zdobywaj poziomy i stawaj się silniejszy. Twoje statystyki rosną wraz z poziomem.

## 💾 System zapisu

Gra automatycznie zapisuje postęp do pliku `gameSave`. Możesz w każdej chwili zapisać lub wczytać swoją grę używając odpowiednich komend.

## 🎯 Roadmap

- [ ] Więcej typów wrogów
- [ ] Rozszerzony system questów
- [ ] Dodatkowe lokacje do eksploracji
- [ ] Więcej zaklęć i składników
- [ ] System sklepów i handlu
- [ ] Boss fights

## 👥 Autor

Projekt stworzony w ramach nauki programowania w Javie.

## 🤝 Wkład

Sugestie i pull requesty są mile widziane! Możesz:
1. Forkować projekt
2. Stworzyć branch z nową funkcją (`git checkout -b feature/NowaFunkcja`)
3. Commitować zmiany (`git commit -m 'Dodaj nową funkcję'`)
4. Push do brancha (`git push origin feature/NowaFunkcja`)
5. Otworzyć Pull Request

## 📞 Kontakt

W razie pytań lub sugestii, otwórz issue w repozytorium.

---

**Miłej zabawy w odkrywaniu tajemnic Magicznej Fuzji!** ✨🔮

