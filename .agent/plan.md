# Project Plan

Build Readora, a premium Android e-book reader app. Key requirements:
- Support for PDF, EPUB, MOBI, TXT, RTF, and Video.
- Realistic page flip animations and Kindle/Apple Books-style UI.
- MVVM, Hilt, Room, Jetpack Compose.
- Splash screen with "Developed by Priyanshu".
- Modern Material 3 design with specific light/dark themes.
- Edge-to-edge display and adaptive app icon.

## Project Brief

# Project Brief: Readora

## Features
1. **Multi-Format Document Support**: A comprehensive reader supporting PDF, EPUB, and text-based formats (MOBI, TXT, RTF) along with integrated video playback.
2. **Immersive Reading UI**: A premium, Apple Books-inspired interface featuring realistic page flip animations and a modern Material 3 aesthetic.
3. **Library Management**: Persistent local storage to organize books, track reading progress, and manage bookmarks using a Room database.
4. **Adaptive Navigation & Layouts**: A fully responsive experience that adapts to phones, tablets, and foldables using state-driven navigation and multi-pane layouts.
5. **Branded Launch Experience**: A custom-designed splash screen featuring "Developed by Priyanshu" with a seamless edge-to-edge transition.

## High-Level Tech Stack
- **Kotlin**: Core language for robust and expressive app logic.
- **Jetpack Compose**: For building a modern, declarative, and high-performance UI.
- **Navigation 3**: State-driven navigation management for a predictable and scalable app flow.
- **Compose Material Adaptive**: Used to implement flexible layouts that automatically adjust to different screen sizes.
- **Room Database**: Local persistence layer for managing the e-book library and user data.
- **Hilt**: Dependency injection framework to maintain a clean MVVM architecture.
- **Kotlin Coroutines & Flow**: For handling asynchronous operations and reactive data streams.
- **Material 3**: Implementation of the latest Android design system with dynamic color support.

## Implementation Steps

### Task_1_Infrastructure_LibraryUI: Set up core architecture (Hilt, Room, Navigation 3) and implement the Splash screen and Library dashboard with adaptive layouts.
- **Status:** COMPLETED
- **Updates:** Set up Hilt, Room, and Navigation 3. Implemented Splash screen with "Developed by Priyanshu" and Library dashboard with Material 3 and adaptive layouts. App icon and color themes applied. Full edge-to-edge implemented.
- **Acceptance Criteria:**
  - Hilt and Room are configured
  - Splash screen displays 'Developed by Priyanshu'
  - Library screen shows a list/grid of books using Material 3
  - App builds and runs without crashing

### Task_2_ReadingEngine: Implement the reading engine for PDF and EPUB formats, including realistic page-flip animations and progress tracking.
- **Status:** COMPLETED
- **Updates:** Implemented PDF and EPUB reading engine. Added realistic 3D page-flip animations using Compose graphicsLayer. Integrated progress tracking with Room database. Created a unified ReaderScreen.
- **Acceptance Criteria:**
  - PDF and EPUB files can be opened and read
  - Realistic page-flip animations are implemented in the reader
  - Reading progress is saved to Room database

### Task_3_ExtendedFormats: Integrate support for MOBI, RTF, TXT files and add a video playback feature for multimedia content.
- **Status:** COMPLETED
- **Updates:** Integrated Media3 ExoPlayer for video playback. Added support for MOBI, RTF, and TXT files. Implemented a unified bookmarking system across all formats. Updated Room database to support bookmarks.
- **Acceptance Criteria:**
  - MOBI, RTF, and TXT files are renderable
  - Video files can be played within the app
  - Integrated bookmark system is functional

### Task_4_Polish_Verification: Refine the UI with Material 3 themes, edge-to-edge display, and an adaptive icon. Perform final verification.
- **Status:** IN_PROGRESS
- **Updates:** User requested removing demo files and adding a real file import feature. Coder will implement SAF file picker to import PDF, EPUB, MOBI, RTF, TXT, and Video files, and persist them in the Library database.
- **Acceptance Criteria:**
  - Material 3 light/dark themes are applied
  - Edge-to-edge display and Adaptive Icon are implemented
  - Final Run and Verify: No crashes, all features functional, UI matches requirements
  - Build passes and all existing tests pass
- **StartTime:** 2026-05-02 23:11:25 IST

