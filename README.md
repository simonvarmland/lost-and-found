# Lost & Found

Ett konsolbaserat hanteringssystem för hittegods, utvecklat i Java inom kursen Grundläggande Java (MU26).

## Grupp 7

### Arbetsfördelning

| Gruppmedlem | Ansvarsområde |
|---|---|
| Johan Svensson | Objektmodell, arv, inkapsling och validering |
| Simon Svensson | Register, ArrayList, sökning och CRUD |
| Dino Franzén | Menyer, Scanner, inloggning och felhantering |

Arbetsfördelningen fastställdes gemensamt vid kickoff den 9 december 2026.

Integration, testning och kodgranskning är gemensamma ansvarsområden. Arbetsfördelningen kan anpassas under projektets gång för att säkerställa en rimlig arbetsbelastning.

## Projektmål

Utveckla ett användarvänligt hanteringssystem för hittegods som uppfyller samtliga examinationskrav.

### Gäst

- Visa registrerade föremål
- Söka på ett specifikt fält
- Fritextsöka i minst två fält
- Logga in som personal
- Avsluta programmet

### Personal

- Visa och söka efter föremål
- Lägga till föremål
- Ändra föremål
- Ta bort föremål
- Logga ut

## Arbetssätt

Vi bygger vidare på tidigare kunskaper inom agil mjukvaruutveckling och Git.

- Gemensam backlog och Kanban-tavla
- Tydliga sprintmål
- Självständig utveckling i feature-branches
- Korta avstämningar vid behov, maximalt 15 minuter
- Pull Requests och code reviews
- Kontinuerlig testning och integration

Arbetssättet är Scrum-inspirerat och anpassas efter projektets behov.

### Kommunikation och avstämningar

Gruppen arbetar självständigt med löpande kommunikation via Discord.

Korta avstämningsmöten genomförs vid behov.
Gemensamma avstämningar har planerats till den 11, 14 och 16 december.

Aktuella mötestider kommuniceras via Discord.
Gruppmedlemmarna meddelar varandra via Discord när en Pull Request är redo för granskning eller när ett hinder uppstår som påverkar det gemensamma arbetet.

Tekniska beslut som påverkar flera ansvarsområden stäms av gemensamt innan berörd funktionalitet implementeras.

## Projekttavla

[Lost & Found – Kanban Board](https://github.com/users/simonvarmland/projects/3/views/1)

Projekttavlan är vår gemensamma källa för arbetsuppgifter, ansvarsfördelning och aktuell status.

Varje arbetsuppgift innehåller en beskrivning, relevanta examinationskrav och avbockningsbara acceptanskriterier.

Gruppmedlemmarna uppdaterar status för sina egna arbetsuppgifter löpande.

### Så använder vi projekttavlan

1. Öppna projekttavlan och välj en arbetsuppgift.
2. Tilldela uppgiften till dig själv enligt vår överenskomna arbetsfördelning.
3. Flytta uppgiften till In Progress när du börjar.
4. Skapa eller använd en lämplig feature-branch.
5. Bocka av acceptanskriterierna efter hand.
6. Gör små, logiska commits under utvecklingen.
7. Skapa en Pull Request när arbetet är redo för granskning.
8. Referera till arbetsuppgiften i din Pull Request:
    - `Refs #4` när förändringen endast löser en del av uppgiften.
    - `Closes #4` när hela uppgiften är färdig och ska stängas vid merge.
9. Markera uppgiften som redo för granskning när hela uppgiften är redo.
10. När samtliga acceptanskriterier är uppfyllda och relevant kod är godkänd och mergad markeras uppgiften som Done.

En arbetsuppgift kan delas upp i flera commits och Pull Requests. Hela arbetsuppgiften behöver inte vara färdig för att en avgränsad förändring ska kunna granskas och mergas.

Vid frågor eller hinder kommunicerar vi via Discord.

## Product Backlog

Nedan finns en översikt över projektets planerade arbetsuppgifter, uppdelade efter ansvarsområde.

Aktuell status, prioritering och tilldelning hanteras i GitHub Projects.

### Objektmodell

**Ansvarig:** Johan Svensson

- [#2 – Implement abstract item class](https://github.com/simonvarmland/lost-and-found/issues/2)
- [#3 – Implement clothing and electronics subclasses](https://github.com/simonvarmland/lost-and-found/issues/3)

### Register och objekthantering

**Ansvarig:** Simon Svensson

- [#4 – Implement item registry and display all items](https://github.com/simonvarmland/lost-and-found/issues/4)
- [#5 – Implement field-based search](https://github.com/simonvarmland/lost-and-found/issues/5)
- [#6 – Implement free text search](https://github.com/simonvarmland/lost-and-found/issues/6)
- [#7 – Implement add item functionality](https://github.com/simonvarmland/lost-and-found/issues/7)
- [#8 – Implement edit item functionality](https://github.com/simonvarmland/lost-and-found/issues/8)
- [#9 – Implement remove item functionality](https://github.com/simonvarmland/lost-and-found/issues/9)

### Menyer och användarinteraktion

**Ansvarig:** Dino Franzén

- [#10 – Implement guest menu and application entry point](https://github.com/simonvarmland/lost-and-found/issues/10)
- [#11 – Implement staff authentication and menu](https://github.com/simonvarmland/lost-and-found/issues/11)
- [#12 – Handle invalid console input](https://github.com/simonvarmland/lost-and-found/issues/12)

### Gemensamma arbetsuppgifter

**Ansvariga:** Samtliga gruppmedlemmar

- [#1 – Prepare project setup and kickoff](https://github.com/simonvarmland/lost-and-found/issues/1)
- [#13 – Implement and review AI-generated code](https://github.com/simonvarmland/lost-and-found/issues/13)
- [#14 – Verify individual Git and code review contributions](https://github.com/simonvarmland/lost-and-found/issues/14)
- [#15 – Integrate and test all examination requirements](https://github.com/simonvarmland/lost-and-found/issues/15)
- [#16 – Finalize documentation and submission readiness](https://github.com/simonvarmland/lost-and-found/issues/16)

Gruppmedlemmarna prioriterar arbetsuppgifterna inom sina respektive ansvarsområden. Gemensamma arbetsuppgifter hanteras löpande under projektets gång.

Registerfunktioner och användarinteraktion utvecklas i samarbete där ansvarsområdena överlappar.

Backloggen är ett levande planeringsunderlag och uppdateras vid behov under projektets gång.

## Sprintmål och tidsplan

Projektets gemensamma deadlines fastställdes vid kickoff den 9 december 2026.

### Sprint 1 – Grundversion

**Period:** 9–11 december

**Sprintmål:** En första fungerande och integrerad version av programmet.

Arbetet fokuserar på projektstruktur, objektmodell, register, grundläggande menyfunktionalitet och integration.

Gemensam avstämning genomförs fredag den 11 december.

### Sprint 2 – Slutversion

**Period:** 12–16 december

**Sprintmål:** Ett komplett och integrerat program som uppfyller samtliga examinationskrav.

Arbetet fokuserar på återstående funktionalitet, felhantering, integration och testning.

### Sluttestning och inlämning

| Datum | Målsättning |
|---|---|
| 9 december | Kickoff och utvecklingsstart |
| 11 december | Första fungerande versionen och gemensam avstämning |
| 16 december | Komplett slutversion |
| 17–18 december | Sluttestning, buggrättningar och individuell reflektion |
| 18 december, 23:59 | Officiell inlämningsdeadline |

Arbetsuppgifter kan färdigställas och integreras tidigare än respektive deadline. Sprintmålen fungerar som gemensamma delmål och begränsar inte möjligheten att påbörja kommande arbetsuppgifter.

Gemensamma arbetsuppgifter, kodgranskning och integration hanteras löpande under hela projektperioden.

## Git-arbetsflöde

1. Hämta senaste versionen av main.
2. Skapa en branch för arbetsuppgiften.
3. Implementera och testa förändringarna.
4. Gör små, logiska commits.
5. Pusha din branch till GitHub.
6. Öppna en Pull Request mot main.
7. Invänta code review och godkännande.
8. Åtgärda eventuell feedback.
9. Merga efter godkännande.

Main är skyddad och kräver minst ett godkännande från en annan gruppmedlem innan en Pull Request kan mergas.

Samma regler gäller samtliga gruppmedlemmar, inklusive repository-ägaren.

### Hämta senaste main inför en ny arbetsuppgift

Kontrollera först att ditt pågående arbete är sparat och committat.

Byt sedan till main och hämta senaste versionen:

```bash
git switch main
git pull
```

Skapa därefter en branch för den nya arbetsuppgiften.

### Hämta förändringar från main under utvecklingen

När en annan gruppmedlems förändringar har mergats till main behöver vi ibland integrera dem i våra egna feature-branches.

Kontrollera att du befinner dig i rätt feature-branch och att ditt eget arbete är committat.

```bash
git fetch origin
git merge origin/main
```

Git fetch hämtar förändringar från GitHub utan att förändra våra arbetsfiler. Git merge integrerar därefter förändringarna från origin/main i den aktuella branchen.

Vid eventuella merge conflicts granskar och löser vi konflikterna innan vi fortsätter utvecklingen.

Testa alltid berörd funktionalitet efter att förändringarna har integrerats.

### Branch naming

Exempel:

- `feature/item-models`
- `feature/item-registry`
- `feature/console-menu`
- `fix/input-validation`
- `docs/project-setup`
- `docs/update-project-plan`

### Conventional Commits

Förslag på gemensam commitstandard:

| Prefix | Användning |
|---|---|
| `feat:` | Ny funktionalitet |
| `fix:` | Buggrättning |
| `docs:` | Dokumentation |
| `refactor:` | Omstrukturering utan ändrat beteende |
| `test:` | Tester |
| `chore:` | Konfiguration och underhåll |

Exempel:

- `feat: implement item search`
- `fix: validate selected item index`
- `docs: update setup instructions`

Varje commit bör representera en avgränsad, meningsfull förändring.

En Issue kan innehålla flera commits. Acceptanskriterierna fungerar som stöd för att dela upp utvecklingen i mindre steg.

## Kodstandard

Gemensamma riktlinjer för projektet:

- Klassnamn, metodnamn och variabler på engelska.
- Kodkommentarer på engelska.
- Användargränssnitt och användarmeddelanden på svenska.
- Commit-meddelanden på engelska.
- Tydliga och beskrivande namn.
- Konsekvent kodformatering.
- Inkapsling och tydliga ansvarsområden.
- Undvik onödig komplexitet.

## Code review

Kodgranskning följer principen:

1. **Peka** – identifiera relevant kod.
2. **Förklara** – beskriv varför det spelar roll.
3. **Föreslå** – ge ett konkret förbättringsförslag eller ställ en relevant fråga.

Granskningen fokuserar på funktionalitet, läsbarhet, kodkvalitet och examinationskrav.

Vi granskar särskilt att förändringarna inte oavsiktligt tar bort befintlig kod, påverkar andra gruppmedlemmars funktionalitet eller introducerar nya fel.

### Granskningsalternativ

| Alternativ | Betydelse |
|---|---|
| Comment | Lämna feedback utan att godkänna eller begära ändringar |
| Approve | Godkänn förändringarna |
| Request changes | Begär ändringar innan förändringarna mergas |

Vid begärda ändringar fortsätter utvecklaren att arbeta i samma branch. Nya commits som pushas till branchen uppdaterar automatiskt den befintliga Pull Requesten.

Förändringarna granskas på nytt innan de godkänns och mergas.

Varje gruppmedlem genomför minst en radbaserad code review under Files changed enligt examinationsinstruktionerna.

## Definition of Done

Gemensamma kriterier för färdigställda utvecklingsuppgifter:

- Funktionen är implementerad.
- Samtliga acceptanskriterier är uppfyllda.
- Funktionen är testad.
- Relevanta examinationskrav är uppfyllda.
- Relevant kod är granskad och godkänd.
- Koden är mergad till main.
- Arbetsuppgiften är markerad som Done.

En enskild Pull Request kan mergas innan hela arbetsuppgiften är färdig, förutsatt att förändringen är avgränsad, granskad och inte påverkar befintlig funktionalitet negativt.

## AI-granskning

En AI-genererad metod eller klass implementeras och granskas i en separat Pull Request enligt examinationsinstruktionerna.

Gruppen granskar kodens korrekthet, integration och begriplighet. Eventuella förbättringar och slutsatser dokumenteras i samband med granskningen.

Samtliga gruppmedlemmar ska kunna förklara den AI-genererade koden.

## Arkitektur

Programmet är uppdelat i sex klasser med tydliga ansvarsområden. Objektmodellen, registerhanteringen och användarinteraktionen är separerade för att göra koden lättare att förstå, testa och vidareutveckla.

### Klassöversikt

| Klass | Ansvarsområde |
|---|---|
| `Main` | Programmets startpunkt. Skapar registret och startar menysystemet. |
| `ConsoleMenu` | Hanterar menyer, användarinmatning och personalinloggning. |
| `LostItemRegistry` | Hanterar registrering, visning, sökning, redigering och borttagning av föremål. |
| `LostItem` | Abstrakt superklass med gemensamma egenskaper och metoder för hittegods. |
| `Clothing` | Subklass som representerar klädesplagg med storlek. |
| `Electronics` | Subklass som representerar elektronikprodukter med märke. |
|       |               |
|       |               |

### Klassdiagram

```mermaid
classDiagram
    Main ..> ConsoleMenu : skapar
    Main ..> LostItemRegistry : skapar
    ConsoleMenu --> LostItemRegistry : använder
    LostItemRegistry --> LostItem : lagrar
    Clothing --|> LostItem : ärver
    Electronics --|> LostItem : ärver
```

### Objektorienterade principer

- **Arv:** `Clothing` och `Electronics` ärver gemensamma egenskaper och metoder från `LostItem`.
- **Abstraktion:** `LostItem` definierar den abstrakta metoden `displayDetails()`.
- **Inkapsling:** Instansvariabler skyddas med `private` och hanteras genom konstruktorer, getters och setters.
- **Polymorfism:** Registret lagrar olika föremålstyper i en gemensam `List<LostItem>` och anropar respektive objekts implementation av `displayDetails()`.

### Datalagring

Föremålen lagras i en `ArrayList` under programmets körning. Vid programstart skapas fyra förregistrerade föremål.

Programmet använder ingen databas. Förändringar sparas därför inte mellan programkörningar.

## Utvecklingsmiljö

- Java 25 (JDK 25 LTS)
- IntelliJ IDEA
- Git
- GitHub
- GitHub Projects
- Discord

Projektet utvecklas med JDK 25 LTS.
Eclipse Temurin rekommenderas vid behov av en ny JDK-installation.

## Körinstruktioner

Projektet kräver JDK 25.

Klona projektet:

```bash
git clone https://github.com/simonvarmland/lost-and-found.git
```

Öppna projektet i IntelliJ IDEA och kör `Main.java`.

### Personalinloggning

Lösenord: `admin`

## Projektperiod

7–18 december 2026

**MU26 – Grundläggande Java**