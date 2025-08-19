# 🔐 Simple Login Page with Welcome Page

A beginner-friendly Android application built with **Kotlin** that demonstrates user authentication, input validation, and navigation between activities. This project covers fundamental Android development concepts with modern UI design.

## 📱 Features

### Core Functionality
- **User Authentication** - Secure login with credential validation
- **Input Validation** - Real-time validation with error messages
- **Activity Navigation** - Smooth transitions using Intents
- **Material Design UI** - Clean, modern interface following Android guidelines

### Enhanced Features
- **🔒 Forgot Password Dialog** - Helper dialog with demo credentials
- **⚠️ Login Attempt Limiting** - Maximum 3 attempts with counter
- **💾 User Persistence** - Remembers last logged-in user using SharedPreferences
- **👤 User Profile** - Additional profile page with user information
- **🕒 Login Timestamp** - Displays login time on welcome screen

## 🚀 Demo Credentials

```
Username: admin
Password: password123
```

## 📸 Screenshots

```
[Login Screen]     [Welcome Screen]     [Profile Screen]
┌─────────────┐   ┌─────────────┐     ┌─────────────┐
│   🔐 Icon   │   │   👋 Icon   │     │   👤 Icon   │
│             │   │             │     │             │
│ Welcome     │   │ Welcome     │     │ User Profile│
│ Back!       │   │ back, admin!│     │             │
│             │   │             │     │ Username:   │
│ [Username ] │   │ Logged in:  │     │ admin       │
│ [Password ] │   │ Aug 19, 2025│     │             │
│             │   │             │     │ Email:      │
│ Forgot Pass?│   │ [VIEW PROF] │     │ admin@ex... │
│             │   │ [SETTINGS ] │     │             │
│ [ LOGIN   ] │   │             │     │ Member:     │
│             │   │ [ LOGOUT  ] │     │ Jan 2024    │
│ Demo: admin │   │             │     │             │
│ /password123│   │             │     │ [   BACK  ] │
└─────────────┘   └─────────────┘     └─────────────┘
```

## 🛠️ Technical Implementation

### Skills Covered
- **EditText** - Text input with validation
- **Toast Messages** - User feedback and error handling
- **Intents** - Navigation between activities with data passing
- **SharedPreferences** - Local data storage
- **Material Design** - Modern UI components
- **Input Validation** - Form validation with error states

### Architecture
```
MainActivity (Login)
    ↓ (Successful Login)
WelcomeActivity
    ↓ (View Profile)
ProfileActivity
```

## 📂 Project Structure

```
app/src/main/
├── java/com/example/welcomepage/
│   ├── MainActivity.kt          # Login screen logic
│   ├── WelcomeActivity.kt       # Welcome screen after login
│   └── ProfileActivity.kt       # User profile page
├── res/
│   ├── layout/
│   │   ├── activity_main.xml    # Login UI layout
│   │   ├── activity_welcome.xml # Welcome UI layout
│   │   └── activity_profile.xml # Profile UI layout
│   ├── values/
│   │   ├── colors.xml           # App color scheme
│   │   ├── styles.xml           # Button and UI styles
│   │   └── strings.xml          # String resources
│   └── drawable/
│       ├── button_background.xml
│       ├── edittext_background.xml
│       └── profile_card_background.xml
└── AndroidManifest.xml          # App configuration
```

## 🎯 Learning Objectives

This project teaches:

1. **Activity Lifecycle** - Understanding onCreate() and activity management
2. **UI Components** - Working with EditText, Button, TextView
3. **Event Handling** - Click listeners and user interactions
4. **Data Validation** - Input checking and error handling
5. **Navigation** - Using Intents to pass data between screens
6. **Data Persistence** - SharedPreferences for storing user data
7. **Dialog Implementation** - AlertDialog for forgot password feature
8. **Modern Android UI** - Material Design principles

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 21+ (Android 5.0)
- Kotlin plugin enabled

### Installation
1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/android-login-app.git
   cd android-login-app
   ```

2. **Open in Android Studio**
    - File → Open → Select project folder
    - Wait for Gradle sync to complete

3. **Run the App**
    - Connect Android device or start emulator
    - Click Run button or press `Shift + F10`

### Configuration
- **compileSdk**: 35
- **minSdk**: 21 (Android 5.0+)
- **targetSdk**: 35

## 🧪 Testing the App

### Test Cases
1. **Valid Login** - Use demo credentials to test successful flow
2. **Invalid Login** - Try wrong credentials to see error handling
3. **Empty Fields** - Test validation messages
4. **Login Attempts** - Try failing 3 times to see attempt limiting
5. **Forgot Password** - Test the dialog functionality
6. **User Persistence** - Login, logout, and check if username is remembered
7. **Navigation** - Test all screen transitions and back navigation

### Expected Behaviors
- ✅ Error messages appear for invalid input
- ✅ Toast notifications show appropriate feedback
- ✅ User preferences are saved and restored
- ✅ Navigation flows work smoothly
- ✅ Login attempts are properly limited and reset

## 🔧 Customization Ideas

### Easy Modifications
- Change color scheme in `colors.xml`
- Modify validation rules (password length, username format)
- Add more user profile fields
- Customize toast messages and dialog text

### Advanced Enhancements
- **Database Integration** - Replace hardcoded credentials with SQLite
- **Password Encryption** - Hash and salt password storage
- **Biometric Login** - Fingerprint/face authentication
- **Network Authentication** - REST API integration
- **Password Strength Indicator** - Real-time password validation
- **Multiple User Support** - User registration and management

## 🐛 Troubleshooting

### Common Issues
1. **ClassNotFoundException** - Ensure package names match in all files
2. **Layout Issues** - Verify all drawable resources are created
3. **SharedPreferences Not Working** - Check file permissions and context
4. **Navigation Crashes** - Verify activity declarations in AndroidManifest.xml

### Debug Tips
- Use `Log.d()` statements to track app flow
- Check Logcat for detailed error messages
- Verify all resource IDs match between layout and Kotlin files

## 📚 Learning Resources

- [Android Developer Docs - Activities](https://developer.android.com/guide/components/activities)
- [Material Design Guidelines](https://material.io/design)
- [Kotlin for Android Developers](https://developer.android.com/kotlin)
- [SharedPreferences Guide](https://developer.android.com/training/data-storage/shared-preferences)

## 👨‍💻 Author

Built as a beginner Android development project demonstrating fundamental concepts in modern Android app development with Kotlin.

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

⭐ **Star this repository if it helped you learn Android development!**