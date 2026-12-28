# Financial Flashcards (Android)

Android flashcard app for learning financial-literacy terms, with full
add / view / update / delete functionality stored in a local SQLite database.
Coursework: Android Application Development (2024), Boston City Campus.

## Features
- Add flashcards (question / answer) with empty-input validation
- View all cards in a list (long-press for update/delete options)
- Update a card by ID · Delete a card with confirmation dialog
- Local persistence via SQLite (`DBHelper`, `SQLiteOpenHelper`)

## Tech stack
Java · XML layouts · SQLite · Android Studio

## Project layout
Source lives in `FinancialFlashcards/` — open that folder in Android Studio.

## Status note
Data layer and screens complete; this repository preserves the original
coursework structure. A follow-up commit will tidy packaging and build config.