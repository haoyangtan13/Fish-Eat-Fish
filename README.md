# Fish Eat Fish 🐟

**A desktop arcade game in JavaFX: eat smaller fish, avoid bigger ones, and grow to climb the leaderboard.**

![Java](https://img.shields.io/badge/Java-23-ED8B00?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-17-007396)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)

<!-- TODO: add a gameplay screenshot or GIF here, e.g. docs/gameplay.gif -->

## Features

- **Gameplay:** steer your fish with the keyboard, eat smaller fish to score and level up, and avoid larger predators
- **Progression:** levels, increasing enemy sizes (small → medium → big → giant) and level-up sound effects
- **Accounts:** sign up and log in, with SHA-256 password hashing and case-sensitive usernames
- **Persistence:** every run is saved to MySQL (score, level, fish eaten, play count)
- **Leaderboard:** global high-score table across all players
- **Menus:** main menu, pause menu and game-over screen, with background music

## Tech stack

Java 23 · JavaFX 17 (controls, media) · MySQL 8 via JDBC · Maven

## Project structure

```
src/main/java/com/example/fisheatfish/
  Main.java              Entry point
  game/                  GameScene, PlayerFish, EnemyFish, scoring
  menus/                 Login, SignUp, MainMenu, Pause, GameOver
  utils/                 DatabaseConnection (JDBC), PasswordHasher
src/main/resources/      Sprites, background and sound effects
```

## Getting started

### 1. Create the database

```sql
CREATE DATABASE authentication;
USE authentication;

CREATE TABLE users (
  id        INT AUTO_INCREMENT PRIMARY KEY,
  username  VARCHAR(50)  NOT NULL UNIQUE,
  name      VARCHAR(100) NOT NULL,
  password  CHAR(64)     NOT NULL          -- SHA-256 hex
);

CREATE TABLE player_scores (
  id              INT AUTO_INCREMENT PRIMARY KEY,
  user_id         INT NOT NULL,
  score           INT NOT NULL,
  level           INT NOT NULL,
  fish_eaten      INT NOT NULL,
  gameplay_count  INT NOT NULL,
  date_played     DATETIME NOT NULL,
  FOREIGN KEY (user_id) REFERENCES users(id)
);
```

### 2. Configure the connection

The app reads its database settings from environment variables (defaults shown):

| Variable | Default |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/authentication` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | *(empty)* |

### 3. Run

Open the project in IntelliJ IDEA (or any IDE with Maven support), add `lib/mysql-connector-java-8.0.30.jar` as a library, and run `com.example.fisheatfish.Main`.

Images and sounds are loaded from the classpath (`src/main/resources`), so the game runs from any folder.

## Author

**Tan Hao Yang** — [@haoyangtan13](https://github.com/haoyangtan13)

Built as a programming course project at Universiti Malaya.
