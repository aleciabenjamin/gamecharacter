# RPG Character Roster (Java OOP)

Ett konsolprogram i Java som demonstrerar objektorienterad programmering med arv, abstrakta metoder, inkapsling och polymorfism.

## Struktur
* **`GameCharacter` (Abstrakt superklass):** Innehåller gemensamma fält (`name` som `final`, `health` med validering, samt en `static` räknare `characterCount`) och den abstrakta metoden `attack()`.
* **`Warrior`, `Mage`, `Archer` (Subklasser):** Ärver från `GameCharacter` via `extends`, anropar `super(...)` i sina konstruktorer och överskrider `attack()` med `@Override`.
* **`Main`:** Skapar karaktärer, lagrar dem i en `ArrayList<GameCharacter>`, kör en `for`-loop med en polymorf metod (`performAction`), testar inkapslingsregeln mot ogiltiga HP-värden och skriver ut det totala antalet skapade karaktärer.

## Hur kör man programmet
1. Öppna projektet i IntelliJ IDEA.
2. Öppna filen **`Main.java`** i `src`-mappen och klicka på den gröna kör-pilen bredvid `main`-metoden.

### Utskrift i Run-fönstret
```text
========================================
         RPG CHARACTER ROSTER
========================================

=== Runda 1: Äventyrargruppen anfaller ===
Linus är för trött för att anfalla!
Sara kastar ett eldklot! (14 mana kvar)
Helgi skjuter en pil! (0 pilar kvar)

=== Runda 2 ===
Linus är för trött för att anfalla!
Sara har slut på mana och kan inte kasta besvärjelser!
Helgi har slut på pilar och kan inte skjuta!

=== Skada i strid ===
Sara tar 25 i skada och har nu 73 HP kvar.

=== Test av inkapslingsregler ===
Kan inte sätta hälsan till -10 HP för Linus (måste vara minst 1 HP). Hälsan är fortfarande 88 HP.
Kan inte sätta hälsan till 250 HP för Linus (max är 200 HP). Hälsan är fortfarande 88 HP.

=== Sammanfattning ===
Antal karaktärer i gruppen: 3
========================================
```
## Felsökning
* **Problem 1 – Repot i fel mapp:** Jag klonade mitt repo till den mapp där jag redan hade börjat arbeta, vilket resulterade i att mitt repository blev en tom mapp inuti src`.
  * **Lösning:** Jag flyttade .gitignore och `src`-mappen från den ursprungliga mappen till mitt repository, navigerade in i mitt repo och arbetade därifrån.
* **Problem 2 – Kunde inte skapa nya Java-klasser i IntelliJ:** När jag högerklickade på `src`-mappen och valde *New* fanns inte alternativet *Java Class*, eftersom IntelliJ inte kände igen mappen som en källkodsmapp.
  * **Lösning:** Jag högerklickade på `src` -> *Mark Directory as* -> *Sources Root* (mappen blev blå), vilket gjorde att alternativet för att skapa Java-klasser dök upp direkt.

## Hjälpmedel
Jag läste igenom större delen av studieguiden om Java på nytt för att få en djupare förståelse av begreppen innan jag satte igång, och använde exemplen som vägledning när jag byggde upp klasserna. Under arbetet med att ta fram programmet använde jag dessutom Gemini AI för att få förklaringar kring sådant jag var osäker på, allteftersom frågor dök upp.

