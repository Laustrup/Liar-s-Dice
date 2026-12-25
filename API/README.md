# Liar's dice

## Project

 -- -

### Description

This is a project originally created for the purpose of being rather simple and improve my hosting and dev-ops skills.

It is a game based on a Danish bar dice game.

### Project Setup

All there is needed for this application, besides the necessary tools like Java 25,
is to add the database info for the application to be used in `resources/secrets/database_secrets.properties`, which is hidden by `.gitignore`.
The fields in the property file has to fit the keys as in the `DatabaseConfiguration` class.
There is a script to initialize the database at `resources/sqls`, which is just to create the database. Currently, there are no database version control, but it might be added later if needed.

## Game rules

 -- -

The game can have 2 -> * amount of players.

Usually there are plenty of different local rules to this game, which is later on meant to be implemented as options in game rules.

First of all, the main goal in this game is guessing the amount of a specified eyes collection is in total with only knowing their own dices.

Eyes of 1 count as a joker, meaning it will always count as the chosen assumption of eyes.

It is turn based and on each turn, the current player has two options:

  * Guess an amount that is higher than the previous assumption.

    Either the amount should rise, or the eyes. If the amount is higher, then the eyes can be any value


  * Don't believe the current assumption.

Whenever someone don't believe the current assumption, the total amount of eyes has to be either the same or higher.

In case that it is lower, then the own who were guessing looses, but otherwise it is the one who didn't believe the assumption.

Everyone except the one who lost puts away a dice. In order to win a game, the player should have no dices. The game continues until only one player has any dices left.