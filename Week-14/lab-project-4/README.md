# Project 4: Catacomb Crawler

## Project Description
Catacomb Crawler is a text-based Java game where the player controls a hero exploring a catacomb filled with monsters. The goal is to reach the exit in the southeast corner.

The game uses object oriented programming to create the hero and monsters. It also uses random numbers to place monsters and determine damage during battles.

## Project Guide

### Dependencies
* Java Development Kit (JDK)
* VSCode or another Java IDE.

### How to run the project
**1.** Open a terminal

**2.** Compile both files using `javac Actor.java Main.java`

**3.** Run the game using `java Main`

### How to play the game
**1.** Enter the character's name.

**2.** Choose a catacomb size between 5 and 10.

**3.** The hero starts in the northwest corner with 100 health.

**4.** Enter a direction to move.

* North
* South
* East
* West

**5.** Fight monsters entering rooms they are occupying.

**6.** Each movement will cost the hero 2 health points.

**7.** Reach the southeast corner to escape the catacomb.

## Lessons Learned

* Use ArrayLists to store and manage monsters
* Implement character movement and combat
* Fixed a bug where monsters were being created but said it sniffed 0 monsters 