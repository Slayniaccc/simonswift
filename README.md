# SimonSwift

A Java implementation of the classic *Simon Says* memory game, built to run on a **SwiftBot** (Raspberry Pi-based robot) as part of university coursework (CS1704 / CS1814).

The game generates a sequence of LED colour flashes, and the player must repeat the sequence back correctly using the SwiftBot's inputs. Each successful round extends the sequence by one step, testing the player's memory and reaction speed.

## Features

- Randomised colour sequence generation, increasing in length each round
- LED output via SwiftBot hardware to display the sequence
- Input handling to capture and validate the player's response
- Game-state tracking for round progression, scoring, and win/loss conditions
- Modular class structure separating game logic from hardware control

## How It Works

1. The game lights up the SwiftBot's LEDs in a randomly generated sequence.
2. The player repeats the sequence using the corresponding inputs.
3. If correct, the sequence grows by one more step and repeats.
4. If incorrect, the game ends and the player's score (sequence length reached) is recorded.

## Tech Stack

- **Language:** Java
- **Build tool:** Maven
- **Hardware:** SwiftBot (Raspberry Pi-based robot)

## Project Structure

| File | Purpose |
|---|---|
| `simonswift.java` | Core game logic and SwiftBot LED/input control for the Simon Says game |

## Getting Started

This project is built as a Maven-enabled Java project intended to run on SwiftBot hardware.

```bash
git clone https://github.com/Slayniaccc/simonswift.git
cd simonswift
mvn compile
```

> Note: running the game requires a connected SwiftBot device; the LED and input calls in this project are written against the SwiftBot hardware API.

## What I Learned

- Translating a simple game's logic into a real-time, hardware-driven control loop
- Working with random sequence generation and state tracking across game rounds
- Structuring a small Java/Maven project with clear, single-responsibility classes
- Practising consistent, incremental version control through regular commits
