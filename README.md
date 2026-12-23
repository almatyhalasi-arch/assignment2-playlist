# Assignment 2: Playlist

## 1. Overview
This program builds the core model of a music player application in Java using encapsulation and object relationships. The immutable `Artist` class stores validated metadata (name, genre, and debut year) and cannot be modified after creation. The `Song` class references one `Artist`, tracks play and like counts safely (allowing at most one like per play), and formats durations cleanly without crashing on invalid inputs. The `Playlist` class stores songs in a fixed-size array with capacity clamped between 1 and 100, supporting safe add/remove/reorder operations, play-all tracking, duplicate prevention by reference (`==`), and defensive copying via `getSongs()`.

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Screenshots

#### `Main` Output
![Main Output (Part 1)](docs/screenshots/main-output-1.jpg)
![Main Output (Part 2)](docs/screenshots/main-output-2.png)

#### `LabTests` Output
![LabTests Output](docs/screenshots/tests-output.jpg)

## 3. Reflection Questions
- **Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
  `Artist` is immutable: all of its fields are `private final` and it has no setters, so returning the `Artist` reference directly cannot let external code corrupt its state. By contrast, a Java array (`Song[]`) is always mutable; if `getSongs()` returned the internal `songs` array directly, callers could overwrite elements (including putting `null` or duplicates inside), breaking the playlist's `count`, order, and duplicate-free invariants. Returning a new array of length `count` protects the playlist's internal structure while still referencing the same `Song` objects.

- **Why is the link between `Playlist` and `Song` an aggregation?**
  A `Song` has an independent lifecycle and can exist outside any playlist or be shared across several playlists at the same time (just as `"Aershen"` is shared between `Study Mix` and `Chill Vibes` in `Main`). Removing a song from a playlist or discarding the playlist does not destroy the `Song` object, which is the defining property of aggregation rather than composition.

- **One bug you met and how you fixed it:**
  When computing `likeRate()`, writing `likes / plays` directly performs integer division and evaluates to `0.0` whenever `likes < plays` (for example, `1 / 2 == 0`). Casting `likes` to `double` first—`(double) likes / plays`—and returning `0.0` when `plays == 0` fixed the calculation and avoided division by zero.

## 4. AI Use
- **Tool:** Gemini (Antigravity)
- **Purpose:** Used to understand the assignment specification, scaffold the project structure and IntelliJ configuration, implement the five Java classes (`Artist`, `Song`, `Playlist`, `Main`, `LabTests`), generate the UML class diagram (`docs/classes.png`), and draft `README.md`.
- **Parts touched:**
  - `src/Artist.java`, `src/Song.java`, `src/Playlist.java`, `src/Main.java`, `src/LabTests.java`
  - `docs/classes.png` and `README.md`
  - `.gitignore` and local IntelliJ config (ignored by Git)
- **Notes:** AI code completion inside IntelliJ IDEA is turned off.
