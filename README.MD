A complete UNO game simulation built in Java.
This application allows human players to compete against automated bots in a fully functional command-line interface with colored output.

 Overview:

This project implements the core mechanics of the official UNO card game using an object-oriented design.
It features a modular card system, turn-based game logic, action card effects, and basic AI behavior.

The game engine dynamically manages:

Player turns

Card validation

Special card effects

Direction changes

Draw penalties

Features

Object-Oriented card hierarchy (polymorphism & inheritance)

Full support for action cards (Skip, Reverse, Draw Two, Wild, Draw Four)

Color change logic with validation

Turn rotation and direction handling

UNO call and penalty system

Playable against AI bots

ANSI colored CLI interface

Architecture

The project is organized into two main packages:

uno
uno/Card

Core Components

Game.java → Main game controller

Deck.java → Card generation, shuffle, refill logic

Player.java → Human player logic

Bot.java → Basic AI implementation

Card System

Card (abstract base class)

ColoredCard

NumberCard

SkipCard

ReverseCard

DrawTwoCard

ChangeColorCard

DrawFourCard

Each card defines:

Whether it can be played

What action it applies

How it is displayed

Getting Started
Requirements

Java JDK 8+

Terminal with ANSI color support

Compile

From the root directory:

javac uno/*.java uno/Card/*.java

Run
java uno.Main


Make sure a Main class initializes the game properly.

 Notes

Deck size is slightly different from the official 108-card UNO deck (currently under adjustment).

Bots do not yet call "UNO" or denounce players.

AI logic is intentionally simple for accessibility.

 Future Improvements

Smarter AI behavior

Official deck calibration

GUI version (JavaFX or Swing)

Online multiplayer mode