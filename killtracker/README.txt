KillTracker 0.1.0 — eksperymentalny projekt źródłowy, nie skompilowany.
Wymagania: Java 21, Gradle 9.2, dostęp do internetu. W folderze projektu uruchom gradle build. JAR pojawi się w build/libs. Wymaga Fabric API.
F7 otwiera GUI. Wpisz nick i zapisz. Liczniki zapisują się w config/killtracker.properties, globalnie dla kanałów i serwerów.
Parser zakłada komunikat w formacie Nick (+... ) zabił [KLAN] Ofiara. Obsługuje systemowe wiadomości GAME. Jeżeli serwer używa innego formatu lub zwykłego czatu, parser będzie wymagał poprawki.
Renderowanie zakłada standardowy render gracza, z przesunięciem 0,65 bloku ponad etykietą. Fire Client lub osobne encje serwerowe mogą wymagać dostosowania. Nie zweryfikowano kompilacji, widoczności przez przeszkody ani działania w grze. Nie instaluj bez sprawdzenia regulaminu serwera.
