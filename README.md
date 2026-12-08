# 🌿 HabitFlow – Smart Habit Tracker

**Build better habits. Stay consistent. Make progress every day.**

HabitFlow is an Android habit-tracking application designed to help users establish positive routines, organize daily activities, and improve personal productivity. It provides a simple and intuitive platform for creating habits, setting reminders, organizing routines, and monitoring daily progress.

The application focuses on making habit tracking simple, accessible, and engaging through a clean interface and personalized habit management features.

---

## 📌 Table of Contents

- [About the Project](#-about-the-project)
- [Key Features](#-key-features)
- [Application Modules](#-application-modules)
- [Screenshots](#-screenshots)
- [Technology Stack](#-technology-stack)
- [Database Structure](#-database-structure)
- [Project Structure](#-project-structure)
- [Installation and Setup](#-installation-and-setup)
- [Future Enhancements](#-future-enhancements)
- [Project Objective](#-project-objective)
- [Developer](#-developer)

---

## 📖 About the Project

HabitFlow aims to help users develop consistency by turning everyday activities into manageable habits.

Users can personalize their experience during onboarding, select suggested habits, create custom routines, organize activities into categories, and configure reminders.

The application uses local database storage to retain habit information, making previously saved routines accessible when users reopen the application.

**Project Type:** Android Mobile Application  
**Project Name:** HabitFlow  
**Category:** Productivity & Lifestyle

---

## ✨ Key Features

### 1. Personalized Onboarding
- Introduction to the application's purpose and functionality.
- Selection of preferred habits during the onboarding process.
- Option to add a custom habit.
- Personalized starting experience for new users.

### 2. Habit Management
- Create new habits with personalized names and descriptions.
- Edit existing habit information.
- Organize habits into different categories.
- Manage active habits and their routines.
- Save and retrieve habit information.

### 3. Habit Categories

Users can organize habits into the following categories:

- Health
- Fitness
- Study
- Productivity
- Mindfulness
- Personal

### 4. Flexible Habit Scheduling
- Set habit frequency according to personal routines.
- Available frequency options:
  - Every day
  - Weekdays
  - Weekends
- Store selected scheduling preferences for each habit.

### 5. Personalized Reminder System
- Enable or disable reminders for individual habits.
- Select preferred reminder times.
- Schedule notifications for recurring habits.
- Receive notifications to stay consistent with daily routines.

### 6. Habit Suggestions
- Autocomplete suggestions while entering habit names.
- Predefined habit ideas to make habit creation easier.
- Support for custom habit names.

### 7. Daily Progress Tracking
- View the total number of habits.
- Monitor daily habit completion.
- Display progress through a visual progress indicator.
- Encourage consistency through daily tracking.

### 8. Clean and Intuitive User Interface
- Sage Green and Cream color palette.
- Nunito typography.
- Minimal and organized layouts.
- User-friendly navigation and interactive components.
- Designed to provide a comfortable habit-tracking experience.

---

## 📱 Application Screenshots

Screenshots will be added here as the application UI is finalized.

| Onboarding | Dashboard |
|---|---|
| Coming Soon | Coming Soon |

| Add Habit | Reminder |
|---|---|
| Coming Soon | Coming Soon |

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Application logic |
| XML | UI design and layouts |
| Android Studio | Development environment |
| Room Database 3 | Local data persistence |
| Material Design | UI components |
| Gradle | Project build management |

---

## 🗄️ Database Structure

HabitFlow uses Room Database for local data storage.

### Habit Entity

The application maintains habit information using the following fields:

| Field | Description |
|---|---|
| habitId | Unique identifier for each habit |
| name | Name of the habit |
| description | Additional habit details |
| category | Habit category |
| frequency | Habit repetition frequency |
| selectedDays | Selected days for scheduling |
| reminderTime | Configured reminder time |
| isActive | Indicates whether the habit is active |

**Database Table:** `habits`

**Data Storage:** Local device database.

---

## 📂 Project Structure

The project follows an organized Android application structure.

```text
HabitFlow/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/developlofi/habitflow/
│           │       ├── data/
│           │       │   ├── Habit.kt
│           │       │   ├── HabitDao.kt
│           │       │   └── HabitDatabase.kt
│           │       │
│           │       ├── MainActivity.kt
│           │       ├── AddHabitActivity.kt
│           │       ├── HabitReminderScheduler.kt
│           │       └── HabitReminderReceiver.kt
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   ├── mipmap/
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 🚀 Installation and Setup

Follow these steps to run HabitFlow locally.

**1. Clone the repository**

```bash
git clone https://github.com/Gaurav-Pandey-dev/HabitFlow
```

**2. Open the project**

- Launch Android Studio.
- Select Open Project.
- Navigate to the cloned HabitFlow directory.

**3. Sync the project**

Allow Gradle to download the required dependencies and complete synchronization.

**4. Run the application**

- Connect an Android device or start an emulator.
- Select the HabitFlow run configuration.
- Click the Run button.

**Requirements:**
- Android Studio
- Android SDK
- Compatible Android device or emulator
- Internet connection for initial dependency synchronization

---

## 🔮 Future Enhancements

Potential improvements planned for future versions:

- Weekly and monthly habit statistics.
- Habit streak tracking.
- Calendar-based habit history.
- Advanced progress visualizations.
- Dark mode support.
- Cloud backup and synchronization.
- Personalized productivity insights.
- Improved notification scheduling and management.

---

## 🎯 Project Objective

The primary objective of HabitFlow is to encourage positive lifestyle changes by providing users with a convenient platform to manage daily habits, track personal progress, and develop long-term consistency.

The project also demonstrates practical implementation of Android application development concepts, local database management, user interface design, and notification-based functionality.

---

## 👩‍💻 Developer

**Developed as a BCA Android Application Development Project.**

Created with dedication to learning, building, and improving.

---

### ⭐ Support

If you find HabitFlow interesting, consider giving the repository a ⭐ on GitHub.

**Build habits. Build consistency. Build a better you. 🌱**
