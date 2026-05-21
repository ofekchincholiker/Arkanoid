# Arkanoid

A classic Arkanoid brick-breaker game built in Java as part of an Object-Oriented Programming course at Bar-Ilan University.

> **Architecture & design patterns** → [ARCHITECTURE.md](ARCHITECTURE.md)

---

## Screenshots

### Splash Screen
![Splash Screen](screenshots/splash.png)

### Gameplay
![Gameplay](screenshots/gameplay.png)

### Game Over
![Game Over](screenshots/gameover.png)

---

## Features

- 6 rows of colored blocks, each row a different color
- Ball physics with angle-based paddle regions (5 zones)
- Score tracking — +100 bonus for clearing all blocks
- Splash screen with animated ball
- Game over screen with final score and replay

---

## How to Play

| Key | Action |
|-----|--------|
| `←` | Move paddle left |
| `→` | Move paddle right |
| `Space` | Start / Restart |

Break all the blocks without letting the ball fall off the screen.

---

## Running the Game

**Requirements:** Java JDK, Apache Ant

```bash
git clone https://github.com/ofekchincholiker/Arkanoid.git
cd Arkanoid
ant run
```

| Command | Description |
|---------|-------------|
| `ant run` | Compile and run |
| `ant compile` | Compile only |
| `ant clean` | Delete compiled output |

---

## Project Structure

```
ass5/
├── src/
│   ├── Ass5Game.java
│   ├── GameSettings/
│   └── GameObjects/
├── biuoop-1.4.jar
├── build.xml
├── README.md
└── ARCHITECTURE.md
```

---

## Tech

- Java (no external frameworks)
- [biuoop](https://www.cs.biu.ac.il/) — Bar-Ilan graphics library
- Apache Ant build system
