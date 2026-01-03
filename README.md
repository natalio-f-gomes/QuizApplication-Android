# QuizApplication-Android
### This Readme was generated with AI
A comprehensive quiz application built with Kotlin and Jetpack Compose that features user authentication, multiple quiz categories, score tracking, and a complete user profile management system.

## Overview

FinestQuiz is a full-featured Android quiz app that allows users to create accounts, take quizzes across various categories, track their performance over time, and manage their profiles. All data is stored locally using SQLite for privacy and offline functionality.

## Features

### 🔐 Authentication System
- **User Registration**: Create accounts with username, password, first name, and last name
- **Login System**: Secure authentication with password visibility toggle
- **Input Validation**: 
  - Minimum 6 characters for username and password
  - Special characters and numbers required in passwords
  - No special characters in names or usernames
  - Password confirmation matching

### 📝 Quiz Functionality
- **Multiple Categories**: Organized quizzes by topic
- **Multiple Choice Questions**: Checkbox-based answer selection
- **Navigation**: Previous/Next buttons to review answers
- **Real-time Progress**: Question counter showing current position

### 📊 Score Tracking & Dashboard
- **Immediate Results**: Score display after quiz completion
- **Detailed Review**: See all questions with your answers vs. correct answers
- **Quiz History**: Complete history of all attempted quizzes
- **Statistics Dashboard**:
  - Average score percentage
  - Best score achieved
  - Total quizzes completed
  - Recent activity timeline

### 👤 User Profile Management
- **View Profile**: Display user information including name, username, and password
- **Edit Profile**: Update first name, last name, and password
- **Password Visibility**: Toggle to show/hide password
- **Secure Logout**: Clear session and return to login

### 📱 Modern UI/UX
- **Material Design 3**: Clean, modern interface
- **Bottom Navigation**: Quick access to Dashboard, Quizzes, Terms & Privacy, and Account
- **Responsive Layout**: Adapts to different screen sizes
- **Color-Coded Scores**: Visual feedback (Green ≥80%, Orange ≥60%, Red <60%)

## Project Structure

```
com.example.finestquiz/
├── Database/
│   ├── DBSetup.kt                 # SQLite database schema and helper
│   ├── UserRepository.kt          # CRUD operations for users
│   └── QuizHistoryRepository.kt   # Quiz record management
│
├── interfaceLogic/
│   ├── HomePage.kt                # Landing page with login/register
│   ├── LoginPage.kt               # User login screen
│   ├── RegistrationPage.kt        # New user registration
│   ├── WelcomePage.kt             # Main app container with navigation
│   ├── NavigationBar.kt           # Bottom nav configuration
│   │
│   └── individualPages/
│       ├── DashBoard.kt           # Statistics and quiz history
│       ├── QuizPage.kt            # Quiz taking interface
│       ├── QuizScorePage.kt       # Results display
│       ├── AccountPage.kt         # Profile viewing
│       ├── ProfileUpdatePage.kt   # Profile editing
│       └── TermsAndPrivacyPage.kt # Legal information
│
├── Objects/
│   ├── QuizData.kt                # Quiz content and categories
│   ├── QuizRecord.kt              # Data model for quiz results
│   └── UserAccountManager.kt      # User session management
│
└── MainActivity.kt                 # App entry point and navigation
```

## Database Schema

### Users Table
- `_ID`: Auto-incremented primary key
- `userID`: Unique UUID
- `username`: Unique username (UNIQUE, NOT NULL)
- `firstName`: User's first name
- `lastName`: User's last name
- `password`: User's password (NOT NULL)

### Quiz History Table
- `_ID`: Auto-incremented primary key
- `username`: Foreign reference to user (NOT NULL)
- `quizID`: Unique quiz attempt identifier
- `category`: Quiz category/topic
- `score`: Number of correct answers
- `totalQuestions`: Total questions in quiz
- `date`: Timestamp of completion
- `percentage`: Score as percentage

**Database Location**: `/data/data/com.example.finestquiz/databases/FinestQuiz.db`

## Key Components

### Authentication Flow
1. **HomePage** → Initial screen with Login/Register options
2. **RegistrationPage** → Account creation with validation
3. **LoginPage** → Authentication check
4. **WelcomePage** → Main app hub after successful login

### Quiz Flow
1. **Dashboard/Quizzes Tab** → Browse available categories
2. **QuizPage** → Answer questions with checkbox selection
3. **QuizScorePage** → View results and review answers
4. **Auto-save to History** → Records stored in database

### Navigation Structure
- **Outer NavController**: App-level navigation (Login → Welcome)
- **Inner NavController**: Tab navigation within WelcomePage
- **Bottom Navigation Bar**: Dashboard, Quizzes, Terms & Privacy, Account

## Data Models

### User
```kotlin
data class User(
    val userID: String,
    val username: String,
    val firstName: String,
    val lastName: String,
    val password: String
)
```

### QuizRecord
```kotlin
data class QuizRecord(
    val username: String,
    val category: String,
    val score: Int,
    val totalQuestions: Int,
    val date: String,
    val percentage: Int
)
```

## Security Features

- Password visibility toggles on all password fields
- Local-only data storage (no cloud sync)
- Password requirements enforcement
- Unique username validation
- Session management with logout functionality

## Validation Rules

**Username & Password**:
- Minimum 6 characters
- Passwords must contain at least one special character and one number
- No special characters allowed in usernames

**Names**:
- Cannot be empty
- No special characters allowed

## How to Run

1. Clone the repository
2. Open in Android Studio
3. Ensure you have the necessary dependencies:
   - Jetpack Compose
   - Material3
   - Navigation Compose
   - SQLite (built-in)
4. Build and run on an Android device or emulator (API 21+)

## Database Operations

### User Management
- `addUser()`: Create new user account
- `authenticateUser()`: Verify login credentials
- `getUserByUsername()`: Retrieve user details
- `updateUser()`: Modify user information
- `deleteUser()`: Remove user account

### Quiz History
- `addQuizHistory()`: Save quiz results
- `getQuizHistoryByUsername()`: Fetch user's quiz records
- `getAllQuizHistory()`: Retrieve all quiz attempts

## Future Enhancements

Potential improvements:
- Quiz difficulty levels
- Timed quizzes
- Leaderboards
- Achievement badges
- Social features (friend challenges)
- Quiz creation by users
- Import/export quiz data
- Dark mode support
- Offline quiz sync
- Profile pictures
- Password recovery

## Technical Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Navigation**: Navigation Compose
- **Database**: SQLite with custom helper
- **Design**: Material Design 3
- **Architecture**: MVVM-inspired with repository pattern

## Privacy & Terms

The app includes a comprehensive Terms & Privacy page that outlines:
- Data collection practices
- Local storage policy
- User rights and responsibilities
- Age requirements (13+)

All user data is stored locally on the device and never shared with third parties.

## License

This is a student/educational project.

---

**Database Access (Android Studio)**:
1. View → Tool Windows → Device File Explorer
2. Navigate to: `/data/data/com.example.finestquiz/databases/`
3. Download `FinestQuiz.db` to inspect with SQLite browser