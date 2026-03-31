# Project Plan

FocusTimer: A Pomodoro-style Focus Timer application using Jetpack Compose and Material 3. 
- Light-red ("tomato") color motif.
- Toggle between "Focus" (25 min), "Short Break" (5 min), and "Long Break" (15 min) using a Segmented Button row.
- Large countdown timer (MM:SS) in the center.
- Circular progress bar around the timer.
- Large "Play/Pause" button and a smaller "Reset" button.
- When timer hits 00:00: show a snackbar and play a default system notification sound.
- Adaptive app icon.
- Full Edge-to-Edge display.

## Project Brief

# Project Brief: FocusTimer

## Features
- **Pomodoro Timer Modes**: Seamlessly switch between Focus (25 min), Short Break (5 min), and Long Break (15 min) sessions using a Material 3 Segmented Button.
- **Visual Progress Tracking**: A large, centered MM:SS countdown timer accompanied by a circular progress bar that visually represents session completion.
- **Intuitive Session Controls**: Prominent Play/Pause and Reset buttons designed for quick interaction and flow management.
- **Completion Notifications**: Instant feedback via a Snackbar and a system notification sound when the countdown reaches zero.
- **Modern Android Experience**: A vibrant "tomato" red theme utilizing Material 3, full Edge-to-Edge display implementation, and an adaptive app icon.

## High-Level Technical Stack
- **Kotlin**: The core programming language for robust and concise development.
- **Jetpack Compose**: Modern declarative UI toolkit used to build the Material 3 interface.
- **Kotlin Coroutines**: For efficient, non-blocking timer logic and asynchronous operations.
- **KSP (Kotlin Symbol Processing)**: Used for high-performance code generation.
- **Lifecycle & ViewModel**: To manage the timer state and ensure persistence through configuration changes.

## Implementation Steps

### Task_1_Setup_Theme_And_Logic: Set up the Material 3 'tomato' theme, enable Edge-to-Edge display, and implement the ViewModel timer logic.
- **Status:** COMPLETED
- **Updates:** Set up the Material 3 'tomato' theme, enabled Edge-to-Edge display, and implemented the ViewModel timer logic.
- **Acceptance Criteria:**
  - Material 3 theme with 'tomato' red motif is implemented.
  - Edge-to-Edge display is enabled in MainActivity.
  - ViewModel handles 25min, 5min, and 15min durations using Coroutines.
  - Timer logic supports start, pause, and reset functionality.

### Task_2_Build_Timer_UI: Implement the main FocusTimer screen using Jetpack Compose and Material 3 components.
- **Status:** COMPLETED
- **Updates:** Implemented the main FocusTimer screen using Jetpack Compose and Material 3 components.
- **Acceptance Criteria:**
  - Segmented Button row allows switching between Focus, Short Break, and Long Break.
  - Circular progress bar and MM:SS text are centered and update in real-time.
  - Play/Pause and Reset buttons are functional and follow M3 design.
  - UI is responsive and adheres to the 'tomato' red color scheme.

### Task_3_Notifications_And_Assets: Implement completion feedback (Snackbar and sound) and create the adaptive app icon.
- **Status:** COMPLETED
- **Updates:** Finalized completion feedback (Snackbar and sound) and created the adaptive app icon.
- **Acceptance Criteria:**
  - Snackbar is displayed when the timer reaches 00:00.
  - Default system notification sound plays on timer completion.
  - Adaptive app icon is created and configured for the project.

### Task_4_Run_And_Verify: Perform a final run of the application to verify stability, logic, and UI consistency.
- **Status:** COMPLETED
- **Updates:** Performed a final run of the application to verify stability, logic, and UI consistency.
- Verified that the 'Tomato Red' (#FF6347) theme is consistently applied by disabling Dynamic Color.
- Confirmed that Segmented Button labels ('Focus', 'Short Break', 'Long Break') are now consistently capitalized.
- Validated that full Edge-to-Edge display is correctly implemented with transparent status and navigation bars.
- Ensured that `isAppearanceLightStatusBars` and `isAppearanceLightNavigationBars` correctly adjust for light and dark modes.
- Verified that timer modes, controls (Start, Pause, Reset), and completion feedback (Snackbar and sound) all work as expected.
- The critic_agent confirmed alignment with all requirements and found the app to be stable and visually consistent.
- Final build and verification complete.
- **Acceptance Criteria:**
  - App builds and runs without crashes.
  - Timer modes and controls work as expected.
  - All existing tests pass.
  - The critic_agent confirms alignment with user requirements and reporting of any UI issues.
- **Duration:** N/A

