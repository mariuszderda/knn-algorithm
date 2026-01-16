# Algorytm KNN w Kotlinie z Korutynami

Ten projekt to prosta implementacja algorytmu k-najbliższych sąsiadów (KNN) w Kotlinie. Demonstruje, jak używać korutyn Kotlina do równoległego przetwarzania i poprawy wydajności, szczególnie w przypadku dużych zbiorów danych.

## Opis

Rdzeniem projektu jest funkcja `predictKnnParallel`, która klasyfikuje dany punkt danych na podstawie zbioru danych treningowych. Wykorzystuje ona korutyny do równoległego przetwarzania fragmentów danych treningowych, co przyspiesza proces klasyfikacji.

Funkcja `main` w `src/Main.kt` demonstruje użycie tej funkcji poprzez:
1.  Generowanie dużego zbioru fikcyjnych punktów danych (1 000 000).
2.  Definiowanie punktu zapytania do klasyfikacji.
3.  Wywołanie funkcji równoległej predykcji KNN.
4.  Wyświetlanie wyniku klasyfikacji i czasu potrzebnego na obliczenia.

## Jak uruchomić

Aby uruchomić ten projekt, musisz mieć zainstalowany kompilator Kotlin i standardową bibliotekę Kotlin.

1.  **Skompiluj kod:**
    ```bash
    kotlinc src/Main.kt -include-runtime -d knn.jar
    ```
2.  **Uruchom skompilowany plik JAR:**
    ```bash
    java -jar knn.jar
    ```

Powinieneś zobaczyć dane wyjściowe wskazujące rozpoczęcie klasyfikacji, wynik i całkowity czas potrzebny na obliczenia.

## Struktura projektu

*   `src/Main.kt`: Główny plik źródłowy zawierający całą implementację algorytmu KNN, struktury danych oraz funkcję główną do uruchomienia przykładu.
*   `knn.iml`, `.idea/`: Pliki projektu wygenerowane przez IntelliJ IDEA.
*   `.gitignore`: Określa pliki, które mają być ignorowane przez Git.