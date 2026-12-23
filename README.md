# Assignment 2 — Albina's playlists

## 1. What the program does

The program keeps songs in two playlists, csgo and matematika. They share one Radiohead song, Jigsaw Falling Into Place, so both show the same plays and likes. The program stores one artist per song, so Love$ick by Mura Masa featuring A$AP Rocky is listed under A$AP Rocky here. The sample song Albina has an unknown artist and length. The reports show the song order and the total known time.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Open a terminal in the project folder with JDK 17 or newer.

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main

![Playlist reports](docs/screenshots/Main.png)

### LabTests

![23 passed, 0 failed](docs/screenshots/LabTests.png)

## 3. Design and a bug

**Why can getArtist() return the same object?** Artist has final fields and no setters. A caller cannot change its data. An array can change even if the field is final. If getSongs() returned the original array, setting copy[1] to null would remove Jigsaw from that position without changing count. A new array keeps the order safe and still holds the same songs.

**Why is this aggregation?** A song can exist without a playlist. Main removes Jigsaw from csgo, but the same song stays in matematika with three plays and two likes.

**What bug came up during testing?** With Arabic language settings, String.format used local digits. Two tests expected digits like those in 4:09 and failed. The final code builds the time from minutes and seconds and adds a zero when the seconds are below 10. All 23 tests passed with both language settings.


## 4. AI use

AI tools were used only as a study and review aid. They helped me better understand the concepts behind the assignment, check whether my code worked as expected, spot potential errors, and refine the wording of my commit messages and README. All code was written, edited, and tested independently by me.

