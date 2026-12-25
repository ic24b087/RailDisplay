# RailDisplay
ODE WS2026 – Remote Display

- Helmut Roser    (ic23b113@technikum-wien.at)
- Bernd Hofmann   (ic24b087@technikum-wien.at)
- Lukas Kammerer  (ic24b054@technikum-wien.at)

## Projektbeschreibung

Eine JavaFX-Anwendung zur zentralen Verwaltung einer digitalen
Abfahrtstafel eines Bahnhofs. Zugverbindungen und
Fahrgastinformationen können erstellt, bearbeitet und über TCP
an ein entferntes Display übertragen werden.

## Must Have Features (Genügend – 4)

- [ ] Zugverbindungen und Fahrgastinformationen können erstellt, bearbeitet und gelöscht werden.
- [ ] Inhalte können über TCP an ein entferntes Display übertragen und dort angezeigt werden.
- [ ] Inhalte können in einer Datei gespeichert und nach einem Neustart wieder geladen werden.

## Should Have Features (Befriedigend – 3)

- [ ] Die Schriftgröße sowie die Schrift- und Hintergrundfarbe der Abfahrtstafel können angepasst werden.
- [ ] Zugverbindungen können nach ihrer Abfahrtszeit sortiert werden.
- [ ] Die aktuelle Uhrzeit wird auf der Abfahrtstafel angezeigt und automatisch aktualisiert.

## Nice to Have Features (Gut – 2)

- [ ] Zugverbindungen können nach ihrem Zielort durchsucht werden.
- [ ] Die Abfahrtstafel kann zwischen Fenster- und Vollbildmodus wechseln (Responsive).
- [ ] Verspätungen können eingetragen und auf der Abfahrtstafel automatisch hervorgehoben werden.

## Overkill (Sehr Gut – 1)

- [ ] Gleisänderungen können eingetragen und auf der Abfahrtstafel hervorgehoben werden.
- [ ] Die verbleibenden Minuten bis zur Abfahrt werden automatisch angezeigt.
- [ ] Der Verbindungsstatus zwischen Server und Remote Display wird automatisch überwacht und angezeigt.

## Projektboard

https://github.com/users/ic24b087/projects/4

## Projektstart

- Repository klonen und in IntelliJ öffnen.
- Maven-Projekt laden.
- JDK 17 oder neuer verwenden.
- Die Run-Konfiguration `RailDisplay` ausführen.

## Gemeinsame Projektgrundlage

Folgende Klassen stehen für die Entwicklung der Features zur Verfügung:

| Klasse | Funktion |
|---|---|
| DisplayContent | Abstrakte Oberklasse für Anzeigeinhalte |
| TrainConnection | Zugnummer, Zielort, Abfahrtszeit und Gleis |
| PassengerInformation | Hinweistexte für Fahrgäste |
| ContentManager | Verwaltung der gemeinsamen Inhaltsliste |
| ContentConverter | Umwandlung zwischen Objekten und Strings |

## Gemeinsame Methoden

- `ContentManager.getContents()` – Zugriff auf die Liste vom Typ `List<DisplayContent>`
- `DisplayContent.getDisplay()` – Textdarstellung eines Inhalts
- `ContentConverter.serialize(content)` – Objekt in String umwandeln
- `ContentConverter.deserialize(line)` – String in Objekt umwandeln

Folgende Methoden sind bereits vorbereitet:

- `ContentManager.addContent(content)` – Inhalt hinzufügen
- `ContentManager.removeContent(content)` – Inhalt entfernen
- `ContentManager.setContents(contents)` – Inhaltsliste ersetzen

Diese drei Methoden müssen im Rahmen von Feature 1 noch implementiert werden.

## Datenformat

Für die Netzwerkübertragung und Dateispeicherung wird ein gemeinsames, durch Semikolon getrenntes Datenformat verwendet.

```text
TRAIN;RJ 560;Wien;14:30;3
INFO;Aufzug außer Betrieb
```

Die Umwandlung erfolgt über den vorhandenen ContentConverter. Semikolons und Zeilenumbrüche innerhalb einzelner Textfelder sind nicht erlaubt.

## Entwicklung der Must Have Features

### Feature 1 – Verwaltung der Abfahrtsdaten

- Verwaltungsoberfläche erstellen.
- Zugverbindungen und Fahrgastinformationen erstellen, bearbeiten und löschen.
- ContentManager erweitern und vorhandene Modellklassen verwenden.

Branch: `feature/content-management`

### Feature 2 – TCP-Datenübertragung (Bernd)

- TCP-Server und TCP-Client implementieren.
- ContentConverter für die Datenübertragung verwenden.
- Empfangene Inhalte auf einer Abfahrtstafel anzeigen.
- Blockierende Netzwerkoperationen außerhalb des GUI-Threads ausführen.

Branch: `feature/tcp-communication`

### Feature 3 – Persistente Datenspeicherung

- Inhalte aus `List<DisplayContent>` in einer Datei speichern.
- Gespeicherte Inhalte laden und als `List<DisplayContent>` zurückgeben.
- Vorhandenen ContentConverter verwenden.
- Fehler beim Speichern und Laden behandeln.

Branch: `feature/file-persistence`

## Entwicklungsrichtlinien

- Möglichst einfache, studienbriefnahe und modulare Implementierung.
- Entwicklung auf eigenen Feature-Branches.
- Keine zusätzlichen Libraries oder Frameworks ohne Rücksprache.
- Zeitintensive Operationen außerhalb des GUI-Threads ausführen.
- Features vor dem Merge in main testen.



