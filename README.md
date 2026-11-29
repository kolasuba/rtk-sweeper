# RTK's Sweeper

Minesweeper that has attempted to optimize gameplay by reducing all functions to a single button

## The Problem

I’ve been playing minesweeper for a very long time and one of my biggest conflicts is deciding which platform I play on. On one hand the google minesweeper’s mouse keybinds provide a useful highlighting tool that allows one to play the game more efficiently. But on the other, the webpage’s version, various functions are fitted onto a singular button, the space key, that allows for an even more efficient run. The combination of these two specific functions would be very convenient to increase my PR time.

## How It Works

The first input will always guarantee a safe tile, after that 40 tiles are randomly decided as bombs. The user may then interact and play minesweeper with just M1 inputs, no flags necessary.

![System diagram](docs/sweeper-flowchart.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Java Swing, GridLayout, BorderLayout, ArrayList, Random, Color
- **External tools:** Git, Github
- **Data Storage:** Runtime Memory

## Setup

```bash
git clone https://github.com/kolasuba/rtk-sweeper
cd rtk-sweeper
cd src
javac Main.java
java Main.java
```

## Usage
Successful Bootup:

![System diagram](docs/example-run.png)

Walkthrough link:
https://youtu.be/8stLOZoH2-Q


## Roadmap

- [ ] Custom keybinds
- [x] Win Counter
- [ ] Multiple Difficulties
- [ ] Leaderboards
- [ ] Tutorial
- [ ] Custom Difficulties

## Author

Kolasuba, https://github.com/kolasuba
