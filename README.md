# Wordle Game Clone

A Java console-based implementation of the popular Wordle word-guessing game with additional testing features.

## Features

- **Play Mode**: Classic Wordle gameplay with 6 attempts
- **Test Mode**: Advanced features for word management
  - Sort the word vault alphabetically
  - Shuffle the word vault randomly
  - Set custom 5-letter words
  - Display all available words
- Visual feedback with letter validation
- Keyboard tracking (shows used letters)
- Random word selection from 21-word vault

## How to Run

1. Compile the Java file:
```bash
javac Project.java
```

2. Run the program:
```bash
java Project
```

3. Choose mode:
   - Press `p` for Play mode
   - Press `t` for Test mode

## Gameplay

- Guess a 5-letter word
- **UPPERCASE letters**: Correct letter in correct position
- **lowercase letters**: Correct letter in wrong position
- **Strikethrough letters**: Letter not in word
- 6 attempts to guess correctly

## Test Mode Options

1. **Sort**: Alphabetically organize word vault
2. **Shuffle**: Randomize word order
3. **Custom Word**: Set specific word to guess
4. **Display**: View all words in vault

## Word Vault

Includes 21 five-letter words: prism, quark, bliss, glyph, quilt, crisp, joust, plumb, brawn, swift, grove, thorn, flint, grace, bloom, valor, squad, spire, cease, mirth

## Skills Demonstrated

- Array manipulation and sorting
- String processing
- User input validation
- Console-based UI design
- Game logic implementation
- Random number generation
- Switch statement usage
- Character validation
