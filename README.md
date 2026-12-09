
# Lost & Found

Ett konsolbaserat hanteringssystem för hittegods, utvecklat i Java inom kursen Grundläggande Java (MU26).

## Grupp 7

### Föreslagen arbetsfördelning

| Gruppmedlem | Ansvarsområde |
|---|---|
| Johan Svensson | Objektmodell, arv, inkapsling och validering |
| Simon Svensson | Register, ArrayList, sökning och CRUD |
| Dino Franzén | Menyer, Scanner, inloggning och felhantering |

Arbetsfördelningen är ett preliminärt förslag och bekräftas gemensamt vid kickoff den 9 december.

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
8. Referera till uppgiften i din Pull Request, exempelvis med `Closes #4`.
9. Markera uppgiften som redo för granskning.
10. När samtliga acceptanskriterier är uppfyllda och relevant kod är godkänd och mergad markeras uppgiften som Done.

Vid frågor eller hinder kommunicerar vi via Discord.

## Product Backlog

Nedan finns en översikt över projektets planerade arbetsuppgifter, uppdelade efter ansvarsområde.

Aktuell status, prioritering och tilldelning hanteras i GitHub Projects.

### Objektmodell

**Föreslagen ansvarig:** Johan Svensson

- [#2 – Implement abstract item class](https://github.com/simonvarmland/lost-and-found/issues/2)
- [#3 – Implement clothing and electronics subclasses](https://github.com/simonvarmland/lost-and-found/issues/3)

### Register och objekthantering

**Föreslagen ansvarig:** Simon Svensson

- [#4 – Implement item registry and display all items](https://github.com/simonvarmland/lost-and-found/issues/4)
- [#5 – Implement field-based search](https://github.com/simonvarmland/lost-and-found/issues/5)
- [#6 – Implement free text search](https://github.com/simonvarmland/lost-and-found/issues/6)
- [#7 – Implement add item functionality](https://github.com/simonvarmland/lost-and-found/issues/7)
- [#8 – Implement edit item functionality](https://github.com/simonvarmland/lost-and-found/issues/8)
- [#9 – Implement remove item functionality](https://github.com/simonvarmland/lost-and-found/issues/9)

### Menyer och användarinteraktion

**Föreslagen ansvarig:** Dino Franzén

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

Registerfunktioner och användarinteraktion utvecklas i samarbete där ansvarsområdena överlappar.

Backloggen är ett levande planeringsunderlag och uppdateras vid behov under projektets gång.

## Sprintmål

Sprintarnas omfattning, mål och tidsramar fastställs gemensamt vid kickoff den 9 december.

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

### Branch naming

Exempel:

- `feature/item-models`
- `feature/item-registry`
- `feature/console-menu`
- `fix/input-validation`
- `docs/project-setup`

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

Förslag på gemensam kodstandard:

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

Varje gruppmedlem genomför minst en radbaserad code review under Files changed enligt examinationsinstruktionerna.

## Definition of Done

Förslag på gemensamma kriterier för utvecklingsuppgifter:

- Funktionen är implementerad.
- Samtliga acceptanskriterier är uppfyllda.
- Funktionen är testad.
- Relevanta examinationskrav är uppfyllda.
- Pull Request är granskad och godkänd.
- Koden är mergad till main.
- Arbetsuppgiften är markerad som Done.

## AI-granskning

En AI-genererad metod eller klass implementeras och granskas i en separat Pull Request enligt examinationsinstruktionerna.

Gruppen granskar kodens korrekthet, integration och begriplighet. Eventuella förbättringar och slutsatser dokumenteras i samband med granskningen.

Samtliga gruppmedlemmar ska kunna förklara den AI-genererade koden.

## Arkitektur

Klassstruktur, konstruktorer och gemensamma metodsignaturer fastställs vid projektets uppstart och dokumenteras här.

## Körinstruktioner

Kompletteras när Java-versionen och projektstrukturen har fastställts.

## Projektperiod

7–18 december 2026

**MU26 – Grundläggande Java**