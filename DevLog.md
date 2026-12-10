# Development Log — COMPLE

## Project Information
- **Project:** COMPLE — Word Ladder Game
- **Repository:** https://github.com/vanzele/COMPLE_Project
- **Team:** Vanzel Essien, Jaclyn Pham, Jayden Danquah, Rowan Sharwood
- **Platform:** Android (Java)
- **Last Updated:** 2026-12-10
---

## Development Progress

| Task | Description | Assigned To | Status |
|------|-------------|-------------|--------|
| 1 | Game Architecture | Vanzel | COMPLETE |
| 1.5 | Word Validation & Word List | Vanzel | COMPLETE |
| 2 | Starter UI & Game Logic | Jayden, Jaclyn, Rowan | COMPLETE |
| 3 | Persistence & Statistics | Jayden, Jaclyn | COMPLETE |
| 4 | Integration & Testing | Vanzel, Rowan | COMPLETE |
| 5 | UI Polishing | Jaclyn | COMPLETE |
| 6 | Difficulty Selection (Optional) | Jaclyn, Vanzel | Not Started |

**Status Options:** Not Started / In Progress / Completed / Blocked

---

## Development Entries

---

### Entry 1 — 2026-11-18

**Developer(s):**
Vanzel

**Task(s) Worked On:**
Created basic app structure, Created screen Fragments, setup nav_graph, created word list draft

**Challenges Encountered:**
- N/A

**Testing & Verification:**
- App runs w/o crashing

**Next Steps:**
- Basic UI implementation
---

### Entry 2 — 2026-11-30

**Developer(s):**
Jaclyn

**Task(s) Worked On:**
Created UI for main menu, game, help, stats, and results (subject to change). Added tool bar for title

**Challenges Encountered:**
- N/A

**Testing & Verification:**
- App runs w/o crashing

**Next Steps:**
- Update navigation to get to each screen. Add a bottom nav bar.
---

### Entry 3 — 2026-12-01

**Developer(s):**
Jayden

**Task(s) Worked On:**
- Added IDs to views in XML layouts
- Constructed navigation logic between menu, game, results, and statistics fragments using onClickListeners

**Challenges Encountered:**
- N/A

**Testing & Verification:**
- Ran app and verified buttons on each fragment navigate to designated destinations

**Next Steps:**
- Implement bottom navigation
- Begin implementing game logic
---

### Entry 4 — 2026-12-03

**Developer(s):**
Jayden

**Task(s) Worked On:**
- Added bottom navigation bar
- Added navigation controller to MainActivity

**Challenges Encountered:**
- N/A

**Testing & Verification:**
- Ran app and verified menu buttons navigate to designated fragments

**Next Steps:**
- Begin implementing game logic
---

### Entry 5 — 2026-12-03

**Developer(s):**
Rowan

**Task(s) Worked On:**
- Implemented core game logic in GameFragment
- Added random starting word selection, word submissions, move counting, and word ladder progression
- Implemented word validation to ensure each guess is a valid four-letter word and only changes one letter
- Added checks to prevent players from submitting the same word twice in a row

**Challenges Encountered:**
- Merge conflicts caused by Gradle-generated files
- Issues with submitting words using the emulator keyboard

**Testing & Verification:**
- Ran app and tested valid and invalid word submissions
- Verified move counter and word ladder update correctly after each valid guess

**Next Steps:**
- Integrate results and statistics functionality
- Further expand valid word list
---

### Entry 6 — 2026-12-06

**Developer(s):**
Vanzel

**Task(s) Worked On:**
- fixed issue where end of game doesnt take player to results fragment
- extended valid words list
- added code_min_moves as a list of starting words and their minimum required guesses
- Implemented data and game persistence via SharedPreference

**Challenges Encountered:**
- N/A

**Testing & Verification:**
- Ran app and verified new valid words were accepted, and minimum required guesses displayed during results screen.
- Tested data persistence through statistics screen, and game persistence by closing game and ensuring saved states.

**Next Steps:**
- Polish UI
- Implement screen scrolling for high guess rounds
- potentially futher expand valid word list
---

### Entry 7 — 2026-12-07

**Developer(s):**
Jaclyn

**Task(s) Worked On:**
- Updated the game screen to support scrolling when the word ladder contains multiple guesses.

**Challenges Encountered:**
- N/A

**Testing & Verification:**
- Tested app by guessing many words. Confirm app automatically scrolls when too many words on screen.
**Next Steps:**
- Continue polishing UI
- Further expand valid word list
- Final integration and testing
---

### Entry 8 — 2026-12-08

**Developer(s):**
Rowan

**Task(s) Worked On:**
- Polished UI and updated bottom navigation colors
- Added main menu button to game screen
- Adjusted positioning of move counter
- Imported application icon designed by Jaclyn
- Added current and best streak functionality
- Added full statistics button to results screen
- Addressed minor keyboard and gameplay state issues

**Challenges Encountered:**
- Game progress resetting when rotating device
- Difficulty getting streak values to update correctly

**Testing & Verification:**
- Tested gameplay and navigation between screens
- Verified game progress is preserved when rotating device
- Tested streak functionality by completing multiple games

**Next Steps:**
- Further expand valid word list
- Final UI adjustments and testing
---

### Entry 9 — 2026-12-10

**Developer(s):**
Rowan

**Task(s) Worked On:**
- Expanded valid word list to approximately 3,000 words
- Updated README with game information and installation instructions
- Added main menu button to help screen
- Made final adjustments to starting words and minimum move values
- Worked on final project report and documentation

**Challenges Encountered:**
- Minimum moves displaying N/A for a starting word
- Ensuring final word lists were consistent with each other

**Testing & Verification:**
- Tested additional valid words during gameplay
- Tested game completion and results screen

**Next Steps:**
- Generate final APK
- Finalize project report and submit application
- Final release (v1.0) ready for submission
---


## Major Milestones

| Milestone | Completion Date | Status |
|-----------|-----------------|--------|
| Project Architecture Established | 11-18-2026 | COMPLETE |
| Word List & Validation Implemented | 12-03-2026 | COMPLETE |
| Core Game Functional | 12-03-2026 | COMPLETE |
| Shared Preference  Interated | 12-05-2026 | COMPLETE |
| Integration Testing Completed | 12-07-2026 | COMPLETE |
| Final Release | 12-10-2026 | IN-PROGRESS |

---

## Notes & Decisions
- Decided to scrap the difficulty system for a future project goal
- Decided to not incorperate a full, program-ran BFS algorithm into application due to high cost and time complexity
